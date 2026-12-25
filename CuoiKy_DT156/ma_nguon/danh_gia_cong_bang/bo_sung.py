#!/usr/bin/env python3
"""Thi nghiem bo sung: 3 bo du lieu cong khai khac, bo tung thanh phan, do nhay, LIME va SHAP.

Bo du lieu ngoai (tap test goc, lay mau 500 cau theo seed 42, nhan la TEN lop; rieng TREC ten viet tat duoc viet day du thanh cum tu):
  TREC (Li & Roth 2002, 50 lop nho), BANKING77 (Casanueva 2020), CLINC150 (Larson 2019, bo oos).
Can them: lime, shap. Ket qua: results/bo_sung.json
"""
import csv
import io
import json
import re
import time
import urllib.request

import numpy as np

import danh_gia as D
from sklearn.feature_extraction.text import CountVectorizer, TfidfVectorizer

SEED = 42


def get(*urls):
    """Tai tu dia chi dau tien con hoat dong; may chu tam loi (vi du 503) thi thu dia chi sau."""
    for i in range(3):
        for u in urls:
            try:
                return urllib.request.urlopen(urllib.request.Request(u, headers={"User-Agent": "Mozilla/5.0"}), timeout=30).read()
            except OSError as e:
                err = e
        time.sleep(3)
    raise err


def github(repo, path):
    return get(f"https://raw.githubusercontent.com/{repo}/master/{path}", f"https://cdn.jsdelivr.net/gh/{repo}@master/{path}")


TREC = {"abb": "abbreviation", "exp": "expression abbreviated", "animal": "animal", "body": "organ of body", "color": "color", "cremat": "invention, book and other creative piece", "currency": "currency name", "dismed": "disease and medicine", "event": "event", "food": "food", "instru": "musical instrument", "lang": "language", "letter": "letter like a-z", "other": "other entity", "plant": "plant", "product": "product", "religion": "religion", "sport": "sport", "substance": "element and substance", "symbol": "symbol and sign", "techmeth": "technique and method", "termeq": "equivalent term", "veh": "vehicle", "word": "word with a special property", "def": "definition of something", "desc": "description of something", "manner": "manner of an action", "reason": "reason", "gr": "group or organization of persons", "ind": "individual", "title": "title of a person", "city": "city", "country": "country", "mount": "mountain", "state": "state", "code": "postcode or other code", "count": "number of something", "date": "date", "dist": "distance, linear measure", "money": "price", "ord": "order, rank", "period": "lasting time of something", "perc": "percent, fraction", "speed": "speed", "temp": "temperature", "volsize": "size, area and volume", "weight": "weight"}
COARSE = {"ENTY": "entity", "HUM": "human", "LOC": "location", "NUM": "number", "DESC": "description", "ABBR": "abbreviation"}


def load():
    out = {}
    X, y = [], []
    for l in get("https://cogcomp.seas.upenn.edu/Data/QA/QC/TREC_10.label").decode("latin-1").splitlines():
        lab, q = l.split(" ", 1)
        c, f = lab.split(":")
        y.append(COARSE[c] + ": " + TREC[f]); X.append(q)
    out["TREC"] = (X, y)
    r = list(csv.DictReader(io.StringIO(github("PolyAI-LDN/task-specific-datasets", "banking_data/test.csv").decode())))
    out["BANKING77"] = ([a["text"] for a in r], [a["category"].replace("_", " ").lower() for a in r])
    j = json.loads(github("clinc/oos-eval", "data/data_full.json"))["test"]
    out["CLINC150"] = ([a for a, _ in j], [b.replace("_", " ") for _, b in j])
    return out


def score_all(texts, labels, rng):
    v = TfidfVectorizer(stop_words="english"); c = TfidfVectorizer(analyzer="char_wb", ngram_range=(3, 5))
    s = {"B1": rng.random((len(texts), len(labels)))}
    tok = lambda t: set(re.findall(r"[a-z]{3,}", t.lower()))
    LT = [tok(l) for l in labels]
    s["B2"] = np.array([[len(tok(t) & l) / max(1, len(tok(t) | l)) for l in LT] for t in texts])
    L = v.fit_transform(labels); s["B3"] = (v.transform(texts) @ L.T).toarray()
    L = c.fit_transform(labels); s["B4"] = (c.transform(texts) @ L.T).toarray()
    cv = CountVectorizer(stop_words="english"); L = cv.fit_transform(labels).toarray().astype(float)
    Q = (cv.transform(texts).toarray() > 0).astype(float); df = (L > 0).sum(0)
    idf = np.log(1 + (len(L) - df + .5) / (df + .5)); dl = L.sum(1, keepdims=True)
    s["B5"] = Q @ (idf * L * 2.5 / (L + 1.5 * (.25 + .75 * dl / dl.mean()))).T
    n = lambda a: a / np.linalg.norm(a, axis=1, keepdims=True)
    for k, m in (("B6", D.MINI), ("B7", D.BGE)):
        e = D._cache[m][0]
        s[k] = n(np.array(list(e.embed(list(texts))))) @ n(np.array(list(e.embed(list(labels))))).T
    s["DX"] = D.fusion([s["B5"], s["B4"], s["B6"], s["B7"]])
    return s


def metric(s, gold, noise):
    order = [np.lexsort((noise[i], -s[i])) for i in range(len(s))]
    pos = np.array([int(np.where(o == g)[0][0]) for o, g in zip(order, gold)])
    return pos


res = {"external": {}}
for name, (X, y) in load().items():
    rng = np.random.default_rng(SEED)
    labels = sorted(set(y)); n_all = len(X)
    idx = rng.permutation(len(X))[:500]
    X = [X[i] for i in idx]; g = np.array([labels.index(y[i]) for i in idx])
    s = score_all(X, labels, rng); noise = rng.random((len(X), len(labels)))
    pos = {k: metric(v, g, noise) for k, v in s.items()}; hit = {k: p == 0 for k, p in pos.items()}
    res["external"][name] = dict(n=len(X), n_all=n_all, n_labels=len(labels), words=float(np.median([len(t.split()) for t in X])), methods={
        k: dict(top1=float(hit[k].mean()), ci=D.ci(hit[k].astype(float)), top3=float((pos[k] < 3).mean()), mrr=float((1 / (pos[k] + 1)).mean()),
                p=D.mcnemar(hit["DX"], hit[k])) for k in s})
    print(name, n_all, len(labels), {k: round(float(h.mean()), 3) for k, h in hit.items()})

# Bo tung thanh phan va hang so RRF
S = D.S; P = {"B4": S["B4 TF-IDF ký tự"], "B5": S["B5 BM25"], "B6": S["B6 MiniLM"], "B7": S["B7 BGE-small"]}
def ev(s):
    p = D.correct(s)[1]
    return [int((p == 0).sum()), float((p < 3).mean()), float((1 / (p + 1)).mean())]
res["ablation"] = {"Đủ 4 thành phần": ev(D.fusion(P.values()))} | {f"Bỏ {k}": ev(D.fusion([v for a, v in P.items() if a != k])) for k in P}
res["ablation"] |= {"Chỉ B4 và B5 (theo từ)": ev(D.fusion([P["B4"], P["B5"]])), "Chỉ B6 và B7 (vector)": ev(D.fusion([P["B6"], P["B7"]]))}
res["rrf_k"] = {str(k): ev(sum(1 / (k + D.ranks(p)) for p in P.values())) for k in (1, 10, 30, 60, 100, 200)}
# Pha hoa diem: 20 seed
sd = {}
for m in ("B3 TF-IDF từ", "B5 BM25", "ĐX Kết hợp hạng", "K1 Từ khóa đã lọc"):
    r = [int((metric(S[m], D.gold, np.random.default_rng(q).random(S[m].shape)) == 0).sum()) for q in range(20)]
    sd[m] = [min(r), float(np.mean(r)), max(r)]
res["tie_seeds"] = sd
# Chi dung ten ma, bo mo ta
names = [c["name"] for c in D.cb["motivation_codes"]] + [a["name"] for a in D.tax]
sn = score_all(D.texts, names, np.random.default_rng(SEED))
mot = np.array([e["id"][0] == "E" for e in D.ex])
res["name_only"] = {k: [int((D.correct(v)[1] == 0).sum()), int((D.correct(v)[1][mot] == 0).sum())] for k, v in sn.items() if k != "B1"}
res["with_desc_mot"] = {k: int(D.hits[f][mot].sum()) for k, f in zip(("B2", "B3", "B4", "B5", "B6", "B7", "DX"), [n for n in S if n[0] in "BĐ"][1:])}

# LIME va SHAP (hoan vi) cho MiniLM tren diem cosine cua ma dung
from lime.lime_text import LimeTextExplainer
import shap
m = D._cache[D.MINI]; nrm = lambda a: a / np.linalg.norm(a, axis=1, keepdims=True); LE = nrm(m[1])
def sims(ts):
    return nrm(np.array(list(m[0].embed([t if t.strip() else "." for t in ts])))) @ LE.T
def prob(ts):
    z = np.exp(20 * sims(ts)); return z / z.sum(1, keepdims=True)
xp = {}
for eid in ("K09", "E14"):
    i = D.ids and [e["id"] for e in D.ex].index(eid); t = D.texts[i]; g = int(D.gold[i])
    lx = LimeTextExplainer(random_state=SEED).explain_instance(t, prob, labels=(g,), num_features=8, num_samples=600).as_list(label=g)
    words = t.split()
    f = lambda M: sims([" ".join(w for w, b in zip(words, r) if b) for r in M])[:, g]
    ex = shap.PermutationExplainer(f, np.zeros((1, len(words))), seed=SEED)
    v = ex.shap_values(np.ones((1, len(words))), npermutations=8, silent=True)[0]
    o = np.argsort(-abs(v))[:8]
    xp[eid] = dict(lime=[[a, float(b)] for a, b in lx], shap=[[words[q], float(v[q])] for q in o])
res["explain"] = xp
json.dump(res, open(D.HERE / "results" / "bo_sung.json", "w", encoding="utf-8"), ensure_ascii=False, indent=1)
print(json.dumps({k: v for k, v in res.items() if k != "external"}, ensure_ascii=False))
print({a: {k: [round(m["top1"], 3), round(m["top3"], 3), m["p"]] for k, m in b["methods"].items()} for a, b in res["external"].items()})

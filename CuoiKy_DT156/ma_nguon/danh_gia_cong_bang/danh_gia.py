#!/usr/bin/env python3
"""Danh gia cong bang cac bo ma hoa tu dong tren 38 trich dan cong khai cua Assal va cs. (2025).

Giao thuc (co dinh truoc khi chay, khong chinh tham so theo ket qua):
  - Moi bo ma hoa chi thay ten ma va mo ta ma (Bang C1), hoac ten hoat dong (Bang 2).
  - Khong huan luyen, khong nhin trich dan hay nhan. Phai chon 1 trong 33 ma.
  - K0 la bo tu khoa giua ky (CO RO RI), chi de doi chieu. K1 la K0 da bo tu khoa ro ri.
Can: numpy, scikit-learn, fastembed (tai mo hinh lan dau). Ket qua: results/ket_qua.json, du_doan.csv
"""
import csv
import json
import math
import re
from pathlib import Path

import numpy as np
from fastembed import TextEmbedding
from sklearn.feature_extraction.text import CountVectorizer, TfidfVectorizer

HERE = Path(__file__).resolve().parent
DATA = HERE.parent / "theo_bai_bao" / "data"
SEED, B = 42, 5000

cb = json.load(open(DATA / "codebook.json", encoding="utf-8"))
tax = json.load(open(DATA / "taxonomy.json", encoding="utf-8"))["activities"]
ex = json.load(open(DATA / "excerpts.json", encoding="utf-8"))["excerpts"]


def group(c):
    if c["sdt"].startswith("Amot"):
        return "Mất động lực"
    return "Bên ngoài" if c["sdt"] in ("Extrinsic - External", "Extrinsic - Introjected") else "Nội hóa"


labels = [(c["id"], f"{c['name']}. {c['desc']}", group(c)) for c in cb["motivation_codes"]]
labels += [(a["id"], a["name"], "Hoạt động học") for a in tax]
ids = [x[0] for x in labels]
ltext = [x[1] for x in labels]
grp = {x[0]: x[2] for x in labels}
texts = [e["text"] for e in ex]
gold = np.array([ids.index(e["gold"]) for e in ex])
GROUPS = ["Mất động lực", "Bên ngoài", "Nội hóa", "Hoạt động học"]
kw = {c["id"]: c["kw"] for c in cb["motivation_codes"]} | cb["activity_keywords"]


def is_leak(cid, k):
    """Tu khoa nam trong trich dan cua chinh ma do nhung khong co trong ten/mo ta."""
    desc = ltext[ids.index(cid)].lower()
    return k.lower() not in desc and any(k.lower() in e["text"].lower() for e in ex if e["gold"] == cid)


def keywords(table):
    return np.array([[sum(t.lower().count(k.lower()) for k in table[c]) for c in ids] for t in texts], float)


def lexical(vec, texts=texts):
    L = vec.fit_transform(ltext)          # tu vung va idf chi lay tu nhan
    return (vec.transform(texts) @ L.T).toarray()


def bm25(texts=texts, k1=1.5, b=0.75):
    v = CountVectorizer(stop_words="english")
    L = v.fit_transform(ltext).toarray().astype(float)
    Q = (v.transform(texts).toarray() > 0).astype(float)
    df = (L > 0).sum(0)
    idf = np.log(1 + (len(L) - df + .5) / (df + .5))
    dl = L.sum(1, keepdims=True)
    return Q @ (idf * L * (k1 + 1) / (L + k1 * (1 - b + b * dl / dl.mean()))).T


def jaccard():
    tok = lambda s: set(re.findall(r"[a-z]{3,}", s.lower()))
    return np.array([[len(tok(t) & tok(l)) / len(tok(t) | tok(l)) for l in ltext] for t in texts])


_cache = {}


def embed(name, texts=texts):
    if name not in _cache:
        m = TextEmbedding(name)
        _cache[name] = (m, np.array(list(m.embed(ltext))))
    m, L = _cache[name]
    X = np.array(list(m.embed(list(texts))))
    n = lambda a: a / np.linalg.norm(a, axis=1, keepdims=True)
    return n(X) @ n(L).T


MINI, BGE = "sentence-transformers/all-MiniLM-L6-v2", "BAAI/bge-small-en-v1.5"
char = lambda: TfidfVectorizer(analyzer="char_wb", ngram_range=(3, 5))
word = lambda: TfidfVectorizer(stop_words="english")


def ranks(s):
    """Hang trung binh khi hoa diem, de khong loi dung thu tu cua nhan."""
    return np.array([[(r > v).sum() + ((r == v).sum() + 1) / 2 for v in r] for r in s])


def fusion(parts):
    return sum(1 / (60 + ranks(p)) for p in parts)


rng = np.random.default_rng(SEED)
clean = {c: [k for k in ks if not is_leak(c, k)] for c, ks in kw.items()}
S = {}
S["B1 Ngẫu nhiên"] = rng.random((len(ex), len(ids)))
S["B2 Jaccard"] = jaccard()
S["B3 TF-IDF từ"] = lexical(word())
S["B4 TF-IDF ký tự"] = lexical(char())
S["B5 BM25"] = bm25()
S["B6 MiniLM"] = embed(MINI)
S["B7 BGE-small"] = embed(BGE)
S["ĐX Kết hợp hạng"] = fusion([S["B5 BM25"], S["B4 TF-IDF ký tự"], S["B6 MiniLM"], S["B7 BGE-small"]])
S["K0 Từ khóa giữa kỳ"] = keywords(kw)
S["K1 Từ khóa đã lọc"] = keywords(clean)

noise = np.random.default_rng(SEED + 1).random((len(ex), len(ids)))


def correct(s):
    """Hoa diem duoc pha ngau nhien (seed co dinh); hang dung cho MRR la hang trung binh."""
    order = np.array([np.lexsort((noise[i], -s[i])) for i in range(len(s))])
    pos = np.array([int(np.where(order[i] == gold[i])[0][0]) for i in range(len(s))])
    return order[:, 0], pos


def ci(x):
    r = np.random.default_rng(SEED)
    m = x[r.integers(0, len(x), (B, len(x)))].mean(1)
    return [float(np.quantile(m, .025)), float(np.quantile(m, .975))]


def mcnemar(a, b):
    p, q = int((a & ~b).sum()), int((~a & b).sum())
    n = p + q
    return p, q, min(1.0, 2 * sum(math.comb(n, i) for i in range(min(p, q) + 1)) / 2 ** n) if n else 1.0


gg = np.array([GROUPS.index(grp[ids[g]]) for g in gold])
subsets = {"Bảng C1": [i for i, e in enumerate(ex) if e["id"][0] == "E" and e["page"] >= 18],
           "Động lực trong thân bài": [i for i, e in enumerate(ex) if e["id"][0] == "E" and e["page"] < 18],
           "Hoạt động học": [i for i, e in enumerate(ex) if e["id"][0] == "K"]}
out, hits, preds = {}, {}, {}
for name, s in S.items():
    top, pos = correct(s)
    preds[name] = top
    hits[name] = pos == 0
    pg = np.array([GROUPS.index(grp[ids[t]]) for t in top])
    f1 = []
    cm = np.zeros((4, 4), int)
    for a, b in zip(gg, pg):
        cm[a, b] += 1
    for k in range(4):
        d = cm[k].sum() + cm[:, k].sum()
        f1.append(2 * cm[k, k] / d if d else 0)
    po = hits[name].mean()
    pe = sum((gold == k).mean() * (top == k).mean() for k in range(len(ids)))
    out[name] = dict(correct=int(hits[name].sum()), top1=float(po), top1_ci=ci(hits[name].astype(float)),
                     top3=float((pos < 3).mean()), mrr=float((1 / (pos + 1)).mean()), kappa=float((po - pe) / (1 - pe)),
                     group_acc=float((gg == pg).mean()), group_f1=float(np.mean(f1)), confusion=cm.tolist(),
                     subsets={k: [int(hits[name][v].sum()), len(v)] for k, v in subsets.items()})
main = "ĐX Kết hợp hạng"
tests = {n: dict(zip(("chi_dx", "chi_kia", "p"), mcnemar(hits[main], hits[n]))) for n in S if n != main}

# Giai thich: che tung tu, do muc giam diem cosine cua ma dung (MiniLM)
occ = {}
for eid in ("E12", "K09", "E14"):
    i = next(j for j, e in enumerate(ex) if e["id"] == eid)
    words = ex[i]["text"].split()
    base = embed(MINI, [ex[i]["text"]])[0, gold[i]]
    v = embed(MINI, [" ".join(words[:j] + words[j + 1:]) for j in range(len(words))])[:, gold[i]]
    occ[eid] = sorted(((w, float(base - x)) for w, x in zip(words, v)), key=lambda t: -abs(t[1]))[:8]

lk = [(c, k) for c, ks in kw.items() for k in ks if is_leak(c, k)]
lens = [len(t.split()) for t in texts]
res = dict(n=len(ex), n_labels=len(ids), n_labels_used=len(set(gold.tolist())), seed=SEED,
           leak=dict(total=sum(map(len, kw.values())), leaked=len(lk), items=lk),
           lengths=dict(min=min(lens), median=float(np.median(lens)), max=max(lens), all=lens),
           groups={g: int((gg == k).sum()) for k, g in enumerate(GROUPS)}, methods=out, mcnemar=tests, occlusion=occ)
json.dump(res, open(HERE / "results" / "ket_qua.json", "w", encoding="utf-8"), ensure_ascii=False, indent=1)
with open(HERE / "results" / "du_doan.csv", "w", newline="", encoding="utf-8-sig") as f:
    w = csv.writer(f)
    w.writerow(["id", "nhan_goc", *S])
    for i, e in enumerate(ex):
        w.writerow([e["id"], e["gold"], *[ids[preds[n][i]] for n in S]])
print("ro ri", len(lk), "/", res["leak"]["total"], res["lengths"] | {"all": ""}, res["groups"], res["n_labels_used"])
for n, m in out.items():
    print(f"{n:22s} {m['correct']:2d}/38 top1={m['top1']:.2f} {[round(x, 2) for x in m['top1_ci']]} top3={m['top3']:.2f} "
          f"mrr={m['mrr']:.2f} k={m['kappa']:.2f} nhom={m['group_acc']:.2f} f1={m['group_f1']:.2f} {m['subsets']} {tests.get(n, '')}")
print(occ)

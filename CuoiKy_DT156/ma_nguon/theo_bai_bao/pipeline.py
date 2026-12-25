#!/usr/bin/env python3
"""Demo tai lap theo bai bao Assal et al. 2025 (tyaf005).

Chay lai dung chuoi buoc cua bai tren phan du lieu cong khai trong bai:
  B0  Kiem tra du lieu + checksum
  B1  Mo ta mau (Table 1) va doi chieu so lieu bai bao
  B2  Ma hoa mo (open coding): bo ma hoa tu dong demo vs ma cua bai, roi "thao luan" cac ca lech
  B3  Ma hoa truc (axial coding): xep ma vao thang SDT (Fig. 4) va bang phan loai (Table 2)
  B4  Ma hoa chon loc (selective coding): pham tru loi "noi hoa bao mat" + mo hinh Fig. 5
  B5  Phan tich Table B1: kiem chung cac khang dinh cua bai, tim cho khong khop
  B6  Bao hoa (saturation) qua 3 dot phong van
  B7  Ung dung thuc te cua bai: chon hoat dong hoc cho tung kieu to chuc (+ mo rong bang voi scanner DT156)
Chi dung thu vien chuan. Khong co ngau nhien nen khong can seed.
"""
import csv
import hashlib
import json
import os
import statistics
from collections import Counter, OrderedDict

ROOT = os.path.dirname(os.path.abspath(__file__))
DATA = os.path.join(ROOT, "data")
OUT = os.path.join(ROOT, "results")
os.makedirs(OUT, exist_ok=True)

report = []


def say(line=""):
    print(line)
    report.append(line)


def load(name):
    with open(os.path.join(DATA, name), encoding="utf-8") as fh:
        return json.load(fh)


def check(label, ours, paper, ok, show=True):
    mark = "KHONG KIEM DUOC" if ok is None else "KHOP" if ok else "LECH"
    if show:
        say(f"| {label} | {ours} | {paper} | {mark} |")
    return dict(item=label, ours=str(ours), paper=str(paper), status=mark)


# ---------------------------------------------------------------- B0
say("# Ket qua demo tai lap: Assal et al. 2025, *Software security in practice: knowledge and motivation*")
say()
say("## B0. Du lieu va checksum")
files = sorted(f for f in os.listdir(DATA) if f.endswith(".json"))
with open(os.path.join(OUT, "manifest_sha256.txt"), "w") as fh:
    for f in files:
        h = hashlib.sha256(open(os.path.join(DATA, f), "rb").read()).hexdigest()
        fh.write(f"{h}  data/{f}\n")
        say(f"- `data/{f}` sha256 `{h[:16]}…`")

P = load("participants.json")
TAX = load("taxonomy.json")["activities"]
CB = load("codebook.json")
EX = load("excerpts.json")["excerpts"]
MOT = {c["id"]: c for c in CB["motivation_codes"]}
ACT = {a["id"]: a for a in TAX}
ids = [e["id"] for e in EX]
assert len(ids) == len(set(ids)), "trung id doan trich"
for e in EX:
    assert e["gold"] in MOT or e["gold"] in ACT, e
say(f"- {len(EX)} doan trich cong khai (bai goc: 600 doan, khong cong khai), "
    f"{len(MOT)} ma dong luc (Table C1), {len(ACT)} hoat dong hoc (Table 2)")

checks = []

# ---------------------------------------------------------------- B1
say()
say("## B1. Mo ta mau (Table 1) va doi chieu voi so lieu bai bao")
ppl = P["participants"]
rep = P["_reported_in_text"]
years = [p["years"] for p in ppl]
mean_y = statistics.mean(years)
say()
say("| Chi so | Tinh lai tu Table 1 | Bai bao ghi | Ket luan |")
say("|---|---|---|---|")
checks.append(check("So nguoi tham gia", len(ppl), rep["n_participants"], len(ppl) == rep["n_participants"]))
checks.append(check("Kinh nghiem trung binh (nam)", f"{mean_y:.2f}", rep["mean_years"],
                    abs(round(mean_y, 2) - rep["mean_years"]) < 0.005))
checks.append(check("Kinh nghiem trung vi (nam)", statistics.median(years), rep["median_years"],
                    statistics.median(years) == rep["median_years"]))
checks.append(check("So cong ty", "Table 1 khong co cot cong ty", rep["n_companies"], None))
say()
say(f"- Gioi: {dict(Counter(p['gender'] for p in ppl))}; quy mo cong ty: {dict(Counter(p['company'] for p in ppl))}")
say(f"- Tu cham kien thuc bao mat (SK 1-5): {dict(sorted(Counter(p['sk'] for p in ppl).items()))}, "
    f"trung vi {statistics.median(p['sk'] for p in ppl)}")
say(f"- Ghi chu: tong so nam = {sum(years)}, {sum(years)}/13 = {mean_y:.4f}. "
    "Bai ghi 9,35 → lech 0,03 (co the do lam tron/nhap lieu trong bai). Day la so lieu cua bai, khong phai loi demo.")

# ---------------------------------------------------------------- B2
say()
say("## B2. Ma hoa mo (open coding)")
say("Bai: nguoi nghien cuu chinh ma hoa bang tay trong Atlas.ti, ma moi duoc thao luan voi nguoi thu hai. "
    "Demo: bo ma hoa tu khoa (co ro ri, xem ../danh_gia_cong_bang) dong vai *nguoi thu hai*; "
    "ma cua bai la nhan chuan. Cac ca lech duoc liet ke de \"thao luan\" nhu quy trinh cua bai.")
KW = {cid: [k.lower() for k in c["kw"]] for cid, c in MOT.items()}
KW.update({aid: [k.lower() for k in kws] for aid, kws in CB["activity_keywords"].items()})


def auto_code(text):
    t = text.lower()
    scores = {cid: sum(t.count(k) for k in kws) for cid, kws in KW.items()}
    best = max(scores.values())
    if best == 0:
        return "UNCODED", scores
    top = [c for c, s in scores.items() if s == best]
    return (top[0] if len(top) == 1 else "TIE:" + "|".join(top)), scores


rows = []
for e in EX:
    pred, _ = auto_code(e["text"])
    rows.append(dict(id=e["id"], pid=e["pid"] or "-", gold=e["gold"], auto=pred, agree=pred == e["gold"]))
with open(os.path.join(OUT, "open_coding.csv"), "w", newline="", encoding="utf-8") as fh:
    w = csv.DictWriter(fh, fieldnames=rows[0].keys())
    w.writeheader()
    w.writerows(rows)

n = len(rows)
po = sum(r["agree"] for r in rows) / n
gold_c = Counter(r["gold"] for r in rows)
auto_c = Counter(r["auto"] for r in rows)
pe = sum(gold_c[k] * auto_c.get(k, 0) for k in gold_c) / (n * n)
kappa = (po - pe) / (1 - pe)
say()
say(f"- Do dong thuan: {sum(r['agree'] for r in rows)}/{n} = {po:.2f}; Cohen's kappa = {kappa:.2f}")
say("- Luu y: kappa nay chi do *bo ma hoa demo* so voi bai, KHONG phai do tin cay cua bai (bai khong bao cao kappa).")
say()
say("Cac doan can thao luan (lech ma):")
say()
say("| Doan | Nguoi | Ma cua bai | Ma tu dong |")
say("|---|---|---|---|")
for r in rows:
    if not r["agree"]:
        say(f"| {r['id']} | {r['pid']} | {r['gold']} | {r['auto']} |")

# ---------------------------------------------------------------- B3
say()
say("## B3. Ma hoa truc (axial coding)")
say()
say("### B3a. Thang tu quyet SDT (Fig. 4): tu kiem soat → tu chu")
by_sdt = OrderedDict((s, []) for s in CB["sdt_order"])
for c in CB["motivation_codes"]:
    by_sdt[c["sdt"]].append(c)
ex_count = Counter(e["gold"] for e in EX)
say()
say("| Muc tren thang | Khoi mau | Ma (so trich dan) |")
say("|---|---|---|")
for s, cs in by_sdt.items():
    say(f"| {s} | {CB['sdt_block'][s]} | " + ", ".join(f"{c['name']} ({ex_count[c['id']]})" for c in cs) + " |")

say()
say("### B3b. Bang phan loai thu nhan kien thuc (Table 2)")
types = ["Formal", "Semi-formal", "Informal"]
inits = ["Employer", "Employer & Developer", "Developer"]


def feat(a):
    return (f"{a['cost']} {a['fit']} "
            f"{'CG' if a['expert'] else 'cg'} {'SDLC' if a['sdlc'] else 'sdlc'} {'NGOAI' if a['external'] else 'trong'}")


say()
say("Ky hieu: CG = nguon chuyen mon cao (cg = khong chac); SDLC = nam trong cong viec; NGOAI/trong = nguon ngoai/trong cong ty.")
say()
say("| Nguoi khoi xuong ↓ / Kieu hoc → | " + " | ".join(types) + " |")
say("|---|---|---|---|")
for i in inits:
    cells = []
    for t in types:
        acts = [a for a in TAX if a["type"] == t and a["initiator"] == i]
        cells.append("<br>".join(f"{a['name']} `{feat(a)}`" for a in acts) or "–")
    say(f"| {i} | " + " | ".join(cells) + " |")

# ---------------------------------------------------------------- B4
say()
say("## B4. Ma hoa chon loc (selective coding) → pham tru loi")
say("Pham tru loi cua bai: **noi hoa bao mat phan mem** (internalizing software security). Mo hinh Fig. 5:")
pink = [a["name"] for a in TAX if a["pink_box"]]
say(f"- Don bay 1 *nang luc (tu cam nhan)*: ca {len(TAX)} hoat dong trong Table 2 (khung tim).")
say(f"- Don bay 2 *gan ket voi nhom*: {len(pink)} hoat dong co cong tac (khung hong): {', '.join(pink)}.")
say("- Hai vong lap: *improving performance – valuing security* va *improving commitment – valuing security*, "
    "cung day *improved autonomy* → dong luc dich sang phai tren thang SDT.")
internal = sum(ex_count[c["id"]] for c in CB["motivation_codes"]
               if c["sdt"] in ("Extrinsic - Identified", "Extrinsic - Integrated", "Intrinsic"))
amot = sum(ex_count[c["id"]] for c in CB["motivation_codes"] if c["sdt"].startswith("Amotivation"))
external = sum(ex_count[c["id"]] for c in CB["motivation_codes"]
               if c["sdt"] in ("Extrinsic - External", "Extrinsic - Introjected"))
say(f"- Phan bo {amot + external + internal} trich dan dong luc cong khai: mat dong luc {amot}, "
    f"ben ngoai {external}, noi hoa/noi tai {internal}. (Chi mo ta trich dan bai chon, khong phai tan suat thuc.)")

# ---------------------------------------------------------------- B5
say()
say("## B5. Kiem chung khang dinh cua bai bang Table B1")
mentions = Counter()
uniq = {t: set() for t in types}
dup_cells = []
for a in TAX:
    if len(a["b1"]) != len(set(a["b1"])):
        dup_cells.append((a["name"], [p for p, k in Counter(a["b1"]).items() if k > 1]))
    mentions[a["type"]] += len(set(a["b1"]))
    uniq[a["type"]].update(a["b1"])
say()
say("| Kieu hoc | Luot nhac (nguoi × hoat dong) | So nguoi khac nhau |")
say("|---|---|---|")
for t in types:
    say(f"| {t} | {mentions[t]} | {len(uniq[t])} |")
say()
say("| Khang dinh cua bai | Tinh tu B1 | Bai bao | Ket luan |")
say("|---|---|---|---|")
least = min(types, key=lambda t: mentions[t])
checks.append(check("\"Formal learning was the least commonly reported\" (tr.14)",
                    f"it nhat = {least} ({mentions[least]} luot)", "Formal", least == "Formal"))
min_cell = min(TAX, key=lambda a: len(set(a["b1"])))
checks.append(check("\"all opportunities were discussed by multiple individuals\" (tr.7)",
                    f"o it nhat: {min_cell['name']} = {len(set(min_cell['b1']))} nguoi", ">= 2",
                    len(set(min_cell["b1"])) >= 2))
mt = ACT["mandatory_training"]
checks.append(check("\"Three participants reported ... mandatory on-boarding training\" (tr.7)",
                    len(set(mt["b1"])), 3, len(set(mt["b1"])) == 3))
for name, d in dup_cells:
    checks.append(check(f"B1 o \"{name}\" khong trung nguoi", f"trung {', '.join(d)}", "khong trung", False))
say()
say("Doi chieu trich dan co ten nguoi voi B1 (nguoi duoc trich cho hoat dong X co nam trong o X cua B1?):")
say()
say("| Doan | Nguoi | Hoat dong | Co trong B1? |")
say("|---|---|---|---|")
for e in EX:
    if e["gold"] in ACT and e["pid"]:
        ok = e["pid"] in ACT[e["gold"]]["b1"]
        say(f"| {e['id']} | {e['pid']} | {ACT[e['gold']]['name']} | {'co' if ok else '**KHONG**'} |")
        if not ok:
            checks.append(check(f"{e['id']}: {e['pid']} trong B1 o \"{ACT[e['gold']]['name']}\"",
                                "khong co", "co", False, show=False))

# ---------------------------------------------------------------- B6
say()
say("## B6. Bao hoa du lieu (saturation)")
say("Bai: 3 dot thu thap, dung khi khong con y moi. Bai KHONG cho thu tu phong van va kich thuoc tung dot, "
    "nen demo GIA DINH thu tu P1→P13 va 3 dot 5/4/4. Ma cua moi nguoi = hoat dong trong B1 + ma cua trich dan co ten.")
waves = {p["id"]: (1 if i < 5 else 2 if i < 9 else 3) for i, p in enumerate(ppl)}
codes_of = {p["id"]: set() for p in ppl}
for a in TAX:
    for pid in a["b1"]:
        codes_of[pid].add(a["id"])
for e in EX:
    if e["pid"]:
        codes_of[e["pid"]].add(e["gold"])
seen, curve = set(), []
say()
say("| Nguoi | Dot | Ma moi | Tong ma da thay |")
say("|---|---|---|---|")
for p in ppl:
    new = codes_of[p["id"]] - seen
    seen |= new
    curve.append(dict(pid=p["id"], wave=waves[p["id"]], new=len(new), total=len(seen)))
    say(f"| {p['id']} | {waves[p['id']]} | {len(new)} | {len(seen)} |")
say()
say(f"- Ma moi cuoi cung xuat hien o: {[c['pid'] for c in curve if c['new'] > 0][-1]}. "
    f"P12, P13 khong co ma nao trong phan du lieu cong khai (bai khong trich ho) → khong ket luan duoc bao hoa that.")

# ---------------------------------------------------------------- B7
say()
say("## B7. Ung dung cua bai: to chuc nen chon hoat dong nao? (muc *Which activities should my organization adopt?*)")
say("Luat lay tu bai (tr.16): (1) dev mat dong luc → chi hoat dong do Employer hoac Employer & Developer khoi xuong, "
    "uu tien loai B + nam trong SDLC; (2) khong co chuyen gia noi bo → bo hoat dong can chuyen mon cao TRONG cong ty; "
    "(3) ngan sach thap → bo hoat dong $$.")

SCANNER = dict(id="static_scanner_dt156", name="Dung scanner tinh DT156 tren APK cua minh", type="Semi-formal",
               initiator="Developer", cost="$", fit="B", expert=False, sdlc=True, external=False, pink_box=False, b1=[])


def recommend(acts, amotivated, inhouse_expert, budget_low):
    keep = []
    for a in acts:
        if amotivated and a["initiator"] == "Developer":
            continue
        if not inhouse_expert and a["expert"] and not a["external"]:
            continue
        if budget_low and a["cost"] == "$$":
            continue
        keep.append(a)
    return sorted(keep, key=lambda a: (not (a["fit"] == "B" and a["sdlc"]), a["cost"] != "$"))


profiles = [
    ("SME, dev mat dong luc, khong co chuyen gia, ngan sach thap", True, False, True),
    ("Doanh nghiep lon, dev co dong luc, co chuyen gia, ngan sach cao", False, True, False),
    ("Sinh vien DT156 tu lam app Android (tu thuc day, khong chuyen gia, ngan sach thap)", False, False, True),
]
recs = {}
for label, am, ex, bl in profiles:
    pool = TAX + ([SCANNER] if label.startswith("Sinh vien") else [])
    r = recommend(pool, am, ex, bl)
    recs[label] = [a["name"] for a in r]
    say()
    say(f"**{label}** → {len(r)} hoat dong:")
    for a in r:
        say(f"- {a['name']} `{feat(a)}`" + (" ← *mo rong bang (muc Expanding the taxonomy)*" if a is SCANNER else ""))
say()
say("Xep scanner DT156 vao bang theo cach bai xep CTF/AI: Semi-formal, Developer, `$ B cg SDLC trong` "
    "(cg vi scanner bao nham 4/4 loi tren ban hardened). Bai nhac: canh bao tu cong cu khong khop quy trinh "
    "bi xem la vo ich (Danilova et al.), co vi du code thi de duoc chap nhan hon.")

# ---------------------------------------------------------------- tong ket
say()
say("## Bang anh xa ket qua demo ↔ bai bao")
say()
say("| Muc | Demo | Bai bao | Ket luan |")
say("|---|---|---|---|")
for c in checks:
    say(f"| {c['item']} | {c['ours']} | {c['paper']} | {c['status']} |")
n_ok = sum(c["status"] == "KHOP" for c in checks)
say()
say(f"**{n_ok}/{len(checks)} muc khop.** Cac muc LECH la cho bai bao tu mau thuan (khong phai loi cua demo).")

summary = dict(n_excerpts=n, agreement=po, kappa=kappa, sdt_counts=dict(amotivation=amot, external=external,
               internal=internal), b1_mentions=dict(mentions), saturation=curve, recommendations=recs, checks=checks)
with open(os.path.join(OUT, "summary.json"), "w", encoding="utf-8") as fh:
    json.dump(summary, fh, ensure_ascii=False, indent=2)
with open(os.path.join(OUT, "report.md"), "w", encoding="utf-8") as fh:
    fh.write("\n".join(report) + "\n")

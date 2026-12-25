#!/usr/bin/env python3
"""Ve lai toan bo hinh trong bao cao tu bang_bieu/32_cong_trinh.csv va ma_nguon/danh_gia_cong_bang/results/ket_qua.json.
Chay tu bat ky dau: python3 scripts/ve_hinh.py   (can matplotlib)"""
import csv
import json
from collections import Counter
from pathlib import Path

import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
from matplotlib.patches import FancyBboxPatch

ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / "hinh_anh"
plt.rcParams.update({"font.family": "Times New Roman", "font.size": 12,
                     "axes.spines.top": False, "axes.spines.right": False})
BLUE, ORANGE, GREY = "#2f5d8a", "#c8702a", "#b9b9b9"


def save(fig, name):
    fig.savefig(OUT / name, dpi=220, bbox_inches="tight")
    plt.close(fig)


def barh(name, labels, values, xlabel, color=BLUE, height=3.2):
    fig, ax = plt.subplots(figsize=(6.3, height))
    ax.barh(labels, values, color=color)
    ax.invert_yaxis()
    ax.set_xlabel(xlabel)
    for i, v in enumerate(values):
        ax.text(v, i, f" {v}", va="center")
    ax.margins(x=0.1)
    save(fig, name)


def flow(name, boxes, height=1.55, per_row=None):
    per_row = per_row or len(boxes)
    rows = (len(boxes) + per_row - 1) // per_row
    fig, ax = plt.subplots(figsize=(6.6, height * rows))
    ax.set_xlim(0, per_row)
    ax.set_ylim(0, rows)
    ax.axis("off")
    for i, text in enumerate(boxes):
        r, c = divmod(i, per_row)
        y = rows - r - 1
        ax.add_patch(FancyBboxPatch((c + 0.06, y + 0.16), 0.84, 0.68, boxstyle="round,pad=0.02",
                                    fc="#eef3f8", ec=BLUE, lw=1.2))
        ax.text(c + 0.48, y + 0.5, text, ha="center", va="center", fontsize=9 if per_row > 3 else 10)
        if c < per_row - 1 and i < len(boxes) - 1:
            ax.annotate("", xy=(c + 1.05, y + 0.5), xytext=(c + 0.93, y + 0.5),
                        arrowprops=dict(arrowstyle="-|>", color="black"))
    if rows == 2:  # noi o cuoi hang tren xuong o dau hang duoi
        ax.plot([per_row - 0.52, per_row - 0.52, 0.48], [1.14, 1.0, 1.0], color="black", lw=1)
        ax.annotate("", xy=(0.48, 0.86), xytext=(0.48, 1.0), arrowprops=dict(arrowstyle="-|>", color="black"))
    save(fig, name)


works = list(csv.DictReader(open(ROOT / "bang_bieu" / "32_cong_trinh.csv", encoding="utf-8-sig")))

flow("h01_quy_trinh_chon_bai.png", [
    "Tìm trên\nCrossref,\nOpenAlex,\ndanh mục Assal",
    "Giữ bài đã\nphản biện,\nbỏ arXiv",
    "Kiểm từng DOI,\nbỏ bài trùng",
    "Gán một\nchủ đề chính\n(32 công trình)"])

years = Counter()
for w in works:
    y = int(w["nam"])
    years["Trước 2010" if y < 2010 else "2010-2015" if y < 2016 else "2016-2018" if y < 2019
          else "2019-2021" if y < 2022 else "2022-2025"] += 1
order = ["Trước 2010", "2010-2015", "2016-2018", "2019-2021", "2022-2025"]
barh("h02_theo_nam.png", order, [years[k] for k in order], "Số công trình", height=2.7)
themes = Counter(w["chu_de"] for w in works).most_common()
barh("h03_theo_chu_de.png", [t for t, _ in themes], [n for _, n in themes], "Số công trình", height=2.7)

samples = [("Assal và cs. (2025), phỏng vấn", 13), ("Johnson và cs. (2013), phỏng vấn", 20),
           ("Naiakshina và cs. (2017), sinh viên", 20), ("Perry và cs. (2023), thí nghiệm", 47),
           ("Assal & Chiasson (2019), khảo sát", 123), ("Braz và cs. (2021), thí nghiệm", 146),
           ("Braz và cs. (2022), thí nghiệm", 150), ("van der Linden và cs. (2020), khảo sát", 274)]
barh("h04_co_mau.png", [a for a, _ in samples], [b for _, b in samples], "Số người tham gia", height=3.4)

acts = [("Cộng tác tại nơi làm việc", 7), ("Nhờ đồng nghiệp giúp", 7), ("Hỗ trợ ngay trong công việc", 6),
        ("Trao đổi xã hội có dàn dựng", 6), ("Review mã như công cụ học", 4), ("Hội nghị", 4),
        ("Đọc trang tin và diễn đàn", 4), ("Đào tạo bắt buộc", 3), ("Tài liệu tùy chọn", 3),
        ("Khóa học", 3), ("Tìm kiếm trực tuyến", 3), ("Buổi nói chuyện do công ty tài trợ", 2)]
barh("h05_hoat_dong_hoc.png", [a for a, _ in acts], [b for _, b in acts], "Số người nhắc tới (n = 13)", height=4.2)

mot = [("Mất động lực", 9), ("Bên ngoài: external", 4), ("Bên ngoài: introjected", 1),
       ("Bên ngoài: identified", 4), ("Bên ngoài: integrated", 2), ("Nội tại", 1)]
barh("h06_dong_co.png", [a for a, _ in mot], [b for _, b in mot], "Số mã (tổng 21)", ORANGE, 2.9)

flow("h07_giao_thuc.png", [
    "38 trích dẫn\ncông khai\nvà nhãn của bài", "Kiểm dữ liệu:\ntrùng lặp, độ dài,\nmất cân bằng", "Dò rò rỉ:\ntừ khóa so với\ntrích dẫn",
    "Bộ mã hóa chỉ thấy\ntên và mô tả mã,\nkhông huấn luyện", "So với nhãn:\ntop-1, top-3, MRR,\nkappa, F1 nhóm",
    "Bootstrap, McNemar,\nma trận nhầm lẫn,\nche từng từ"], per_row=3)

res = json.load(open(ROOT / "ma_nguon" / "danh_gia_cong_bang" / "results" / "ket_qua.json", encoding="utf-8"))
M = res["methods"]

fig, axes = plt.subplots(1, 2, figsize=(6.6, 2.8))
axes[0].bar(["Mất\nđộng lực", "Bên\nngoài", "Nội\nhóa", "Hoạt động\nhọc"], list(res["groups"].values()), color=BLUE)
for i, v in enumerate(res["groups"].values()):
    axes[0].text(i, v + .2, v, ha="center")
axes[0].set_ylabel("Số trích dẫn")
axes[0].tick_params(axis="x", labelsize=10)
axes[1].hist(res["lengths"]["all"], bins=range(10, 81, 10), color=ORANGE, edgecolor="white")
axes[1].set_xlabel("Số từ của trích dẫn")
axes[1].set_ylabel("Số trích dẫn")
fig.tight_layout()
save(fig, "h08_du_lieu.png")

names = list(M)
fig, ax = plt.subplots(figsize=(6.4, 3.9))
vals = [M[n]["top1"] for n in names]
err = [[v - M[n]["top1_ci"][0] for v, n in zip(vals, names)], [M[n]["top1_ci"][1] - v for v, n in zip(vals, names)]]
ax.barh(names, vals, xerr=err, capsize=3, color=[GREY if n[0] == "B" else BLUE if n[0] == "Đ" else ORANGE for n in names])
ax.invert_yaxis()
ax.set_xlim(0, 1.05)
ax.set_xlabel("Độ chính xác top-1 (n = 38), khoảng tin cậy 95%")
save(fig, "h09_top1.png")

short = ["Mất ĐL", "Ngoài", "Nội hóa", "Học"]
fig, axes = plt.subplots(1, 2, figsize=(6.6, 3.2))
for ax, n, t in zip(axes, ("K0 Từ khóa giữa kỳ", "ĐX Kết hợp hạng"), ("K0 (có rò rỉ)", "Kết hợp hạng (công bằng)")):
    cm = M[n]["confusion"]
    ax.imshow(cm, cmap="Blues", vmin=0, vmax=14)
    for i in range(4):
        for j in range(4):
            ax.text(j, i, cm[i][j], ha="center", va="center", color="white" if cm[i][j] > 7 else "black")
    ax.set_xticks(range(4), short, fontsize=10)
    ax.set_yticks(range(4), short, fontsize=10)
    ax.set_title(t, fontsize=12)
    ax.set_xlabel("Dự đoán")
axes[0].set_ylabel("Nhãn của bài")
fig.tight_layout()
save(fig, "h10_ma_tran_nham_lan.png")

fig, axes = plt.subplots(1, 2, figsize=(6.6, 2.9))
for ax, k, t in zip(axes, ("K09", "E14"), ("K09: tìm kiếm trực tuyến", "E14: mất khách hàng")):
    w = res["occlusion"][k]
    ax.barh([a for a, _ in w], [b for _, b in w], color=[BLUE if b > 0 else ORANGE for _, b in w])
    ax.invert_yaxis()
    ax.axvline(0, color="black", lw=.7)
    ax.set_title(t, fontsize=12)
    ax.set_xlabel("Mức giảm điểm khi che từ")
fig.tight_layout()
save(fig, "h11_che_tu.png")

bs = json.load(open(ROOT / "ma_nguon" / "danh_gia_cong_bang" / "results" / "bo_sung.json", encoding="utf-8"))
fig, axes = plt.subplots(1, 3, figsize=(6.6, 3.0), sharey=True)
for ax, (n, v) in zip(axes, bs["external"].items()):
    ks = list(v["methods"])
    t = [v["methods"][k]["top1"] for k in ks]
    e = [[a - v["methods"][k]["ci"][0] for a, k in zip(t, ks)], [v["methods"][k]["ci"][1] - a for a, k in zip(t, ks)]]
    ax.barh([k.replace("DX", "ĐX") for k in ks], t, xerr=e, capsize=2, color=[BLUE if k == "DX" else GREY for k in ks])
    ax.set_xlim(0, .85)
    ax.set_title(n, fontsize=12)
    ax.set_xlabel("Top-1")
axes[0].invert_yaxis()
fig.tight_layout()
save(fig, "h12_du_lieu_ngoai.png")

fig, axes = plt.subplots(2, 2, figsize=(6.6, 5.0))
for r, eid in enumerate(("K09", "E14")):
    for c, m in enumerate(("lime", "shap")):
        ax = axes[r][c]
        w = bs["explain"][eid][m]
        ax.barh(range(len(w)), [b for _, b in w], color=[BLUE if b > 0 else ORANGE for _, b in w])
        ax.set_yticks(range(len(w)), [a for a, _ in w], fontsize=10)
        ax.invert_yaxis()
        ax.axvline(0, color="black", lw=.7)
        ax.set_title(f"{eid}, {m.upper()}", fontsize=12)
fig.tight_layout()
save(fig, "h13_lime_shap.png")

# Ket qua demo tai lap: Assal et al. 2025, *Software security in practice: knowledge and motivation*

## B0. Du lieu va checksum
- `data/codebook.json` sha256 `2c16f60be06a23c4…`
- `data/excerpts.json` sha256 `81df4a9f43ce91fe…`
- `data/participants.json` sha256 `afaa14407f13b155…`
- `data/taxonomy.json` sha256 `f57e0176d3a0bf4a…`
- 38 doan trich cong khai (bai goc: 600 doan, khong cong khai), 21 ma dong luc (Table C1), 12 hoat dong hoc (Table 2)

## B1. Mo ta mau (Table 1) va doi chieu voi so lieu bai bao

| Chi so | Tinh lai tu Table 1 | Bai bao ghi | Ket luan |
|---|---|---|---|
| So nguoi tham gia | 13 | 13 | KHOP |
| Kinh nghiem trung binh (nam) | 9.38 | 9.35 | LECH |
| Kinh nghiem trung vi (nam) | 8 | 8 | KHOP |
| So cong ty | Table 1 khong co cot cong ty | 15 | KHONG KIEM DUOC |

- Gioi: {'F': 3, 'M': 10}; quy mo cong ty: {'Large enterprise': 7, 'SME': 6}
- Tu cham kien thuc bao mat (SK 1-5): {2: 3, 3: 2, 4: 5, 5: 3}, trung vi 4
- Ghi chu: tong so nam = 122, 122/13 = 9.3846. Bai ghi 9,35 → lech 0,03 (co the do lam tron/nhap lieu trong bai). Day la so lieu cua bai, khong phai loi demo.

## B2. Ma hoa mo (open coding)
Bai: nguoi nghien cuu chinh ma hoa bang tay trong Atlas.ti, ma moi duoc thao luan voi nguoi thu hai. Demo: bo ma hoa tu khoa (co ro ri, xem ../danh_gia_cong_bang) dong vai *nguoi thu hai*; ma cua bai la nhan chuan. Cac ca lech duoc liet ke de "thao luan" nhu quy trinh cua bai.

- Do dong thuan: 34/38 = 0.89; Cohen's kappa = 0.89
- Luu y: kappa nay chi do *bo ma hoa demo* so voi bai, KHONG phai do tin cay cua bai (bai khong bao cao kappa).

Cac doan can thao luan (lech ma):

| Doan | Nguoi | Ma cua bai | Ma tu dong |
|---|---|---|---|
| E08 | P7 | no_perceived_loss | collaborating |
| E19 | - | company_reputation | TIE:no_perceived_risk|company_reputation |
| E22 | - | professional_responsibility | TIE:professional_responsibility|mediated_social |
| K05 | P9 | in_context_support | understanding_implications |

## B3. Ma hoa truc (axial coding)

### B3a. Thang tu quyet SDT (Fig. 4): tu kiem soat → tu chu

| Muc tren thang | Khoi mau | Ma (so trich dan) |
|---|---|---|
| Amotivation - Felt lack of competence | Amotivation (cam) | Lack of resources (1), Lack of support (2) |
| Amotivation - Lack of interest, relevance, value | Amotivation (cam) | Not my responsibility (1), Security is handled elsewhere (1), Induced passiveness (1), No perceived loss (2), No perceived risk (1), Competing priorities (1) |
| Amotivation - Defiance/Resistance to influence | Amotivation (cam) | Inflexibility (1) |
| Extrinsic - External | Dong luc tu ben ngoai (vang) | Audit fear (2), Business loss (1), Pressure (1), Career advancement (1) |
| Extrinsic - Introjected | Dong luc tu ben ngoai (vang) | Prestige (1) |
| Extrinsic - Identified | Dong luc noi hoa (xanh nhat) | Understanding the implications (1), Company reputation (1), Shared responsibility (1), Induced initiative (1) |
| Extrinsic - Integrated | Dong luc noi hoa (xanh nhat) | Professional responsibility (1), Concern for users (1) |
| Intrinsic | Dong luc noi tai (xanh dam) | Self-improvement (1) |

### B3b. Bang phan loai thu nhan kien thuc (Table 2)

Ky hieu: CG = nguon chuyen mon cao (cg = khong chac); SDLC = nam trong cong viec; NGOAI/trong = nguon ngoai/trong cong ty.

| Nguoi khoi xuong ↓ / Kieu hoc → | Formal | Semi-formal | Informal |
|---|---|---|---|
| Employer | Attending mandatory training `$$ E CG sdlc trong` | Receiving in-context support `$ B CG SDLC trong`<br>Using CR as a learning tool `$ B cg SDLC trong` | Participating in mediated social contact opportunities `$ B cg SDLC trong` |
| Employer & Developer | Attending employer-sponsored talks `$ E CG sdlc trong`<br>Referring to optional material `$ E CG sdlc trong` | Attending conferences `$-$$ E CG sdlc NGOAI` | Collaborating in the workplace `$ B cg SDLC trong` |
| Developer | Taking courses `$-$$ E CG sdlc NGOAI` | Searching online `$ B cg SDLC NGOAI`<br>Reading information and discussion websites `$ E cg sdlc NGOAI` | Seeking help `$ B cg SDLC trong` |

## B4. Ma hoa chon loc (selective coding) → pham tru loi
Pham tru loi cua bai: **noi hoa bao mat phan mem** (internalizing software security). Mo hinh Fig. 5:
- Don bay 1 *nang luc (tu cam nhan)*: ca 12 hoat dong trong Table 2 (khung tim).
- Don bay 2 *gan ket voi nhom*: 5 hoat dong co cong tac (khung hong): Receiving in-context support, Using CR as a learning tool, Participating in mediated social contact opportunities, Collaborating in the workplace, Seeking help.
- Hai vong lap: *improving performance – valuing security* va *improving commitment – valuing security*, cung day *improved autonomy* → dong luc dich sang phai tren thang SDT.
- Phan bo 24 trich dan dong luc cong khai: mat dong luc 11, ben ngoai 6, noi hoa/noi tai 7. (Chi mo ta trich dan bai chon, khong phai tan suat thuc.)

## B5. Kiem chung khang dinh cua bai bang Table B1

| Kieu hoc | Luot nhac (nguoi × hoat dong) | So nguoi khac nhau |
|---|---|---|
| Formal | 11 | 7 |
| Semi-formal | 21 | 10 |
| Informal | 20 | 11 |

| Khang dinh cua bai | Tinh tu B1 | Bai bao | Ket luan |
|---|---|---|---|
| "Formal learning was the least commonly reported" (tr.14) | it nhat = Formal (11 luot) | Formal | KHOP |
| "all opportunities were discussed by multiple individuals" (tr.7) | o it nhat: Attending employer-sponsored talks = 2 nguoi | >= 2 | KHOP |
| "Three participants reported ... mandatory on-boarding training" (tr.7) | 3 | 3 | KHOP |
| B1 o "Participating in mediated social contact opportunities" khong trung nguoi | trung P11 | khong trung | LECH |

Doi chieu trich dan co ten nguoi voi B1 (nguoi duoc trich cho hoat dong X co nam trong o X cua B1?):

| Doan | Nguoi | Hoat dong | Co trong B1? |
|---|---|---|---|
| K01 | P5 | Attending mandatory training | co |
| K02 | P3 | Referring to optional material | co |
| K03 | P11 | Taking courses | **KHONG** |
| K04 | P9 | Receiving in-context support | co |
| K05 | P9 | Receiving in-context support | co |
| K06 | P1 | Using CR as a learning tool | co |
| K07 | P5 | Using CR as a learning tool | **KHONG** |
| K08 | P11 | Attending conferences | **KHONG** |
| K09 | P3 | Searching online | co |
| K10 | P9 | Reading information and discussion websites | co |
| K11 | P10 | Participating in mediated social contact opportunities | co |
| K12 | P2 | Collaborating in the workplace | co |
| K13 | P4 | Seeking help | co |
| K14 | P2 | Seeking help | co |

## B6. Bao hoa du lieu (saturation)
Bai: 3 dot thu thap, dung khi khong con y moi. Bai KHONG cho thu tu phong van va kich thuoc tung dot, nen demo GIA DINH thu tu P1→P13 va 3 dot 5/4/4. Ma cua moi nguoi = hoat dong trong B1 + ma cua trich dan co ten.

| Nguoi | Dot | Ma moi | Tong ma da thay |
|---|---|---|---|
| P1 | 1 | 8 | 8 |
| P2 | 1 | 4 | 12 |
| P3 | 1 | 2 | 14 |
| P4 | 1 | 4 | 18 |
| P5 | 1 | 1 | 19 |
| P6 | 2 | 0 | 19 |
| P7 | 2 | 3 | 22 |
| P8 | 2 | 0 | 22 |
| P9 | 2 | 1 | 23 |
| P10 | 3 | 0 | 23 |
| P11 | 3 | 0 | 23 |
| P12 | 3 | 0 | 23 |
| P13 | 3 | 0 | 23 |

- Ma moi cuoi cung xuat hien o: P9. P12, P13 khong co ma nao trong phan du lieu cong khai (bai khong trich ho) → khong ket luan duoc bao hoa that.

## B7. Ung dung cua bai: to chuc nen chon hoat dong nao? (muc *Which activities should my organization adopt?*)
Luat lay tu bai (tr.16): (1) dev mat dong luc → chi hoat dong do Employer hoac Employer & Developer khoi xuong, uu tien loai B + nam trong SDLC; (2) khong co chuyen gia noi bo → bo hoat dong can chuyen mon cao TRONG cong ty; (3) ngan sach thap → bo hoat dong $$.

**SME, dev mat dong luc, khong co chuyen gia, ngan sach thap** → 4 hoat dong:
- Using CR as a learning tool `$ B cg SDLC trong`
- Participating in mediated social contact opportunities `$ B cg SDLC trong`
- Collaborating in the workplace `$ B cg SDLC trong`
- Attending conferences `$-$$ E CG sdlc NGOAI`

**Doanh nghiep lon, dev co dong luc, co chuyen gia, ngan sach cao** → 12 hoat dong:
- Receiving in-context support `$ B CG SDLC trong`
- Using CR as a learning tool `$ B cg SDLC trong`
- Participating in mediated social contact opportunities `$ B cg SDLC trong`
- Collaborating in the workplace `$ B cg SDLC trong`
- Searching online `$ B cg SDLC NGOAI`
- Seeking help `$ B cg SDLC trong`
- Attending employer-sponsored talks `$ E CG sdlc trong`
- Referring to optional material `$ E CG sdlc trong`
- Reading information and discussion websites `$ E cg sdlc NGOAI`
- Attending mandatory training `$$ E CG sdlc trong`
- Attending conferences `$-$$ E CG sdlc NGOAI`
- Taking courses `$-$$ E CG sdlc NGOAI`

**Sinh vien DT156 tu lam app Android (tu thuc day, khong chuyen gia, ngan sach thap)** → 9 hoat dong:
- Using CR as a learning tool `$ B cg SDLC trong`
- Participating in mediated social contact opportunities `$ B cg SDLC trong`
- Collaborating in the workplace `$ B cg SDLC trong`
- Searching online `$ B cg SDLC NGOAI`
- Seeking help `$ B cg SDLC trong`
- Dung scanner tinh DT156 tren APK cua minh `$ B cg SDLC trong` ← *mo rong bang (muc Expanding the taxonomy)*
- Reading information and discussion websites `$ E cg sdlc NGOAI`
- Attending conferences `$-$$ E CG sdlc NGOAI`
- Taking courses `$-$$ E CG sdlc NGOAI`

Xep scanner DT156 vao bang theo cach bai xep CTF/AI: Semi-formal, Developer, `$ B cg SDLC trong` (cg vi scanner bao nham 4/4 loi tren ban hardened). Bai nhac: canh bao tu cong cu khong khop quy trinh bi xem la vo ich (Danilova et al.), co vi du code thi de duoc chap nhan hon.

## Bang anh xa ket qua demo ↔ bai bao

| Muc | Demo | Bai bao | Ket luan |
|---|---|---|---|
| So nguoi tham gia | 13 | 13 | KHOP |
| Kinh nghiem trung binh (nam) | 9.38 | 9.35 | LECH |
| Kinh nghiem trung vi (nam) | 8 | 8 | KHOP |
| So cong ty | Table 1 khong co cot cong ty | 15 | KHONG KIEM DUOC |
| "Formal learning was the least commonly reported" (tr.14) | it nhat = Formal (11 luot) | Formal | KHOP |
| "all opportunities were discussed by multiple individuals" (tr.7) | o it nhat: Attending employer-sponsored talks = 2 nguoi | >= 2 | KHOP |
| "Three participants reported ... mandatory on-boarding training" (tr.7) | 3 | 3 | KHOP |
| B1 o "Participating in mediated social contact opportunities" khong trung nguoi | trung P11 | khong trung | LECH |
| K03: P11 trong B1 o "Taking courses" | khong co | co | LECH |
| K07: P5 trong B1 o "Using CR as a learning tool" | khong co | co | LECH |
| K08: P11 trong B1 o "Attending conferences" | khong co | co | LECH |

**5/11 muc khop.** Cac muc LECH la cho bai bao tu mau thuan (khong phai loi cua demo).

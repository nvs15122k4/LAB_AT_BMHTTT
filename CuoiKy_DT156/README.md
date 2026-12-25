# DT156: Kiến thức và động lực bảo mật của lập trình viên

Mã nguồn, dữ liệu, hình và bảng của báo cáo cuối kỳ môn An toàn bảo mật hệ thống thông tin, năm 2026.
Sinh viên: Nguyễn Văn Sang, MSSV 1150080072, lớp 11 ĐH THMT, Trường Đại học Tài nguyên và Môi trường TP. Hồ Chí Minh.

Bài này tái lập phần có thể tái lập của Assal, Morkonda, Arif và Chiasson (2025), *Software security in practice: knowledge and motivation*, Journal of Cybersecurity, https://doi.org/10.1093/cybsec/tyaf005, và đánh giá xem máy gán lại được mã của bài tới đâu khi không được thấy đáp án.

## Có gì trong thư mục này

| Thư mục | Nội dung |
|---|---|
| `ma_nguon/danh_gia_cong_bang` | Thí nghiệm chính: đo rò rỉ, 7 đối chứng, kiểm định, 3 bộ dữ liệu ngoài, LIME và SHAP |
| `ma_nguon/theo_bai_bao` | Dữ liệu đã công bố của bài gốc và script đối chiếu số liệu |
| `hinh_anh` | 13 hình trong báo cáo |
| `bang_bieu` | 32 công trình đã khảo sát và các bảng kết quả (CSV) |
| `scripts` | Script vẽ hình |

## Chạy lại

Các lệnh chạy từ trong thư mục `CuoiKy_DT156`.

Cần Python 3.10 trở lên. Lần đầu cần mạng để tải hai mô hình vector và ba bộ dữ liệu ngoài.

```bash
pip install -r requirements.txt
python3 ma_nguon/danh_gia_cong_bang/danh_gia.py
python3 ma_nguon/danh_gia_cong_bang/bo_sung.py
python3 ma_nguon/theo_bai_bao/pipeline.py
python3 scripts/ve_hinh.py
```

## Kết quả chính (38 trích dẫn, 33 mã)

| Phương pháp | Đúng | Top-1 |
|---|---|---|
| Bộ từ khóa giữa kỳ (có rò rỉ) | 35/38 | 0,92 |
| Bộ từ khóa sau khi bỏ từ rò rỉ | 18/38 | 0,47 |
| Kết hợp hạng (đề xuất, không thấy đáp án) | 17/38 | 0,45 |
| Đối chứng tốt nhất (TF-IDF ký tự, BGE-small) | 14/38 | 0,37 |

65 trên 108 từ khóa giữa kỳ nằm trong chính trích dẫn dùng để chấm. Vì vậy con số 0,89 đến 0,92 của bộ từ khóa không phản ánh khả năng thật. Mẫu rất nhỏ và chỉ từ một bài báo.

## Ba bộ dữ liệu ngoài (top-1, 500 câu mỗi bộ)

| Phương pháp | TREC | BANKING77 | CLINC150 |
|---|---|---|---|
| BGE-small | 0,30 | 0,70 | 0,72 |
| Kết hợp hạng (đề xuất) | 0,27 | 0,57 | 0,59 |

Ở đây kết hợp hạng không còn đứng đầu, nên không coi nó là phương pháp tốt nhất nói chung. Ba bộ này không nằm trong thư mục; `bo_sung.py` tải từ nguồn gốc của tác giả khi chạy.

## Giấy phép dữ liệu

Trích dẫn và bảng lấy từ bài gốc, giấy phép CC BY-NC 4.0; xem `ma_nguon/LICENSE_NOTE.md`.

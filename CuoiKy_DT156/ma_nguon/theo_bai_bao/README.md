# DT156 – Demo tái lập theo bài báo (Assal et al. 2025, tyaf005)

Bản demo này làm lại đề tài **theo đúng phương pháp của bài báo**: nghiên cứu định tính, phân tích bằng Grounded Theory, giải thích bằng SDT.

## Chạy
```bash
python3 pipeline.py          # Python >= 3.8, chỉ dùng thư viện chuẩn, chạy dưới 1 giây
```
Kết quả được ghi vào `results/`:
- `report.md`: báo cáo đầy đủ từ B0 đến B7 và bảng ánh xạ "demo ↔ bài báo"
- `open_coding.csv`: mã hóa mở, so sánh mã của bài với mã do bộ tự động gán
- `summary.json`: các con số chính
- `manifest_sha256.txt`: checksum của dữ liệu

> Lưu ý: bộ từ khóa trong bước B2 bị rò rỉ (65 trên 108 từ khóa nằm trong chính trích dẫn dùng để chấm). Kết quả đánh giá công bằng nằm ở `../danh_gia_cong_bang/`.

## Pipeline (khớp với các mục của bài)
| Bước | Mục trong bài | Demo làm gì |
|---|---|---|
| B1 | Participant demographics, Table 1 | Tính lại n, kinh nghiệm trung bình và trung vị, rồi đối chiếu với số bài ghi |
| B2 | Data analysis approach (open coding) | Gán mã cho 38 trích dẫn công khai; liệt kê các ca lệch để "thảo luận với người thứ hai" |
| B3 | Axial coding → Fig. 4 + Table 2 | Xếp 21 mã lên thang SDT; dựng lại bảng phân loại 12 hoạt động học |
| B4 | Selective coding → Fig. 5 | Phạm trù lõi "nội hóa": đòn bẩy năng lực (12 hoạt động) và đòn bẩy gắn kết (5 hoạt động khung hồng) |
| B5 | Table B1 + Discussion | Kiểm chứng các khẳng định của bài bằng B1; tìm chỗ bài tự mâu thuẫn |
| B6 | Bão hòa sau 3 đợt | Đường bão hòa (có giả định thứ tự phỏng vấn) |
| B7 | *Which activities should my organization adopt?* + *Expanding the taxonomy* | Gợi ý hoạt động cho 3 kiểu tổ chức |

## Dữ liệu (`data/`)
Trong file đề `160_De_tai_...xlsx`, dòng DT156 có cột "Link dataset" để trống. Sheet DATASET xếp đề tài vào mã **D051 "No mandatory dataset"**, mô tả: *"standards, controlled experiments, or an ethically approved survey; publish a de-identified synthetic sample if possible"*, nhóm bài toán "Policy, human factors". Bài báo cũng không công bố code hay dữ liệu: trong PDF không có mục Data availability hay link repo nào. Bản ghi phỏng vấn gốc (600 đoạn) **không công khai**, nên demo chỉ dùng phần bài đã công bố: Table 1, Table 2, Table B1, Table C1 và các trích dẫn trong thân bài. Nguồn là bài báo, giấy phép CC BY-NC 4.0, PDF tải ngày 17/03/2026. Mỗi bản ghi đều có số trang để đối chiếu.

# LAB14 (đề "LAB 5") – Hàm băm, chứng chỉ X.509 và BCrypt

| | |
|---|---|
| **Họ và tên** | Nguyễn Văn Sang |
| **MSSV** | 1150080072 |
| **Mã lớp** | 11ĐH_THMT |
| **Ngày thực hành** | 17/12/2026 |

> Phần Java được biên dịch và chạy trong **máy ảo Windows 11 (VirtualBox)**; ảnh là ảnh màn hình máy ảo. SQL Server 2022 chạy bằng Docker trên máy thật Ubuntu 26.04.1, máy ảo kết nối qua `10.0.2.2:14333` (xem sự cố 2).

## Nội dung nộp

- `LAB5_HamBam/` – project Maven `LAB5_HamBam` (`pom.xml`, `src/main/java/week_05/*.java`, `sql/*.sql`).
- `LAB5_HamBam.zip` – gói ZIP (không chứa `target/`).
- `11DH_THMT-Lab14_1150080072-NguyenVanSang.docx` – báo cáo.
- `evidence/` + `evidence_sha256.csv` – ảnh bằng chứng (39 ảnh).
- `cong_cu_chup_anh/Lab14Harness.java` – chương trình thử dùng để thao tác các form khi chụp ảnh (không thuộc bài nộp).

Không có mật khẩu SQL trong mã nguồn/script: `02_Tao_User_SQL.sql` nhận mật khẩu qua biến `$(LAB_PWD)` (`yeucau.txt` cấm nộp mật khẩu SQL); chương trình chỉ nhận mật khẩu qua ô Password Field.

## Hướng dẫn chạy

```bat
sqlcmd -i LAB5_HamBam\sql\01_Tao_CSDL.sql
sqlcmd -v LAB_PWD="<mật khẩu lab>" -i LAB5_HamBam\sql\02_Tao_User_SQL.sql
cd LAB5_HamBam
mvn clean package dependency:copy-dependencies
java -cp "target\classes;target\dependency\*" week_05.frm_Menu
```

## Sự cố kỹ thuật (ghi thật)

1. **Không dùng NetBeans/SSMS**: giao diện viết thẳng bằng mã Swing (Null Layout, lớp phụ `UiKit`), không có tệp `.form`; việc mở trong NetBeans chưa kiểm chứng. Mã là mã của em viết theo mô tả bằng chữ của đề, không gõ lại từ hình. Ảnh truy vấn SQL là kết quả `sqlcmd`.
2. **SQL Server ở máy thật, không phải trong máy ảo**: VirtualBox 7.2 mặc định không cho máy ảo vào loopback máy thật; phải bật `--nat-localhostreachable1` rồi khởi động lại máy ảo. Vì vậy ô Server nhập `10.0.2.2` thay cho `127.0.0.1`.
3. **Ảnh do chương trình thử điều khiển form** (`setText` + `doClick`, hộp thoại chọn tệp cũng do chương trình điền); ảnh chụp vẫn là màn hình thật của máy ảo bằng `VBoxManage`. Việc "sửa tệp hợp đồng" cũng do chương trình ghi lại nội dung.
4. **Lần chạy ảnh đầu bị lỗi kết nối SQL (hết thời gian chờ)**: sau khi sửa mạng, xóa dữ liệu thử rồi chạy lại toàn bộ; chỉ dùng ảnh lần cuối.
5. **Máy ảo**: `VBoxService` phải khởi động tay; hạ mức nhắc UAC trong máy ảo thực hành để bộ cài chạy.
6. Thời gian trong lịch sử SQL là UTC (đồng hồ container), lệch 7 giờ so với Windows.
7. Mã băm BCrypt, serial và vân tay chứng chỉ khác bản mẫu của đề vì sinh ngẫu nhiên.

## Kết quả

| Bài | Kết quả | Bằng chứng |
|---|---|---|
| Build Maven | BUILD SUCCESS trong máy ảo | [12](evidence/12_maven_build_success.png) |
| Kết nối SQL | sai mật khẩu → thất bại; đúng → SQL Server 16.00.4335 | [b](evidence/00_ketnoi_b_sai_mat_khau.png), [c](evidence/00_ketnoi_c_thanh_cong.png) |
| 5.1 MD5 | `abc` → `900150983cd24fb0d6963f7d28e17f72`; `abd` khác hoàn toàn; chuỗi rỗng → `d41d8cd9…427e` | [a](evidence/01_md5_a_abc.png), [b](evidence/01_md5_b_abd.png), [c](evidence/01_md5_c_chuoi_rong.png) |
| 5.2 SHA | SHA-256(`abc`) = `ba7816bf…15ad`; SHA-1/512 đủ 40/128 ký tự | [a](evidence/02_sha_a_abc.png), [b](evidence/02_sha_b_abd.png) |
| 5.3 Toàn vẹn tệp | MATCH → sửa 1 chữ số → MISMATCH → trả lại → MATCH; khớp `certutil` | [d](evidence/03_filehash_d_match.png), [e](evidence/03_filehash_e_mismatch_sua_1_chu_so.png), [f](evidence/03_filehash_f_tra_lai_match.png), [13](evidence/13_certutil_doi_chieu_hash_tep.png) |
| 5.4 X.509 | tự ký SHA256withRSA, RSA 2048; vân tay `f6c66059…bff8` trùng `certutil -dump`; CN rỗng báo lỗi | [b](evidence/04_ssl_b_da_tao.png), [14](evidence/14_certutil_dump_chung_chi.png), [e](evidence/04_ssl_e_cn_trong.png) |
| 5.5 BCrypt | hai chuỗi `$2a$12$…` khác nhau đều Verify đúng; sai mật khẩu, mật khẩu ngắn, trùng username đều báo lỗi | [b](evidence/05_bcrypt_b_hash_lan_2_khac.png), [d](evidence/05_bcrypt_d_verify_sai.png), [i](evidence/05_bcrypt_i_trung_username.png) |
| SQL | 14 dòng HashHistory; `PasswordUsers` chỉ có chuỗi BCrypt; `lab5_user` không DELETE được | [07](evidence/07_lichsu.png), [15](evidence/15_sqlcmd_03_Kiem_Tra.png), [16](evidence/16_sqlcmd_lab5_user_bi_tu_choi_DELETE.png) |
| Menu | 7 nút mở 7 form | [06](evidence/06_menu_mo_du_7_form.png) |

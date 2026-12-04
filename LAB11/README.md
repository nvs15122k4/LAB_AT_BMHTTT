# LAB11 (đề "LAB 2") – Mã hóa đối xứng hiện đại: DES, TripleDES, AES, RC4, Twofish

| | |
|---|---|
| **Họ và tên** | Nguyễn Văn Sang |
| **MSSV** | 1150080072 |
| **Mã lớp** | 11ĐH_THMT |
| **Ngày thực hành** | 04/12/2026 |

> Bài là lập trình Java Swing + Python + SQL Server nên **không dựng máy ảo VirtualBox**; dùng JDK, Maven, Python và SQL Server 2022 chạy bằng Docker trên máy thật Ubuntu 26.04.1.

## Nội dung nộp

- `LAB2_TuLam/` – project Maven (`pom.xml`, `src/main/java/week_02/*.java`, `sql/*.sql`, `python/aes_cbc_gui.py`). Có kèm `frm_*.form` (xem sự cố 3 – chưa kiểm chứng trong NetBeans).
- `LAB2_TuLam.zip` – gói ZIP đã kiểm tra giải nén (`unzip -t`), không chứa `target/`.
- `11DH_THMT-Lab11_1150080072-NguyenVanSang.docx` – báo cáo.
- `evidence/` + `evidence_sha256.csv` – 50 ảnh bằng chứng.

Không có mật khẩu SQL trong mã nguồn/script: `02_Tao_Tai_Khoan_SQL.sql` nhận mật khẩu qua biến `$(LAB_PWD)`; chương trình chỉ nhận mật khẩu qua ô Password Field.

## Hướng dẫn chạy

```bash
# SQL Server (ví dụ Docker), cổng 14333
sqlcmd -i LAB2_TuLam/sql/01_Tao_CSDL.sql
sqlcmd -v LAB_PWD="<mật khẩu lab>" -i LAB2_TuLam/sql/02_Tao_Tai_Khoan_SQL.sql
# Java
cd LAB2_TuLam && mvn package dependency:copy-dependencies
java -cp "target/classes:target/dependency/*" week_02.frm_Menu
# Python
pip install cryptography
python python/aes_cbc_gui.py --self-test   # hoặc không tham số để mở giao diện
```

## Sự cố kỹ thuật (ghi thật)

1. **JRE headless**: Swing không chạy. Tải JDK 17 đầy đủ vào thư mục tạm, chạy trên Xvfb.
2. **Chụp ảnh**: không dùng `java.awt.Robot` vì dưới Wayland nó làm GNOME bật hộp thoại "chia sẻ màn hình" liên tục (đã gặp ở Lab10); dùng ImageMagick `import` trên Xvfb.
3. **.form tạo tự động, chưa kiểm chứng trong NetBeans**: Tệp .form được TẠO TỰ ĐỘNG bằng công cụ của tôi từ chính các cửa sổ đang chạy (Null Layout, tên biến, vị trí, kích thước, sự kiện) và mã Java đã được sắp lại theo khung NetBeans (vùng GEN-BEGIN/GEN-END). Tôi KHÔNG có NetBeans nên chưa mở thử các tệp .form trong GUI Builder: đã kiểm chứng rằng mã sinh ra biên dịch được và cửa sổ giống hệt bản cũ (so từng điểm ảnh, 35 form), nhưng việc NetBeans đọc được .form thì chưa kiểm chứng.
4. **Không có SSMS** → ảnh truy vấn là kết quả `sqlcmd` trong container.
5. **Python**: bọc `import tkinter` bằng `try/except` để `--self-test` chạy được khi thiếu Tk (khác nhẹ so với mã gốc).
6. **Twofish đổi IV**: giải mã bằng IV khác không báo lỗi đệm mà trả bản rõ hỏng khối đầu (đúng bản chất CBC); đã ghi trong báo cáo.
7. Cột "Thời gian" của frm_LichSu bị cắt bớt do độ rộng cột mặc định (dữ liệu đầy đủ ở ảnh 10).

## Kết quả (Bảng 2.1)

| Bài | Kết quả | Bằng chứng |
|---|---|---|
| Build Maven | BUILD SUCCESS, 20 tệp nguồn | [12](evidence/12_maven_build_success.png) |
| 2.1 DES | Decrypt(Encrypt(x)) = x, hai bản mã khác nhau; khóa sai/ngắn báo lỗi; Save/Open đúng | [b](evidence/01_des_b_encrypt.png), [c](evidence/01_des_c_decrypt.png), [e](evidence/01_des_e_khoa_ngan.png), [h](evidence/01_des_h_open_decrypt.png) |
| 2.2 TripleDES | Đúng; khóa 23 ký tự báo lỗi | [a](evidence/02_3des_a_encrypt.png), [c](evidence/02_3des_c_khoa_23_ky_tu.png) |
| 2.3 AES + Login | Ticket 32 HEX; REGISTER/LOGIN/ENCRYPT/DECRYPT vào DB; sửa bản mã → GCM báo lỗi | [e](evidence/03_aes_e_login_ticket.png), [h](evidence/03_aes_h_sua_ban_ma_GCM.png), [10](evidence/10_sqlcmd_kiem_tra_du_lieu.png), [11](evidence/11_app_users_salt_hash.png) |
| 2.4 RC4 | BBF316E8D940AF0AD3 | [a](evidence/04_rc4_a_encrypt.png) |
| 2.5 Twofish | Giải mã đúng; Save/Open khôi phục IV | [b](evidence/05_twofish_b_encrypt.png), [g](evidence/05_twofish_g_open_khoi_phuc_iv.png), [h](evidence/05_twofish_h_open_decrypt.png) |
| 2.6 AES-CTR | Giải mã đúng; 41 = 41 byte, 1950 = 1950 byte | [c](evidence/06_aesctr_c_van_ban_dai.png), [d](evidence/06_aesctr_d_open_decrypt.png) |
| 2.6 AES-CBC (Python) | SELF-TEST OK; giao diện đúng toàn văn | [14](evidence/14_python_self_test.png), [c](evidence/09_python_c_decrypt.png) |
| Menu: 8 nút mở 8 form | 10 cửa sổ đang mở | [08](evidence/08_menu_sau_khi_mo_8_form.png) |
| Kiểm thử trực tiếp các lớp | tất cả PASS | [13](evidence/13_kiem_thu_thuat_toan.png) |

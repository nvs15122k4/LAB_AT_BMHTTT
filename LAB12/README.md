# LAB12 (đề "LAB 3") – Mã hóa khóa công khai: RSA, ECC, RSA + AES, ECDSA

| | |
|---|---|
| **Họ và tên** | Nguyễn Văn Sang |
| **MSSV** | 1150080072 |
| **Mã lớp** | 11ĐH_THMT |
| **Ngày thực hành** | 04/12/2026 |

> Bài là lập trình Java Swing + SQL Server nên **không dựng máy ảo VirtualBox**; dùng JDK 17, Maven và SQL Server 2022 chạy bằng Docker trên máy thật Ubuntu 26.04.1.

## Nội dung nộp

- `LAB3_TuLam/` – project Maven `LAB3_MaHoaKhoaCongKhai` (`pom.xml`, `src/main/java/week_03/*.java`, `sql/*.sql`). Có kèm `frm_*.form` (xem sự cố 3 – chưa kiểm chứng trong NetBeans).
- `LAB3_TuLam.zip` – gói ZIP (không chứa `target/`).
- `11DH_THMT-Lab12_1150080072-NguyenVanSang.docx` – báo cáo.
- `evidence/` + `evidence_sha256.csv` – ảnh bằng chứng.

Không có mật khẩu SQL trong mã nguồn/script: `02_Tao_TaiKhoan_LAB.sql` nhận mật khẩu qua biến `$(LAB_PWD)` (khác với script mẫu của đề, vốn ghi sẵn mật khẩu – `yeucau.txt` cấm nộp mật khẩu SQL); chương trình chỉ nhận mật khẩu qua ô Password Field. Không nộp tệp khóa; `.gitignore` chặn `*_keys.txt`.

## Hướng dẫn chạy

```bash
sqlcmd -i LAB3_TuLam/sql/01_Tao_CSDL.sql
sqlcmd -v LAB_PWD="<mật khẩu lab>" -i LAB3_TuLam/sql/02_Tao_TaiKhoan_LAB.sql
cd LAB3_TuLam && mvn package dependency:copy-dependencies
java -cp "target/classes:target/dependency/*" week_03.frm_Menu     # menu
java -cp target/classes week_03.RSADemo                            # bài 3.1 (console)
```

## Sự cố kỹ thuật (ghi thật)

1. **JRE headless**: Swing không chạy. Dùng JDK 17 đầy đủ trong thư mục tạm, chạy trên Xvfb.
2. **Chụp ảnh**: không dùng `java.awt.Robot` (dưới Wayland làm GNOME bật hộp thoại chia sẻ màn hình liên tục); dùng ImageMagick `import` trên Xvfb.
3. **.form tạo tự động, chưa kiểm chứng trong NetBeans**: Tệp .form được TẠO TỰ ĐỘNG bằng công cụ của tôi từ chính các cửa sổ đang chạy (Null Layout, tên biến, vị trí, kích thước, sự kiện) và mã Java đã được sắp lại theo khung NetBeans (vùng GEN-BEGIN/GEN-END). Tôi KHÔNG có NetBeans nên chưa mở thử các tệp .form trong GUI Builder: đã kiểm chứng rằng mã sinh ra biên dịch được và cửa sổ giống hệt bản cũ (so từng điểm ảnh, 35 form), nhưng việc NetBeans đọc được .form thì chưa kiểm chứng.
4. **Không có SSMS** → ảnh truy vấn là kết quả `sqlcmd` trong container.
5. **RSADemo (Output)**: chạy bằng cách chuyển hai dòng nhập qua stdin nên terminal không hiện chữ gõ; khi dựng ảnh Output tôi **chèn lại hai giá trị đã nhập (2048/3072, HELLO RSA) vào đúng sau câu hỏi**. Kết quả chương trình giữ nguyên, bản mã khác bản mẫu của đề vì OAEP ngẫu nhiên.
6. **Khóa riêng hiện trên form**: ô Private key của form hiển thị khóa riêng (đúng thiết kế của đề). Các khóa trong ảnh là **khóa thử nghiệm sinh tạm, đã bỏ**; ảnh nội dung tệp khóa có che dòng PRIVATE.
7. Mật khẩu `lab3_user` trong lần chạy là chuỗi tự đặt, chỉ tồn tại trong biến môi trường lúc chạy; không có trong ảnh (ô Password che dấu) hay tệp nộp.
8. Lần chạy đầu của bài 3.2 để xem lỗi "chưa có khóa": bấm Encrypt khi plaintext trống báo "Hãy nhập Plaintext" (đúng theo mã của đề); phải nhập chữ rồi bấm mới thấy "Chưa có khóa" – cả hai ảnh đều có.

## Kết quả (Bảng 3.7 và các bài)

| Bài | Kết quả | Bằng chứng |
|---|---|---|
| Build Maven | BUILD SUCCESS, 16 tệp nguồn | [09](evidence/09_maven_build_success.png) |
| 3.1 RSA 2048 | tạo khóa 111 ms; bản mã 344 ký tự; giới hạn 190 byte; giải mã đúng | [01](evidence/01_rsademo_2048.png) |
| 3.1 RSA 3072 | tạo khóa 316 ms; bản mã 512 ký tự; giới hạn 318 byte; giải mã đúng | [01](evidence/01_rsademo_3072.png) |
| 3.1 Bản rõ 200 byte | báo "vượt giới hạn 190 byte" | [01](evidence/01_rsademo_ban_ro_dai_200_byte.png) |
| 3.2 frm_RSA | Encrypt 344 ký tự; hai lần Encrypt khác nhau và đều giải mã đúng; 3072 → 512 ký tự; bản mã khóa cũ giải bằng khóa mới bị từ chối | [b](evidence/02_rsa_b_encrypt.png), [c](evidence/02_rsa_c_decrypt.png), [e](evidence/02_rsa_e_3072.png), [f](evidence/02_rsa_f_giai_ma_sai_khoa.png) |
| 3.3 frm_ECC | Khóa công khai 124 ký tự; HELLO ECC đúng; Save/Load Keys giải được bản mã cũ; khóa mới → `AEADBadTagException: Tag mismatch!` | [a](evidence/03_ecc_a_generate.png), [f](evidence/03_ecc_f_load_keys_giai_ma_ban_ma_cu.png), [g](evidence/03_ecc_g_khoa_sai_AEAD.png) |
| 3.4 RSA + AES | 1260 ký tự → bản mã 2516 ký tự Base64, giải mã đúng toàn văn; sửa 1 ký tự → giải mã thất bại | [a](evidence/04_hybrid_a_encrypt_van_ban_dai.png), [b](evidence/04_hybrid_b_decrypt.png), [d](evidence/04_hybrid_d_bi_tu_choi.png) |
| 3.5 ECDSA | chữ ký 96 ký tự: VALID; sửa thông điệp → INVALID; khóa khác → INVALID; người nhận chỉ có khóa công khai → VALID nhưng Sign báo thiếu khóa riêng | [a](evidence/05_ecdsa_a_valid.png), [b](evidence/05_ecdsa_b_invalid_sua_thong_diep.png), [c](evidence/05_ecdsa_c_invalid_khoa_khac.png), [f](evidence/05_ecdsa_f_nguoi_nhan_khong_ky_duoc.png) |
| SQL Server | 20 dòng dbo.History (thành công và thất bại); lab3_user chỉ SELECT/INSERT, DELETE bị từ chối, Operation sai bị CHECK chặn | [06](evidence/06_lichsu.png), [10](evidence/10_sqlcmd_03_KiemTra_LichSu.png), [11](evidence/11_sqlcmd_quyen_va_rang_buoc.png), [12](evidence/12_sqlcmd_lab3_user_bi_tu_choi.png) |
| Menu | 6 nút mở 6 form (7 cửa sổ kể cả menu) | [07](evidence/07_menu_toan_man_hinh.png) |

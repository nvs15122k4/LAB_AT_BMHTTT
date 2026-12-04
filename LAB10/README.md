# LAB10 (đề "LAB 1") – Mã hóa đối xứng cổ điển: Java Swing – Maven – SQL Server

| | |
|---|---|
| **Họ và tên** | Nguyễn Văn Sang |
| **MSSV** | 1150080072 |
| **Mã lớp** | 11ĐH_THMT |
| **Ngày thực hành** | 04/12/2026 |

> Đề thư mục `lab10` là tài liệu "LAB 1 – Mã hóa đối xứng cổ điển" (không dùng máy ảo, không có mô hình mạng). Bài là lập trình Java + CSDL nên **không dựng VM VirtualBox**; thay vào đó dùng JDK, Maven và SQL Server chạy bằng Docker trên máy thật Ubuntu 26.04.1.

## Môi trường

| Thành phần | Chi tiết |
|---|---|
| JDK / Maven | OpenJDK 17 / Maven 3.9.9 (`maven.compiler.release=17`) |
| SQL Server | 2022 trong Docker (`mcr.microsoft.com/mssql/server:2022-latest`), host cổng **14333** → 1433 |
| JDBC | `mssql-jdbc 12.8.1.jre11` |
| Chụp ảnh | Xvfb (màn hình ảo `:99`) + ImageMagick `import`; form thật được mở và bấm nút thật bằng harness Java, ảnh là ảnh thật của cửa sổ |

## Nội dung nộp

- `LAB1_TuLam/` – project Maven (`pom.xml`, `src/main/java/week_01/*.java`, `sql/*.sql`). Có kèm `frm_*.form` (xem sự cố 3 – chưa kiểm chứng trong NetBeans).
- `LAB1_TuLam.zip` – gói ZIP đã kiểm tra giải nén được (`unzip -t`), không chứa `target/`.
- `11DH_THMT-Lab10_1150080072-NguyenVanSang.docx` – báo cáo.
- `evidence/` + `evidence_sha256.csv` – 51 ảnh bằng chứng.

Không có mật khẩu SQL trong mã nguồn/script: `02_Tao_Login_MAU.sql` nhận mật khẩu qua biến `$(LAB_PWD)`; chương trình chỉ nhận mật khẩu qua ô Password Field.

Chạy thử: `cd LAB1_TuLam && mvn package dependency:copy-dependencies && java -cp target/classes:target/dependency/* week_01.frm_Menu`.

## Sự cố kỹ thuật (ghi thật)

1. **JRE headless**: Swing không chạy, `Robot` báo `headless environment`. Tải JDK 17 đầy đủ vào thư mục tạm, chạy trên Xvfb.
2. **Hộp thoại "Remote Desktop – Share your screen" bật liên tục** trên màn hình thật: do `java.awt.Robot` dưới phiên Wayland xin quyền chia sẻ màn hình mỗi lần chụp. Đã dừng tiến trình, đổi sang chụp bằng ImageMagick trên Xvfb (không đụng màn hình thật), chạy lại toàn bộ.
3. **.form tạo tự động, chưa kiểm chứng trong NetBeans**: Tệp .form được TẠO TỰ ĐỘNG bằng công cụ của tôi từ chính các cửa sổ đang chạy (Null Layout, tên biến, vị trí, kích thước, sự kiện) và mã Java đã được sắp lại theo khung NetBeans (vùng GEN-BEGIN/GEN-END). Tôi KHÔNG có NetBeans nên chưa mở thử các tệp .form trong GUI Builder: đã kiểm chứng rằng mã sinh ra biên dịch được và cửa sổ giống hệt bản cũ (so từng điểm ảnh, 35 form), nhưng việc NetBeans đọc được .form thì chưa kiểm chứng.
4. **Không có SSMS trên Linux** → ảnh `13_sqlcmd_kiem_tra_du_lieu.png` là kết quả `sqlcmd` (chạy trong container, cổng 1433 nội bộ), không phải ảnh SSMS.
5. Các nút **Open/Save File** (JFileChooser) chưa được thao tác trong lần chạy tự động, chưa có ảnh.
6. Cột "Thời gian" của frm_LichSu bị cắt bớt vì độ rộng cột mặc định (không ảnh hưởng dữ liệu; dữ liệu đầy đủ ở ảnh 13).

## Kết quả

| Hạng mục | Kết quả | Bằng chứng |
|---|---|---|
| Build Maven | BUILD SUCCESS, 22 tệp nguồn | [14](evidence/14_maven_build_success.png) |
| 1.1 Caesar HELLO,3 → KHOOR | Đạt | [b](evidence/01_caesar_b_encrypt.png), [lỗi khóa](evidence/01_caesar_d_badkey.png) |
| 1.2 Vigenère HELLO,KEY → RIJVS | Đạt | [b](evidence/02_vigenere_b_encrypt.png), [lỗi khóa](evidence/02_vigenere_d_badkey.png) |
| 1.3 Rail Fence → HOREL OLLWD | Đạt | [b](evidence/03_railfence_b_encrypt.png), [lỗi khóa](evidence/03_railfence_d_badkey.png) |
| 1.4 Playfair → GYIZSCOKCFBU (giải mã HELXLOWORLDX) | Đạt | [b](evidence/04_playfair_b_encrypt.png), [c](evidence/04_playfair_c_decrypt.png) |
| 1.5 Transposition → AAOTBM | Đạt | [b](evidence/05_transposition_b_encrypt.png), [lỗi khóa](evidence/05_transposition_d_badkey.png) |
| 1.6 Autokey → RIJSS | Đạt | [b](evidence/06_autokey_b_encrypt.png), [lỗi khóa](evidence/06_autokey_d_badkey.png) |
| Tổng hợp khi chưa SQL | Báo chưa kết nối, vẫn chạy | [07](evidence/07_tonghop_chua_sql.png) |
| Kết nối SQL (sai / đúng mật khẩu) | Lỗi / thành công | [c](evidence/08_ketnoi_c_sai_mat_khau.png), [d](evidence/08_ketnoi_d_thanh_cong.png) |
| 6 thuật toán ghi lịch sử | 6 dòng | [10](evidence/10_lichsu_6_dong.png), [13](evidence/13_sqlcmd_kiem_tra_du_lieu.png) |
| Bộ dữ liệu Bảng 1.1 | 6/6 PASS | [15](evidence/15_bo_du_lieu_kiem_thu.png) |
| Brute force KHOOR | k=3, HELLO | [11a](evidence/11_tancong_a_bruteforce.png) |
| Frequency | H, W = 21,7% | [11b](evidence/11_tancong_b_frequency.png) |
| Known plaintext HELLO/RIJVS | KEYKE | [11c](evidence/11_tancong_c_known_plaintext.png) |
| Menu: 9 nút mở 9 form | 10 cửa sổ đang mở | [12](evidence/12_menu_sau_khi_mo_9_form.png) |

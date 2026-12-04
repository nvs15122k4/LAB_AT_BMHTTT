# LAB13 (đề "LAB 4") – Trao đổi khóa Diffie–Hellman và TCP Socket

| | |
|---|---|
| **Họ và tên** | Nguyễn Văn Sang |
| **MSSV** | 1150080072 |
| **Mã lớp** | 11ĐH_THMT |
| **Ngày thực hành** | 04/12/2026 |

> Bài là lập trình Java Swing/Socket + SQL Server nên **không dựng máy ảo VirtualBox**; dùng JDK 17, Maven và SQL Server 2022 chạy bằng Docker trên máy thật Ubuntu 26.04.1. Mục H (chạy bằng hai máy) làm bằng **hai container Docker trên cùng mạng ảo, mỗi container có IP riêng** (không phải hai máy vật lý/VirtualBox, không có Windows Firewall).

## Nội dung nộp

- `LAB4_TuLam/` – project Maven `LAB4_DHSocket` (`pom.xml`, `src/main/java/week_04/*.java`, `sql/*.sql`). Có kèm `frm_*.form` (xem sự cố 3 – chưa kiểm chứng trong NetBeans).
- `LAB4_TuLam.zip` – gói ZIP (không chứa `target/`, `data_lab4/`).
- `11DH_THMT-Lab13_1150080072-NguyenVanSang.docx` – báo cáo.
- `evidence/` + `evidence_sha256.csv` – ảnh bằng chứng.

Không có mật khẩu SQL trong mã nguồn/script: `02_Tao_User_SQL.sql` nhận mật khẩu qua `$(LAB_PWD)` (script mẫu của đề ghi sẵn mật khẩu, còn `yeucau.txt` cấm nộp mật khẩu SQL). Khóa riêng DH không bao giờ ghi ra đĩa; thư mục `data_lab4/` (A.pub, B.pub, A.txt, B.txt) bị `.gitignore` chặn.

## Hướng dẫn chạy

```bash
sqlcmd -i LAB4_TuLam/sql/01_Tao_CSDL.sql
sqlcmd -v LAB_PWD="<mật khẩu lab>" -i LAB4_TuLam/sql/02_Tao_User_SQL.sql
cd LAB4_TuLam && mvn package dependency:copy-dependencies
java -cp "target/classes:target/dependency/*" week_04.frm_Menu
java -cp target/classes week_04.socket_Server      # CLI: chạy trước
java -cp target/classes week_04.socket_Client      # CLI: chạy sau
```

## Sự cố kỹ thuật (ghi thật)

1. **JRE headless**: dùng JDK 17 đầy đủ trong thư mục tạm, chạy Swing trên Xvfb.
2. **Chụp ảnh**: không dùng `java.awt.Robot` (làm GNOME bật hộp thoại chia sẻ màn hình); dùng ImageMagick `import`.
3. **.form tạo tự động, chưa kiểm chứng trong NetBeans**: Tệp .form được TẠO TỰ ĐỘNG bằng công cụ của tôi từ chính các cửa sổ đang chạy (Null Layout, tên biến, vị trí, kích thước, sự kiện) và mã Java đã được sắp lại theo khung NetBeans (vùng GEN-BEGIN/GEN-END). Tôi KHÔNG có NetBeans nên chưa mở thử các tệp .form trong GUI Builder: đã kiểm chứng rằng mã sinh ra biên dịch được và cửa sổ giống hệt bản cũ (so từng điểm ảnh, 35 form), nhưng việc NetBeans đọc được .form thì chưa kiểm chứng.
4. **Không có SSMS** → ảnh truy vấn là kết quả `sqlcmd`.
5. **CLI chạy qua stdin**: terminal không hiện chữ gõ; khi dựng ảnh Output của Client tôi **chèn lại ba dòng đã nhập** (`Hello Server`, `Xin chao Lab 4`, `exit`) ngay sau câu hỏi. Kết quả chương trình giữ nguyên.
6. **Lần chạy ảnh đầu bị treo**: harness của tôi gọi `doClick` ngay trước một hộp thoại lỗi modal nên khóa luồng; đã sửa harness (không phải lỗi của ứng dụng), xóa dữ liệu thử rồi chạy lại toàn bộ.
7. Giá trị vân tay/khóa DES/bản mã khác bản mẫu của đề vì khóa sinh ngẫu nhiên mỗi lần chạy.
8. Đường dẫn trong ảnh là `/tmp/.../scratchpad/run4/data_lab4/...` (Linux), không phải `C:\BaoMat\...`.
9. Mật khẩu `lab4_user` chỉ có trong biến môi trường lúc chạy; ô Password trên form che dấu.

## Kết quả

| Bài | Kết quả | Bằng chứng |
|---|---|---|
| Build Maven | BUILD SUCCESS, 17 tệp nguồn | [12](evidence/12_maven_build_success.png) |
| 4.1 Alice/Bob | Bob Generate trước báo "Chưa có tệp A.pub"; sau đó vân tay hai bên cùng `2753504885262696`, bí mật chung 256 byte, khóa DES cùng `A834CC556ED406C0`, đủ A.pub/B.pub/A.txt/B.txt | [bob](evidence/01_bob_a_chua_co_A_pub.png), [cạnh nhau](evidence/01_alice_bob_canh_nhau.png) |
| 4.1 Alice generate lại | vân tay khác nhau (`38DF119FF635CBF0` ≠ `5F6F3B084362BA38`) | [03](evidence/03_alice_generate_lai_van_tay_khac.png) |
| 4.1 DESCS | Alice mã hóa, Bob giải mã đúng; sửa 1 ký tự khóa → thất bại; Save/Open đúng | [b](evidence/02_descs_b_alice_ma_hoa.png), [c](evidence/02_descs_c_bob_giai_ma.png), [d](evidence/02_descs_d_sua_1_ky_tu_khoa.png) |
| 4.2 CLI | vân tay AES hai bên trùng; bản rõ giải mã đúng từng ký tự | [server](evidence/10_cli_socket_server_output.png), [client](evidence/10_cli_socket_client_output.png) |
| 4.2 Swing | gửi tiếng Việt có dấu; ngắt rồi kết nối lại → vân tay mới, vẫn nhận đúng; Stop server → Client báo lỗi; mở cổng trùng báo lỗi | [cạnh nhau](evidence/04_server_client_canh_nhau.png), [e](evidence/04_client_e_server_da_dung.png), [f](evidence/04_server_f_cong_dang_bi_chiem.png) |
| 4.2 Hai máy (mục H) | Server ở 172.18.0.2, Client ở 172.18.0.3 nhập IP Server: vân tay khóa AES trùng (`702535F56196595E`), bản rõ giải mã đúng | [16](evidence/16_hai_may_server_client_qua_mang.png) |
| MITM | không xác thực: Mallory đọc được bản tin; vân tay Alice ≠ Bob | [11](evidence/11_dh_mitm_va_vi_du_so_nho.png) |
| SQL | 39 sự kiện (cả FAIL); không dòng nào chứa khóa/bản rõ; `lab4_user` không DELETE được | [05](evidence/05_lichsu.png), [13](evidence/13_sqlcmd_03_Kiem_Tra.png), [14](evidence/14_sqlcmd_thong_ke_va_khong_luu_bi_mat.png), [15](evidence/15_sqlcmd_lab4_user_bi_tu_choi_DELETE.png) |
| Menu | 7 nút mở 7 form (8 cửa sổ kể cả menu) | [06](evidence/06_menu_toan_man_hinh.png) |

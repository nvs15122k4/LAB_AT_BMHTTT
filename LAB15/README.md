# LAB15 (đề "LAB 6") – An toàn mạng và giám sát hệ thống bằng Python

| | |
|---|---|
| **Họ và tên** | Nguyễn Văn Sang |
| **MSSV** | 1150080072 |
| **Mã lớp** | 11ĐH_THMT |
| **Ngày thực hành** | 17/12/2026 |

> Toàn bộ chạy trong **máy ảo Windows 11 (VirtualBox)** có Python 3.12.10 và Npcap 1.90. Mạng thử là mạng NAT ảo của VirtualBox (10.0.2.0/24), không quét mạng thật. **Telegram thật không được thực hiện** (chỉ nhánh ngoại tuyến).

## Nội dung nộp

- `Lab06/` – mã nguồn: `requirements.txt`, `hello.py`, `python_co_ban.py`, `kiem_tra_moi_truong.py` và bảy thư mục `webserver`, `netscanner`, `netcapture`, `portscanner`, `icmp`, `monitor`, `mo_rong`.
- `Lab06_1150080072.zip` – gói ZIP (không `.venv`, `__pycache__`, `.pyc`, PCAP, log, thông tin đăng nhập).
- `11DH_THMT-Lab15_1150080072-NguyenVanSang.docx` – báo cáo.
- `evidence/` + `evidence_sha256.csv` – 25 ảnh và các tệp do chương trình sinh (`icmp_original.pcap`, `icmp_modified.pcap`, `system_monitor.log`).

Không có token hay Chat ID trong mã, ảnh hay nhật ký; các tập lệnh Telegram nhập token bằng `getpass`.

## Hướng dẫn chạy

```bat
cd Lab06
python -m venv .venv
.venv\Scripts\python -m pip install -r requirements.txt
.venv\Scripts\python kiem_tra_moi_truong.py
.venv\Scripts\python webserver\webserver-html.py
.venv\Scripts\python portscanner\port_scanner.py
```

Các bài dùng Scapy (`netscanner`, `netcapture`, `icmp`) cần Npcap và Terminal chạy quyền Administrator.

## Sự cố kỹ thuật (ghi thật)

1. **Mã tự viết theo mô tả**: hình mã trong PDF không được chép nguyên văn; không cài VS Code nên cấu hình `.vscode` chưa kiểm chứng.
2. **Telegram chưa kiểm chứng**: không có bot/token. `get_chat_id.py`, `send_test.py`, `monitor-bot.py` chỉ biên dịch được và import được `python-telegram-bot 22.8`, chưa gửi/nhận tin thật. `monitor-bot-offline*.py` chỉ kiểm tra việc tạo bản tin.
3. **ARP gateway** là bộ NAT ảo của VirtualBox (`10.0.2.2`, MAC `52:54:00:12:35:00`), không phải router thật.
4. **Ảnh bài 01 có đổi vai cửa sổ**: do điều khiển bàn phím bằng `VBoxManage`, Terminal A/B đôi chỗ đổi vai; một ảnh hỏng đã bỏ. Nút Quet của Tkinter bấm bằng phím Space. Mã HTTP đối chiếu bằng `curl` và nhật ký GET, không dùng F12 của trình duyệt.
5. **Không gặp trạng thái UNKNOWN** khi kiểm tra cổng.
6. Máy ảo: `VBoxService` phải khởi động tay; hạ mức nhắc UAC để cài Python/Npcap.
7. Giá trị cổng tạm, id gói, CPU, RAM khác ví dụ của đề vì phụ thuộc lần chạy.

## Kết quả

| Bài | Kết quả | Bằng chứng |
|---|---|---|
| Môi trường | venv, `pip check` sạch; Npcap và `NPF_Loopback` có mặt | [01](evidence/01_venv_pip_install.png), [04](evidence/04_kiem_tra_moi_truong.png) |
| 01 Web server | 200 cho `/`, `/admin`; 404 cho `/missing`; IndentationError rồi sửa; sửa `h1` tải lại thấy ngay | [05](evidence/05_bai01_b1_server_va_curl.png), [06](evidence/06_bai01_loi_thut_le_IndentationError.png), [08](evidence/08_bai01_b2_webserver_200_404.png), [12](evidence/12_bai01_b3_sua_h1_tai_lai.png) |
| 02 ARP | `10.0.2.2` = `52:54:00:12:35:00`, trùng `arp -a` | [14](evidence/14_bai02_arp_reply_va_arp_a.png) |
| 03 TCP loopback | S, SA, A cho `49369 → 8080` | [15](evidence/15_bai03_bat_goi_tcp_loopback.png) |
| 04 Cổng | 8080 OPEN → CLOSED sau Ctrl+C; 80, 443 CLOSED | [16](evidence/16_bai04_truoc_khi_dung_server_OPEN.png), [17](evidence/17_bai04_sau_khi_dung_server_CLOSED.png) |
| 05 ICMP | type 8/0, id=1, seq 1-3; bản sao payload `LAB6_MODIFIED`, len 41, chỉ lưu PCAP | [18](evidence/18_bai05_bat_ping_echo_request_reply.png), [19](evidence/19_bai05_icmp_change_ban_sao.png) |
| 06 Giám sát | 3 mẫu trong `system_monitor.log`; 3 dòng `Local` (ngoại tuyến) | [21](evidence/21_bai06_nhat_ky_system_monitor_log.png), [22](evidence/22_bai06_monitor_bot_offline_Local.png) |
| Mở rộng | Tkinter OPEN → CLOSED; bản tin thêm Disk | [23](evidence/23_mo_rong_tkinter_server_dang_chay_OPEN.png), [24](evidence/24_mo_rong_tkinter_sau_khi_dung_server_CLOSED.png), [25](evidence/25_mo_rong_ban_tin_Local_co_Disk.png) |

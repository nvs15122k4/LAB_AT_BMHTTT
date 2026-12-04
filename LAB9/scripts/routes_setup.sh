#!/usr/bin/env bash
# LAB9 - Route bổ sung cần thiết vì pfSense OPT1/OPT3 KHÔNG đặt Upstream Gateway
# (theo đúng yêu cầu đề: OPT3/ATTACKNET không có gateway), nên mỗi host phải tự
# biết static route trỏ về pfSense cho các subnet không trực tiếp kết nối.

# --- Trên DNS-SERVER (10.9.0.10) ---
sudo ip route add 10.10.0.0/24 via 10.9.0.1 dev enp0s8   # để trả lời truy vấn upstream khi resolver bị đầu độc trỏ sang 10.10.0.200

# --- Trên VICTIM (10.9.0.100) ---
sudo ip route add 10.10.0.0/24 via 10.9.0.1 dev enp0s8   # để victim có thể "verify redirected web" (curl tới 10.10.0.200)

# --- Trên Kali/ATTACKER (10.10.0.200) ---
sudo ip route add 10.9.0.0/24   via 10.10.0.1 dev eth0    # để trigger/kaminsky script gửi được query tới resolver 10.9.0.10
sudo ip route add 172.16.6.0/24 via 10.10.0.1 dev eth0    # để gửi batch TXID-guess UDP/5300 tới AUTH-DNS-RELAY 172.16.6.20

# Ghi chú: các route này KHÔNG mở thêm quyền truy cập nào — gói tin vẫn phải
# đi qua pfSense và bị áp đúng firewall_policy_matrix.csv (xem 05_PFSENSE).

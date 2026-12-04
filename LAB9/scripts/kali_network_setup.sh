#!/usr/bin/env bash
# LAB9 - Chuyển Kali từ DNSLAB (Lab8) sang ATTACKNET 10.10.0.200/24 (Lab9)
# Thực hiện qua NetworkManager (Kali 2026 dùng nmcli, không có netplan)

sudo nmcli con mod 'Wired connection 1' \
  ipv4.addresses 10.10.0.200/24 \
  ipv4.method manual \
  ipv4.gateway '' \
  ipv4.dns ''
sudo nmcli con up 'Wired connection 1'

# bind port 53 không cần root (dùng cho evil_dns_lab10.py)
sudo setcap 'cap_net_bind_service=+ep' "$(readlink -f "$(which python3)")"

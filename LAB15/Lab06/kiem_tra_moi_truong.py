import os
import sys
from importlib import metadata

print("=== Kiem tra moi truong Lab 6 ===")
print("[1] Python:", sys.version.split()[0], "-", sys.executable)
if sys.version_info[:2] != (3, 12):
    print("    [CANH BAO] Huong dan dung Python 3.12; ban dang dung", sys.version.split()[0])

ok = True
for goi in ("scapy", "requests", "psutil", "python-telegram-bot"):
    try:
        print("[2]", goi, metadata.version(goi))
    except metadata.PackageNotFoundError:
        ok = False
        print("[2]", goi, "THIEU - cai bang: pip install -r requirements.txt")

if os.name == "nt":
    thu_muc = os.path.join(os.environ.get("SystemRoot", r"C:\Windows"), "System32", "Npcap")
    print("[3] Npcap:", "co" if os.path.isdir(thu_muc) else "THIEU", "-", thu_muc)

try:
    from scapy.all import conf, get_if_list
    print("[4] Card mang Scapy thay:")
    for ten in get_if_list():
        print("    -", ten)
    loop = [t for t in get_if_list() if "loopback" in t.lower() or t == "lo"]
    print("[5] Card loopback:", loop if loop else "KHONG TIM THAY")
    print("[i] Route mac dinh:", conf.route.route("0.0.0.0"))
except Exception as e:
    ok = False
    print("[4] Loi khi nap scapy:", type(e).__name__, e)

print("KET QUA:", "SAN SANG" if ok else "CON THIEU - xem cac dong tren")

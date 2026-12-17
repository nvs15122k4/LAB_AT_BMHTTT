import requests
from scapy.all import ARP, Ether, conf, get_if_addr, srp


def get_vendor(mac):
    # Chi goi khi nguoi thuc hanh chon tra hang (gui 3 byte dau cua MAC ra Internet)
    try:
        r = requests.get("https://api.macvendors.com/" + mac, timeout=5)
        return r.text if r.status_code == 200 else "Khong tra duoc hang"
    except requests.RequestException as e:
        return "Loi mang: " + type(e).__name__


iface, my_ip, gateway = conf.route.route("0.0.0.0")
print("Card mang :", iface)
print("IPv4 cua may:", get_if_addr(iface))
print("Gateway     :", gateway)
if gateway in ("0.0.0.0", ""):
    raise SystemExit("Khong xac dinh duoc gateway.")

if input("Day la mang rieng duoc phep quan ly (y/N)? ").strip().lower() != "y":
    raise SystemExit("Da huy.")

print("Gui ARP request toi", gateway, "...")
answered, _ = srp(Ether(dst="ff:ff:ff:ff:ff:ff") / ARP(pdst=gateway), timeout=3, retry=2, iface=iface, verbose=False)
if not answered:
    raise SystemExit("No ARP reply")
for _, reply in answered:
    print("ARP reply: IP", reply.psrc, "co MAC", reply.hwsrc)
    if input("Tra hang san xuat tu MAC (Enter de bo qua, y de tra)? ").strip().lower() == "y":
        print("Hang:", get_vendor(reply.hwsrc))
print("Doi chieu bang lenh: arp -a  (tim dong cua", gateway + ")")

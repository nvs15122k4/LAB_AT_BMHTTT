from pathlib import Path
from scapy.all import ICMP, IP, conf, get_if_list, sniff, wrpcap

OUTPUT = Path(__file__).resolve().parent / "icmp_original.pcap"
OUTPUT.unlink(missing_ok=True)  # xoa tep cu de khong dung nham khi lan bat moi that bai


def find_loopback():
    for name in get_if_list():
        if "loopback" in name.lower() or name == "lo":
            return name
    return conf.loopback_name


iface = find_loopback()
print("Card loopback:", iface)
print("Waiting for local ping (30 seconds)... Chay: ping -n 4 127.0.0.1")
packets = sniff(iface=iface, filter="icmp", count=6, timeout=30)

requests_, replies = {}, {}
for p in packets:
    if IP in p and ICMP in p:
        key = (p[ICMP].id, p[ICMP].seq)
        if p[ICMP].type == 8:
            requests_.setdefault(key, p)
        elif p[ICMP].type == 0:
            replies.setdefault(key, p)

first = None
for key, req in requests_.items():
    rep = replies.get(key)
    print(f"Echo Request type=8 id={key[0]} seq={key[1]} {req[IP].src}->{req[IP].dst} payload={len(req[ICMP].payload)} byte")
    if rep is not None:
        print(f"Echo Reply   type=0 id={key[0]} seq={key[1]} {rep[IP].src}->{rep[IP].dst} payload={len(rep[ICMP].payload)} byte")
    if first is None:
        first = req

if first is None:
    print("No echo request captured")
else:
    wrpcap(str(OUTPUT), [first])
    print("Saved:", OUTPUT.name)

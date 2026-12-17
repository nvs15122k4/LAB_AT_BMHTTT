import os
from scapy.all import IP, TCP, conf, get_if_list, sniff

PORT = int(os.environ.get("LAB6_PORT", "8080"))


def find_loopback():
    for name in get_if_list():
        if "loopback" in name.lower() or name == "lo":
            return name
    return conf.loopback_name


def show_packet(pkt):
    if IP in pkt and TCP in pkt:
        print(f"{pkt[IP].src}:{pkt[TCP].sport} -> {pkt[IP].dst}:{pkt[TCP].dport}  Flags={pkt[TCP].flags}  Len={len(pkt)}")


iface = find_loopback()
print("Card loopback:", iface)
print(f"Listening for local TCP {PORT} (30 seconds)...")
sniff(iface=iface, filter=f"tcp port {PORT}", prn=show_packet, count=20, timeout=30)
print("Done.")

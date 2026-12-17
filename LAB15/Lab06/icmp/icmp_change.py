from pathlib import Path
from scapy.all import ICMP, IP, Raw, rdpcap, wrpcap

BASE = Path(__file__).resolve().parent
ORIGINAL = BASE / "icmp_original.pcap"
MODIFIED = BASE / "icmp_modified.pcap"
NEW_PAYLOAD = b"LAB6_MODIFIED"

if ORIGINAL.exists():
    source = "Captured loopback ping (icmp_original.pcap)"
    original = rdpcap(str(ORIGINAL))[0]
    if IP not in original:  # loopback tren Windows co the co lop link khac
        original = original.payload
    original = original[IP]
else:
    source = "Offline practice packet in RAM (payload LAB6)"
    original = IP(src="127.0.0.1", dst="127.0.0.1") / ICMP(type=8, id=1, seq=1) / Raw(b"LAB6")

print("Source:", source)
print("Payload truoc:", bytes(original[ICMP].payload), f"({len(original[ICMP].payload)} byte)")

modified = original.copy()  # chi sua ban sao, khong dung toi goi goc
modified[ICMP].remove_payload()
modified = modified / Raw(NEW_PAYLOAD)
del modified[IP].len        # de Scapy tinh lai khi tuan tu hoa
del modified[IP].chksum
del modified[ICMP].chksum
rebuilt = IP(bytes(modified))  # tuan tu hoa roi doc lai de thay gia tri da tinh
print("Payload sau  :", bytes(rebuilt[ICMP].payload), f"({len(rebuilt[ICMP].payload)} byte)")
rebuilt.show()
wrpcap(str(MODIFIED), [rebuilt])
print("Saved (chi luu tep, KHONG phat len mang):", MODIFIED.name)

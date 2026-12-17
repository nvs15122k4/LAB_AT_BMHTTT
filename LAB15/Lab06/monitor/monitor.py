import logging
import time
from pathlib import Path

import psutil

LOG = Path(__file__).resolve().parent / "system_monitor.log"
logging.basicConfig(filename=str(LOG), filemode="w", level=logging.INFO,
                    format="%(asctime)s %(message)s", encoding="utf-8")


def take_sample(n):
    cpu = psutil.cpu_percent(interval=1)
    mem = psutil.virtual_memory().percent
    disk = psutil.disk_usage(Path.home().anchor or "/").percent
    net = psutil.net_io_counters()
    logging.info("Sample %d | CPU: %.1f%% | Memory: %.1f%% | Disk: %.1f%% | Network: sent=%d recv=%d",
                 n, cpu, mem, disk, net.bytes_sent, net.bytes_recv)
    procs = []
    for p in psutil.process_iter(["pid", "name", "memory_percent"]):
        procs.append(p.info)
    procs.sort(key=lambda i: i["memory_percent"] or 0, reverse=True)
    for info in procs[:5]:
        logging.info("  PID/Name: %s / %s (RAM %.1f%%)", info["pid"], info["name"], info["memory_percent"] or 0)
    print(f"Sample {n}: CPU {cpu}% RAM {mem}% Disk {disk}%")


for i in (1, 2, 3):
    take_sample(i)
    if i < 3:
        time.sleep(10)

print("Saved:", LOG.name)

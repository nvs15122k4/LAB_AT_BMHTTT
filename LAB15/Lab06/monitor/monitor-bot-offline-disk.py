import time
from pathlib import Path

import psutil

for n in (1, 2, 3):
    cpu = psutil.cpu_percent(interval=1)
    ram = psutil.virtual_memory().percent
    disk = psutil.disk_usage(Path.home().anchor or "/").percent
    print(f"Local | Sample {n} | CPU: {cpu}% | RAM: {ram}% | Disk: {disk}%")
    if n < 3:
        time.sleep(60)

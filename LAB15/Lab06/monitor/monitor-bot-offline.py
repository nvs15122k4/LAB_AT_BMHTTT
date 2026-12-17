import time

import psutil

for n in (1, 2, 3):
    cpu = psutil.cpu_percent(interval=1)
    ram = psutil.virtual_memory().percent
    print(f"Local | Sample {n} | CPU: {cpu}% | RAM: {ram}%")
    if n < 3:
        time.sleep(60)

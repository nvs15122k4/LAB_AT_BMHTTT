import os
import socket

PORT = int(os.environ.get("LAB6_PORT", "8080"))


def check(host, port):
    try:
        with socket.create_connection((host, port), timeout=3):
            return "OPEN"
    except ConnectionRefusedError:
        return "CLOSED (refused)"
    except OSError as e:
        return f"UNKNOWN ({type(e).__name__})"


for p in (PORT, 80, 443):
    print(f"127.0.0.1:{p} -> {check('127.0.0.1', p)}")

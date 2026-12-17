import os
import socket
import tkinter as tk

PORT = int(os.environ.get("LAB6_PORT", "8080"))


def check(port):
    try:
        with socket.create_connection(("127.0.0.1", port), timeout=3):
            return "OPEN"
    except ConnectionRefusedError:
        return "CLOSED (refused)"
    except OSError as e:
        return f"UNKNOWN ({type(e).__name__})"


def scan():
    ket_qua.delete("1.0", tk.END)
    for p in (PORT, 80, 443):
        ket_qua.insert(tk.END, f"127.0.0.1:{p} -> {check(p)}\n")
        ket_qua.update()


root = tk.Tk()
root.title("Lab 6 - Port Scanner")
tk.Button(root, text="Quet", command=scan, width=20).pack(padx=10, pady=10)
ket_qua = tk.Text(root, width=44, height=6)
ket_qua.pack(padx=10, pady=(0, 10))
root.mainloop()

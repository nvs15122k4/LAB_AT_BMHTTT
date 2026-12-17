from http.server import BaseHTTPRequestHandler, HTTPServer
from pathlib import Path
import os

BASE = Path(__file__).resolve().parent
PORT = int(os.environ.get("LAB6_PORT", "8080"))
PAGES = {"/": "index.html", "/admin": "admin.html"}


class Handler(BaseHTTPRequestHandler):
    def do_GET(self):
        name = PAGES.get(self.path)
        if name is None:
            body = "Page not found".encode("utf-8")
            status = 404
            ctype = "text/plain; charset=utf-8"
        else:
            body = (BASE / name).read_bytes()
            status = 200
            ctype = "text/html; charset=utf-8"
        self.send_response(status)
        self.send_header("Content-Type", ctype)
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)


if __name__ == "__main__":
    server = HTTPServer(("127.0.0.1", PORT), Handler)
    print(f"Server listening on http://127.0.0.1:{PORT}/")
    server.serve_forever()

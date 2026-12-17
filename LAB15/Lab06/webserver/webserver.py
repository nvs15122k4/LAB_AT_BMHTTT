from http.server import BaseHTTPRequestHandler, HTTPServer
import os

PORT = int(os.environ.get("LAB6_PORT", "8080"))


class Handler(BaseHTTPRequestHandler):
    def do_GET(self):
        if self.path == "/":
            text = "Hello, this is a simple web server!"
            status = 200
        elif self.path == "/admin":
            text = "Welcome to the admin page!"
            status = 200
        else:
            text = "Page not found"
            status = 404
        body = text.encode("utf-8")
        self.send_response(status)
        self.send_header("Content-Type", "text/plain; charset=utf-8")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)


if __name__ == "__main__":
    server = HTTPServer(("127.0.0.1", PORT), Handler)
    print(f"Server listening on http://127.0.0.1:{PORT}/")
    server.serve_forever()

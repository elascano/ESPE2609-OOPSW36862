# HelloServer using the built-in http.server module of Python
# @author Andrés Pachacama, ByteWorks, @ESPE
from http.server import BaseHTTPRequestHandler, HTTPServer

HOSTNAME = "127.0.0.1"
PORT = 5016


class HelloHandler(BaseHTTPRequestHandler):

    def do_GET(self):
        message = "Hello, <b>Web Developers!</b> from <i>Andrés Pachacama</i> - ByteWorks"
        self.send_response(200)
        self.send_header("Content-Type", "text/html; charset=utf-8")
        self.end_headers()
        self.wfile.write(message.encode("utf-8"))


def main():
    server = HTTPServer((HOSTNAME, PORT), HelloHandler)
    print(f"Andres's Hello Server running at http://{HOSTNAME}:{PORT}/")
    try:
        server.serve_forever()
    except KeyboardInterrupt:
        print("\nServer stopped")
        server.server_close()


if __name__ == "__main__":
    main()

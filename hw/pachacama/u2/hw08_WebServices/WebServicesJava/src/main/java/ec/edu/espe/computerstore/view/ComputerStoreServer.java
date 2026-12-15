package ec.edu.espe.computerstore.view;

import com.sun.net.httpserver.HttpServer;
import ec.edu.espe.computerstore.controller.CustomerController;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

/**
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class ComputerStoreServer {
    private static final int PORT = 3016;

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);

        server.createContext("/", exchange -> {
            byte[] bytes = "Welcome to Andres Computers Store web service (Java)".getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream output = exchange.getResponseBody()) {
                output.write(bytes);
            }
        });
        server.createContext("/computerstore/customers", new CustomerController());

        server.start();
        System.out.println("Andres Computers Store Server is running on port -> " + PORT);
    }
}

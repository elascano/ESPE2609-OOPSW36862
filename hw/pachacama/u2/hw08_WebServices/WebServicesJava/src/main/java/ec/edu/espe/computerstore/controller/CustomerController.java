package ec.edu.espe.computerstore.controller;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import ec.edu.espe.computerstore.model.Customer;
import ec.edu.espe.computerstore.utils.MongoConnection;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;
import org.bson.json.JsonMode;
import org.bson.json.JsonWriterSettings;

/**
 * Handles /computerstore/customers and /computerstore/customers/{id}
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class CustomerController implements HttpHandler {
    private static final String BASE_PATH = "/computerstore/customers";
    private static final JsonWriterSettings JSON = JsonWriterSettings.builder()
            .outputMode(JsonMode.RELAXED)
            .objectIdConverter((value, writer) -> writer.writeString(value.toHexString()))
            .build();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        String path = exchange.getRequestURI().getPath().replaceAll("/+$", "");
        try {
            if (path.equals(BASE_PATH) && method.equals("GET")) {
                getAllCustomers(exchange);
            } else if (path.equals(BASE_PATH) && method.equals("POST")) {
                addCustomer(exchange);
            } else if (path.startsWith(BASE_PATH + "/") && method.equals("GET")) {
                getCustomerById(exchange, path.substring(BASE_PATH.length() + 1));
            } else {
                send(exchange, 404, message("Route not found"));
            }
        } catch (Exception e) {
            send(exchange, 500, message(e.getMessage()));
        }
    }

    private void getAllCustomers(HttpExchange exchange) throws IOException {
        MongoCollection<Document> customers = MongoConnection.getCustomerCollection();
        List<String> json = new ArrayList<>();
        for (Document customer : customers.find()) {
            json.add(customer.toJson(JSON));
        }
        send(exchange, 200, "[" + String.join(",", json) + "]");
    }

    private void getCustomerById(HttpExchange exchange, String idText) throws IOException {
        int id;
        try {
            id = Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            send(exchange, 400, message("The id must be a number"));
            return;
        }
        Document customer = MongoConnection.getCustomerCollection().find(Filters.eq("id", id)).first();
        if (customer == null) {
            send(exchange, 404, message("Customer not found"));
        } else {
            send(exchange, 200, customer.toJson(JSON));
        }
    }

    private void addCustomer(HttpExchange exchange) throws IOException {
        String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        Customer customer;
        try {
            customer = Customer.fromDocument(Document.parse(body));
        } catch (RuntimeException e) {
            send(exchange, 400, message("Invalid customer: " + e.getMessage()));
            return;
        }
        Document document = customer.toDocument();
        MongoConnection.getCustomerCollection().insertOne(document);
        send(exchange, 201, document.toJson(JSON));
    }

    private String message(String text) {
        return new Document("message", text).toJson();
    }

    private void send(HttpExchange exchange, int status, String json) throws IOException {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream output = exchange.getResponseBody()) {
            output.write(bytes);
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.exam2.model;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import java.util.ArrayList;
import java.util.List;
import org.bson.Document;

public class ComputerStore {
    
    private static final String CONNECTION_URI = "mongodb+srv://davidclavon2007_db_user:alex143@cluster0.ys86oqp.mongodb.net/acme_computers?retryWrites=true&w=majority&appName=Cluster0";
    private static final String DATABASE_NAME = "acme_computers";
    private static final String COLLECTION_NAME = "computers";

    private final MongoCollection<Document> collection;

    public ComputerStore() {
        MongoClient client = MongoClients.create(CONNECTION_URI);
        MongoDatabase database = client.getDatabase(DATABASE_NAME);
        this.collection = database.getCollection(COLLECTION_NAME);
    }

    public void addComputer(Computer computer) {
        Document doc = new Document("id", computer.getId())
                .append("name", computer.getName())
                .append("price", computer.getPrice())
                .append("quantity", computer.getQuantity())
                .append("totalValue", computer.calculateTotalValue());
        collection.insertOne(doc);
    }

    public List<Computer> getAllComputers() {
        List<Computer> list = new ArrayList<>();
        for (Document doc : collection.find()) {
            String id = doc.getString("id");
            String name = doc.getString("name");
            double price = doc.get("price", Number.class).doubleValue();
            int quantity = doc.get("quantity", Number.class).intValue();
            list.add(new Computer(id, name, price, quantity));
        }
        return list;
    }
}

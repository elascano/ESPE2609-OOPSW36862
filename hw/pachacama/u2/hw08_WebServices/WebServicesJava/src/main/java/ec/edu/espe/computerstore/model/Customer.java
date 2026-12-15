package ec.edu.espe.computerstore.model;

import org.bson.Document;

/**
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class Customer {
    private int id;
    private String name;
    private int age;
    private double moneySpent;

    public Customer(int id, String name, int age, double moneySpent) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.moneySpent = moneySpent;
    }

    public static Customer fromDocument(Document document) {
        if (document.get("id") == null || document.get("name") == null || document.get("age") == null) {
            throw new IllegalArgumentException("Missing fields: id, name and age are required");
        }
        Number moneySpent = (Number) document.getOrDefault("moneySpent", 0);
        return new Customer(
                ((Number) document.get("id")).intValue(),
                document.getString("name"),
                ((Number) document.get("age")).intValue(),
                moneySpent.doubleValue());
    }

    public Document toDocument() {
        return new Document("id", id)
                .append("name", name)
                .append("age", age)
                .append("moneySpent", moneySpent);
    }

    @Override
    public String toString() {
        return "Customer{" + "id=" + id + ", name=" + name + ", age=" + age + ", moneySpent=" + moneySpent + '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getMoneySpent() {
        return moneySpent;
    }

    public void setMoneySpent(double moneySpent) {
        this.moneySpent = moneySpent;
    }
}

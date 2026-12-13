/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstoregui.model;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class Customer {
    private int id;
    private String name;
    private int age;
    private String city;
    private String preferredProduct;
    private boolean wantsNewsletter;

    public Customer(int id, String name, int age, String city, String preferredProduct, boolean wantsNewsletter) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.city = city;
        this.preferredProduct = preferredProduct;
        this.wantsNewsletter = wantsNewsletter;
    }

    @Override
    public String toString() {
        return "Customer{" + "id=" + id + ", name=" + name + ", age=" + age + ", city=" + city
                + ", preferredProduct=" + preferredProduct + ", wantsNewsletter=" + wantsNewsletter + '}';
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getPreferredProduct() { return preferredProduct; }
    public void setPreferredProduct(String preferredProduct) { this.preferredProduct = preferredProduct; }
    public boolean isWantsNewsletter() { return wantsNewsletter; }
    public void setWantsNewsletter(boolean wantsNewsletter) { this.wantsNewsletter = wantsNewsletter; }
}

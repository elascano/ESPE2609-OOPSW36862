/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.logincontactsbook.model;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class Contact {
    private String name;
    private String phone;
    private String email;

    public Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String toCsv() {
        return name + ";" + phone + ";" + email;
    }

    public static Contact fromCsv(String line) {
        String[] parts = line.split(";", -1);
        return new Contact(parts[0], parts[1], parts[2]);
    }

    @Override
    public String toString() {
        return "Contact{" + "name=" + name + ", phone=" + phone + ", email=" + email + '}';
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}

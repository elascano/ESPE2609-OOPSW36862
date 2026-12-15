/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstorelogin.model;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class User {
    private String userName;
    private String password;
    private String role;

    public User(String userName, String password, String role) {
        this.userName = userName;
        this.password = password;
        this.role = role;
    }

    public boolean checkCredentials(String userName, String password) {
        return this.userName.equals(userName) && this.password.equals(password);
    }

    @Override
    public String toString() {
        return "User{" + "userName=" + userName + ", role=" + role + '}';
    }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}

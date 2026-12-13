/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.computerstorelogin.controller;

import ec.espe.edu.computerstorelogin.model.User;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class LoginController {
    private static final int MAX_ATTEMPTS = 3;
    private final List<User> users = new ArrayList<>();
    private int failedAttempts = 0;

    public LoginController() {
        users.add(new User("carlos", "espe2026", "admin"));
        users.add(new User("seller", "seller123", "seller"));
    }

    /**
     * Validates the credentials
     * @param userName the user name
     * @param password the password
     * @return the user if the credentials are correct, null otherwise
     */
    public User login(String userName, String password) {
        for (User user : users) {
            if (user.checkCredentials(userName, password)) {
                failedAttempts = 0;
                return user;
            }
        }
        failedAttempts++;
        return null;
    }

    public boolean isBlocked() {
        return failedAttempts >= MAX_ATTEMPTS;
    }

    public int getRemainingAttempts() {
        return MAX_ATTEMPTS - failedAttempts;
    }
}

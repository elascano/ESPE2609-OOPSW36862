/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.logincontactsbook.controller;

import ec.espe.edu.logincontactsbook.model.Contact;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class ContactFileManager {
    private final Path filePath;

    public ContactFileManager(String fileName) {
        this.filePath = Paths.get(fileName);
    }

    public List<Contact> load() {
        List<Contact> contacts = new ArrayList<>();
        if (!Files.exists(filePath)) {
            return contacts;
        }
        try {
            for (String line : Files.readAllLines(filePath, StandardCharsets.UTF_8)) {
                if (!line.isBlank()) {
                    contacts.add(Contact.fromCsv(line));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading contacts --> " + e.getMessage());
        }
        return contacts;
    }

    public void save(List<Contact> contacts) {
        List<String> lines = new ArrayList<>();
        for (Contact contact : contacts) {
            lines.add(contact.toCsv());
        }
        try {
            Files.write(filePath, lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("Error saving contacts --> " + e.getMessage());
        }
    }
}

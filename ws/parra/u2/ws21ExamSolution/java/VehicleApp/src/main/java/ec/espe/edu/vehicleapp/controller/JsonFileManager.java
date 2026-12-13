/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.espe.edu.vehicleapp.controller;

import ec.espe.edu.vehicleapp.model.Vehicle;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Carlos Parra, ByteWorks, @ESPE
 */
public class JsonFileManager {
    private static final Pattern OBJECT = Pattern.compile("\\{([^{}]*)\\}");
    private final Path filePath;

    public JsonFileManager(String fileName) {
        this.filePath = Paths.get(fileName);
    }

    public void save(Vehicle[] vehicles) {
        StringBuilder json = new StringBuilder("[\n");
        for (int i = 0; i < vehicles.length; i++) {
            Vehicle vehicle = vehicles[i];
            json.append("  {\n")
                    .append("    \"id\": ").append(vehicle.getId()).append(",\n")
                    .append("    \"brand\": \"").append(escape(vehicle.getBrand())).append("\",\n")
                    .append("    \"model\": \"").append(escape(vehicle.getModel())).append("\",\n")
                    .append("    \"year\": ").append(vehicle.getYear()).append("\n")
                    .append("  }").append(i < vehicles.length - 1 ? "," : "").append("\n");
        }
        json.append("]");
        try {
            if (filePath.getParent() != null) {
                Files.createDirectories(filePath.getParent());
            }
            Files.writeString(filePath, json.toString(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("Error saving the file --> " + e.getMessage());
        }
    }

    public Vehicle[] load() {
        if (!Files.exists(filePath)) {
            return new Vehicle[0];
        }
        try {
            String text = Files.readString(filePath, StandardCharsets.UTF_8);
            List<Vehicle> vehicles = new ArrayList<>();
            Matcher matcher = OBJECT.matcher(text);
            while (matcher.find()) {
                String body = matcher.group(1);
                vehicles.add(new Vehicle(
                        Integer.parseInt(readValue(body, "id")),
                        readValue(body, "brand"),
                        readValue(body, "model"),
                        Integer.parseInt(readValue(body, "year"))));
            }
            return vehicles.toArray(new Vehicle[0]);
        } catch (IOException | RuntimeException e) {
            System.out.println("Error reading the file --> " + e.getMessage());
            return new Vehicle[0];
        }
    }

    /**
     * Reads the value of a key from the text of one JSON object
     * @param body the text between { and }
     * @param key the name of the field
     * @return the value as text
     */
    private String readValue(String body, String key) {
        Pattern pattern = Pattern.compile("\"" + key + "\"\\s*:\\s*(?:\"((?:[^\"\\\\]|\\\\.)*)\"|(-?\\d+))");
        Matcher matcher = pattern.matcher(body);
        if (!matcher.find()) {
            throw new IllegalArgumentException("missing field " + key);
        }
        return matcher.group(1) != null ? unescape(matcher.group(1)) : matcher.group(2);
    }

    private String escape(String text) {
        return text.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private String unescape(String text) {
        return text.replace("\\\"", "\"").replace("\\\\", "\\");
    }
}

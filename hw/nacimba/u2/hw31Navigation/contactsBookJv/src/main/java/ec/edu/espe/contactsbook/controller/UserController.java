package ec.edu.espe.contactsbook.controller;

import ec.edu.espe.contactsbook.model.User;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;

/**
 * Reads the users from the file data/users.csv (line format: user|sha256|type).
 * The file is created with two default users the first time.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class UserController {

    private static final Path FILE = Paths.get("data", "users.csv");
    private static UserController instance;

    private final List<User> users = new ArrayList<>();

    public static synchronized UserController getInstance() {
        if (instance == null) {
            instance = new UserController();
        }
        return instance;
    }

    private UserController() {
        load();
    }

    public static String hash(String password) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(password.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException exception) {
            throw new IllegalStateException(exception);
        }
    }

    /** @return the user when the three values match, otherwise null. */
    public User authenticate(String userName, String password, String type) {
        String hashed = hash(password);
        for (User user : users) {
            if (user.getUserName().equals(userName)
                    && user.getPasswordHash().equals(hashed)
                    && user.getType().equals(type)) {
                return user;
            }
        }
        return null;
    }

    private void load() {
        try {
            if (!Files.exists(FILE)) {
                users.add(new User("Mateo", hash("Nacimba"), User.MANAGER));
                users.add(new User("Matias", hash("Paucar"), User.FRIEND));
                save();
                return;
            }
            for (String line : Files.readAllLines(FILE, StandardCharsets.UTF_8)) {
                String[] parts = line.split("\\|", -1);
                if (parts.length == 3) {
                    users.add(new User(parts[0], parts[1], parts[2]));
                }
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Cannot read users file: " + exception.getMessage(), exception);
        }
    }

    private void save() throws IOException {
        Files.createDirectories(FILE.getParent());
        List<String> lines = new ArrayList<>();
        for (User user : users) {
            lines.add(user.getUserName() + "|" + user.getPasswordHash() + "|" + user.getType());
        }
        Files.write(FILE, lines, StandardCharsets.UTF_8);
    }
}

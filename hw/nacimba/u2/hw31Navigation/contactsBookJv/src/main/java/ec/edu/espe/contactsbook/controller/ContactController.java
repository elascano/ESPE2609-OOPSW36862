package ec.edu.espe.contactsbook.controller;

import ec.edu.espe.contactsbook.model.Contact;
import ec.edu.espe.contactsbook.utils.DateUtils;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Stores the contacts in data/contacts.csv (one contact per line, fields separated by '|').
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class ContactController {

    private static final Path FILE = Paths.get("data", "contacts.csv");
    private static ContactController instance;

    private final List<Contact> contacts = new ArrayList<>();

    public static synchronized ContactController getInstance() {
        if (instance == null) {
            instance = new ContactController();
        }
        return instance;
    }

    private ContactController() {
        load();
    }

    // ----------------------------------------------------------------- CRUD
    public List<Contact> findAll() {
        List<Contact> copy = new ArrayList<>(contacts);
        copy.sort(Comparator.comparingInt(Contact::getId));
        return copy;
    }

    public Contact findById(int id) {
        for (Contact contact : contacts) {
            if (contact.getId() == id) {
                return contact;
            }
        }
        return null;
    }

    public boolean existsId(int id) {
        return findById(id) != null;
    }

    public boolean existsEmail(String email, int ignoreId) {
        return contacts.stream().anyMatch(c -> c.getId() != ignoreId
                && c.getEmail().equalsIgnoreCase(email));
    }

    public boolean existsCellPhone(String phone, int ignoreId) {
        return contacts.stream().anyMatch(c -> c.getId() != ignoreId
                && c.getCellPhoneNumber().equals(phone));
    }

    public void add(Contact contact) {
        contacts.add(contact);
        save();
    }

    public void update(Contact contact) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getId() == contact.getId()) {
                contacts.set(i, contact);
                save();
                return;
            }
        }
    }

    public boolean delete(int id) {
        boolean removed = contacts.removeIf(c -> c.getId() == id);
        if (removed) {
            save();
        }
        return removed;
    }

    /**
     * @param field  "All fields", "ID", "Full Name", "Email" or "Cell Phone"
     * @param text   text to look for (case insensitive, may be empty)
     * @param type   contact type or null for all
     * @param gender 'M', 'F' or 0 for all
     */
    public List<Contact> search(String field, String text, String type, char gender) {
        String needle = text.trim().toLowerCase();
        List<Contact> result = new ArrayList<>();
        for (Contact c : findAll()) {
            if (type != null && !type.equals(c.getType())) {
                continue;
            }
            if (gender != 0 && gender != c.getGender()) {
                continue;
            }
            if (needle.isEmpty() || matches(c, field, needle)) {
                result.add(c);
            }
        }
        return result;
    }

    private boolean matches(Contact c, String field, String needle) {
        String id = String.valueOf(c.getId());
        String name = c.getFullName().toLowerCase();
        String email = c.getEmail().toLowerCase();
        String phone = c.getCellPhoneNumber();
        return switch (field) {
            case "ID" -> id.equals(needle);
            case "Full Name" -> name.contains(needle);
            case "Email" -> email.contains(needle);
            case "Cell Phone" -> phone.contains(needle);
            default -> id.equals(needle) || name.contains(needle) || email.contains(needle)
                    || phone.contains(needle);
        };
    }

    /** Contacts ordered by how soon their birthday is. */
    public List<Contact> upcomingBirthdays(int limit) {
        LocalDate today = LocalDate.now();
        List<Contact> list = findAll();
        list.sort(Comparator.comparing(c -> DateUtils.nextBirthday(c.getBirthDate(), today)));
        return list.size() > limit ? list.subList(0, limit) : list;
    }

    // ---------------------------------------------------------- persistence
    private void load() {
        try {
            if (!Files.exists(FILE)) {
                seed();
                save();
                return;
            }
            for (String line : Files.readAllLines(FILE, StandardCharsets.UTF_8)) {
                Contact contact = fromLine(line);
                if (contact != null) {
                    contacts.add(contact);
                }
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Cannot read contacts file: " + exception.getMessage(), exception);
        }
    }

    private void save() {
        try {
            Files.createDirectories(FILE.getParent());
            List<String> lines = new ArrayList<>();
            for (Contact contact : findAll()) {
                lines.add(toLine(contact));
            }
            Files.write(FILE, lines, StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new IllegalStateException("Cannot save contacts file: " + exception.getMessage(), exception);
        }
    }

    private static String esc(String text) {
        return text.replace("\\", "\\\\").replace("|", "\\p").replace("\n", "\\n").replace("\r", "\\r");
    }

    private static String unesc(String text) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == '\\' && i + 1 < text.length()) {
                char next = text.charAt(++i);
                sb.append(switch (next) {
                    case 'p' -> '|';
                    case 'n' -> '\n';
                    case 'r' -> '\r';
                    default -> next;
                });
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    private static String toLine(Contact c) {
        return String.join("|", String.valueOf(c.getId()), esc(c.getFullName()), esc(c.getEmail()),
                esc(c.getCellPhoneNumber()), esc(c.getInstagram()), esc(c.getFacebook()),
                String.valueOf(c.isIsKnown()), esc(c.getType()), String.valueOf(c.getGender()),
                esc(String.join(";", c.getHobbies())), DateUtils.format(c.getBirthDate()),
                esc(c.getComments()));
    }

    private static Contact fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length != 12) {
            return null;
        }
        try {
            ArrayList<String> hobbies = new ArrayList<>();
            String hobbyText = unesc(p[9]);
            if (!hobbyText.isEmpty()) {
                hobbies.addAll(Arrays.asList(hobbyText.split(";")));
            }
            return new Contact(Integer.parseInt(p[0]), unesc(p[1]), unesc(p[2]), unesc(p[3]),
                    unesc(p[4]), unesc(p[5]), Boolean.parseBoolean(p[6]), unesc(p[7]), p[8].charAt(0),
                    hobbies, DateUtils.toDate(DateUtils.parse(p[10])), unesc(p[11]));
        } catch (RuntimeException exception) {
            return null;
        }
    }

    private void seed() {
        contacts.add(new Contact(1, "Mateo Nacimba", "mateo.nacimba@espe.edu.ec", "0991234567",
                "mateo.nacimba", "mateo.nacimba", true, "Friend", 'M',
                new ArrayList<>(List.of("Play soccer", "Reading")), date(2006, 12, 3), "Project partner"));
        contacts.add(new Contact(2, "Matias Paucar", "matias.paucar@espe.edu.ec", "0987654321",
                "matias.paucar", "", true, "Team mate", 'M',
                new ArrayList<>(List.of("Play the guitar", "Watch movies")), date(2007, 3, 25), ""));
        contacts.add(new Contact(3, "Daniela Torres", "daniela.torres@gmail.com", "0991112233",
                "dani_torres", "daniela.torres", true, "High School", 'F',
                new ArrayList<>(List.of("Cooking", "Swimming")), date(2006, 11, 30), "Math classmate"));
        contacts.add(new Contact(4, "Carlos Andrade", "carlos.andrade@hotmail.com", "0974445566",
                "", "", false, "Gym", 'M',
                new ArrayList<>(List.of("Running", "Play Basketball")), date(1999, 7, 14), "Met at the gym"));
        contacts.add(new Contact(5, "Lucia Mendoza", "lucia.mendoza@outlook.com", "0963332211",
                "lucia.m", "lucia.mendoza", true, "Family", 'F',
                new ArrayList<>(List.of("Cooking", "Reading", "Watch movies")), date(1985, 1, 20), "Aunt"));
        contacts.add(new Contact(6, "Jorge Salazar", "jorge.salazar@empresa.com", "0958887766",
                "jorge_sal", "", false, "Job", 'M',
                new ArrayList<>(List.of("Play soccer")), date(1992, 9, 9), "Coworker"));
    }

    private static java.util.Date date(int year, int month, int day) {
        return DateUtils.toDate(LocalDate.of(year, month, day));
    }
}

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Saves the buses in a JSON file and reads them again.
 *
 * @author Paucar Matias, ByteWorks, @ESPE
 */
public class BusFileManager {
    // a text value of the JSON; it can contain escaped quotes
    private static final String TEXT = "\"((?:[^\"\\\\]|\\\\.)*)\"";
    private static final Pattern BUS_PATTERN = Pattern.compile(
            "\\{\\s*\"id\":\\s*(-?\\d+),\\s*\"plate\":\\s*" + TEXT + ",\\s*\"model\":\\s*" + TEXT
            + ",\\s*\"capacity\":\\s*(\\d+),\\s*\"farePerPassenger\":\\s*([\\d.]+)\\s*\\}");

    private final Path file;

    public BusFileManager(String fileName) {
        this.file = Path.of(fileName);
    }

    public void save(List<Bus> buses) {
        List<String> objects = new ArrayList<>();
        for (Bus bus : buses) {
            objects.add(toJson(bus));
        }
        String json = objects.isEmpty() ? "[]\n" : "[\n" + String.join(",\n", objects) + "\n]\n";
        try {
            Files.writeString(file, json);
        } catch (IOException exception) {
            System.out.println("The buses could not be saved: " + exception.getMessage());
        }
    }

    public List<Bus> load() {
        List<Bus> buses = new ArrayList<>();
        if (!Files.exists(file)) {
            return buses;
        }
        try {
            Matcher matcher = BUS_PATTERN.matcher(Files.readString(file));
            while (matcher.find()) {
                buses.add(new Bus(Integer.parseInt(matcher.group(1)), unescape(matcher.group(2)),
                        unescape(matcher.group(3)), Integer.parseInt(matcher.group(4)),
                        Double.parseDouble(matcher.group(5))));
            }
        } catch (IOException exception) {
            System.out.println("The buses could not be read: " + exception.getMessage());
        }
        return buses;
    }

    private String toJson(Bus bus) {
        return String.format(Locale.US,
                "  {%n    \"id\": %d,%n    \"plate\": \"%s\",%n    \"model\": \"%s\",%n"
                + "    \"capacity\": %d,%n    \"farePerPassenger\": %.2f%n  }",
                bus.getId(), escape(bus.getPlate()), escape(bus.getModel()),
                bus.getCapacity(), bus.getFarePerPassenger());
    }

    private String escape(String text) {
        return text.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private String unescape(String text) {
        return text.replaceAll("\\\\(.)", "$1");
    }
}

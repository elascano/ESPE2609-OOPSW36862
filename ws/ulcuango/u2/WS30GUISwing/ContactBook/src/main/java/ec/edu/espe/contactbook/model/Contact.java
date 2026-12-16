package ec.edu.espe.contactbook.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a contact entry in the Contact Book.
 *
 * @author Josselyn Ulcuango, CodeLex, @ESPE
 */
public class Contact {

    private int id;
    private String fullName;
    private String email;
    private String cellPhoneNumber;
    private String instagram;
    private String facebook;
    private boolean known;
    private String type;
    private String gender;
    private List<String> hobbies;
    private LocalDate birthDate;
    private String comments;

    public Contact() {
        this.hobbies = new ArrayList<>();
    }

    public Contact(
            int id,
            String fullName,
            String email,
            String cellPhoneNumber,
            String instagram,
            String facebook,
            boolean known,
            String type,
            String gender,
            List<String> hobbies,
            LocalDate birthDate,
            String comments) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.cellPhoneNumber = cellPhoneNumber;
        this.instagram = instagram;
        this.facebook = facebook;
        this.known = known;
        this.type = type;
        this.gender = gender;
        this.hobbies = hobbies == null ? new ArrayList<>() : new ArrayList<>(hobbies);
        this.birthDate = birthDate;
        this.comments = comments;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCellPhoneNumber() {
        return cellPhoneNumber;
    }

    public void setCellPhoneNumber(String cellPhoneNumber) {
        this.cellPhoneNumber = cellPhoneNumber;
    }

    public String getInstagram() {
        return instagram;
    }

    public void setInstagram(String instagram) {
        this.instagram = instagram;
    }

    public String getFacebook() {
        return facebook;
    }

    public void setFacebook(String facebook) {
        this.facebook = facebook;
    }

    public boolean isKnown() {
        return known;
    }

    public void setKnown(boolean known) {
        this.known = known;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public List<String> getHobbies() {
        return new ArrayList<>(hobbies);
    }

    public void setHobbies(List<String> hobbies) {
        this.hobbies = hobbies == null ? new ArrayList<>() : new ArrayList<>(hobbies);
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    public String toCsvLine() {
        String hobbiesJoined = hobbies == null || hobbies.isEmpty() ? "" : String.join(" | ", hobbies);
        String birthDateText = birthDate == null ? "" : birthDate.toString();
        return String.join(",",
                escapeCsv(String.valueOf(id)),
                escapeCsv(fullName),
                escapeCsv(email),
                escapeCsv(cellPhoneNumber),
                escapeCsv(instagram),
                escapeCsv(facebook),
                escapeCsv(known ? "Yes" : "No"),
                escapeCsv(type),
                escapeCsv(gender),
                escapeCsv(hobbiesJoined),
                escapeCsv(birthDateText),
                escapeCsv(comments));
    }

    private static String escapeCsv(String value) {
        String safe = Objects.toString(value, "");
        boolean mustQuote = safe.contains(",") || safe.contains("\"") || safe.contains("\n") || safe.contains("\r");
        if (!mustQuote) {
            return safe;
        }
        return "\"" + safe.replace("\"", "\"\"") + "\"";
    }

    @Override
    public String toString() {
        String hobbiesText = (hobbies == null || hobbies.isEmpty()) ? "None" : String.join(", ", hobbies);
        String birthDateText = birthDate == null ? "" : birthDate.toString();
        return "ID: " + id + "\n"
                + "Full Name: " + Objects.toString(fullName, "") + "\n"
                + "E-mail: " + Objects.toString(email, "") + "\n"
                + "Cell Phone Number: " + Objects.toString(cellPhoneNumber, "") + "\n"
                + "Instagram: " + Objects.toString(instagram, "") + "\n"
                + "Facebook: " + Objects.toString(facebook, "") + "\n"
                + "Known: " + (known ? "Yes" : "No") + "\n"
                + "Type: " + Objects.toString(type, "") + "\n"
                + "Gender: " + Objects.toString(gender, "") + "\n"
                + "Hobbies: " + hobbiesText + "\n"
                + "Birth Date: " + birthDateText + "\n"
                + "Comments: " + Objects.toString(comments, "");
    }
}

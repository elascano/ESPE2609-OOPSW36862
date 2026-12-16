package ec.edu.espe.contactbook.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a contact entry in the Contacts Book application.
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

    /**
     * Creates a new Contact with all attributes specified.
     *
     * @param id numeric identifier of the contact
     * @param fullName full name of the contact
     * @param email email address
     * @param cellPhoneNumber cell phone number
     * @param instagram Instagram handle
     * @param facebook Facebook name
     * @param known whether the person is known
     * @param type contact relationship type
     * @param gender contact gender
     * @param hobbies list of selected hobbies
     * @param birthDate birth date (nullable)
     * @param comments additional comments
     */
    public Contact(int id, String fullName, String email, String cellPhoneNumber,
            String instagram, String facebook, boolean known, String type,
            String gender, List<String> hobbies, LocalDate birthDate, String comments) {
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
        return Collections.unmodifiableList(hobbies);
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

    /**
     * Formats the contact details for the confirmation dialog.
     *
     * @return formatted summary string matching the Contact Saved dialog
     */
    public String toSummaryString() {
        String hobbiesText = (hobbies == null || hobbies.isEmpty())
                ? "None"
                : String.join(", ", hobbies);
        String birthDateText = birthDate == null ? "" : birthDate.toString();
        String commentsText = (comments == null || comments.isBlank()) ? "None" : comments;

        return "Contact created successfully:\n\n"
                + "ID: " + id + "\n"
                + "Full Name: " + safeText(fullName) + "\n"
                + "E-mail: " + safeText(email) + "\n"
                + "Cell Phone: " + safeText(cellPhoneNumber) + "\n"
                + "Instagram: " + safeText(instagram) + "\n"
                + "Facebook: " + safeText(facebook) + "\n"
                + "Known: " + (known ? "Yes" : "No") + "\n"
                + "Type: " + safeText(type) + "\n"
                + "Gender: " + safeText(gender) + "\n"
                + "Hobbies: " + hobbiesText + "\n"
                + "Birth Date: " + birthDateText + "\n"
                + "Comments: " + commentsText;
    }

    private static String safeText(String value) {
        return value == null ? "" : value;
    }

    @Override
    public String toString() {
        return toSummaryString();
    }
}

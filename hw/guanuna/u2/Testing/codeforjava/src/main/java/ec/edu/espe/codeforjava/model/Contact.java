package ec.edu.espe.codeforjava.model;

import java.util.ArrayList;
import java.util.Date;

/**
 * Entidad de dominio que representa un contacto guardado en la agenda.
 *
 * <p>Esta clase solo contiene estado y comportamiento propio del contacto;
 * no sabe nada de Swing ni de MongoDB. La conversión a documentos se hace
 * en la capa de persistencia.</p>
 *
 * @author Cristopher Guañuna Runtime Dynamics @ESPE
 */
public class Contact {

    private int id;
    private String fullName;
    private String email;
    private String cellPhoneNumber;
    private String instagram;
    private String facebook;
    private boolean isKnow;
    private String type;
    private char gender;
    private ArrayList<String> hobbies;
    private Date birthDate;
    private String comments;

    public Contact(int id, String fullName, String email, String cellPhoneNumber,
            String instagram, String facebook, boolean isKnow, String type,
            char gender, ArrayList<String> hobbies, Date birthDate, String comments) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.cellPhoneNumber = cellPhoneNumber;
        this.instagram = instagram;
        this.facebook = facebook;
        this.isKnow = isKnow;
        this.type = type;
        this.gender = gender;
        this.hobbies = hobbies;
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

    public boolean isIsKnow() {
        return isKnow;
    }

    public void setIsKnow(boolean isKnow) {
        this.isKnow = isKnow;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public ArrayList<String> getHobbies() {
        return hobbies;
    }

    public void setHobbies(ArrayList<String> hobbies) {
        this.hobbies = hobbies;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    @Override
    public String toString() {
        return "Detalle del contacto:\n"
                + " - ID: " + id + "\n"
                + " - Nombre completo: " + fullName + "\n"
                + " - Correo: " + email + "\n"
                + " - Celular: " + cellPhoneNumber + "\n"
                + " - Instagram: " + instagram + "\n"
                + " - Facebook: " + facebook + "\n"
                + " - Conocido: " + (isKnow ? "Si" : "No") + "\n"
                + " - Tipo: " + type + "\n"
                + " - Genero: " + gender + "\n"
                + " - Pasatiempos: " + hobbies + "\n"
                + " - Fecha de nacimiento: " + birthDate + "\n"
                + " - Comentarios: " + comments;
    }
}

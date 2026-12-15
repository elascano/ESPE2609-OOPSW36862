package model;
/**
 *
 * @author Isaac Acurio, Logical Lords, @ESPE
 */

public class J {
    private String name;

    public J(String name) {
        this.name = name;
    }

    public void showInfo() {
        System.out.println("J: " + name);
    }

    @Override
    public String toString() {
        return "J: " + name;
    }
}

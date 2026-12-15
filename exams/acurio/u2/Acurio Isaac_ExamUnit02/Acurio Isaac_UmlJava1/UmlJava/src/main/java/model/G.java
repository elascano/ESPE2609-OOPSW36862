package model;
/**
 *
 * @author Isaac Acurio, Logical Lords, @ESPE
 */

public class G implements H {
    private String name;

    public G(String name) {
        this.name = name;
    }

    @Override
    public void showInfo() {
        System.out.println("G implements H: " + name);
    }

    public void useJ(J object) {
        object.showInfo();
    }

    @Override
    public String toString() {
        return "G: " + name;
    }
}

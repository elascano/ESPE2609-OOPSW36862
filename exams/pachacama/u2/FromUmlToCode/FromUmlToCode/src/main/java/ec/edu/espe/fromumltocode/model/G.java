 package ec.edu.espe.fromumltocode.model;

/**
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class G implements H {

    private int id;

    public G(int id) {
        this.id = id;
    }

    @Override
    public String showH() {
        return "G " + id + " implements H";
    }

    public String useJ(J j) {
        return "G " + id + " uses " + j;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "G{" + "id=" + id + "}";
    }
}

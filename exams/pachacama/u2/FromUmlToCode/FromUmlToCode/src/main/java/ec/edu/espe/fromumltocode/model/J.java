package ec.edu.espe.fromumltocode.model;

/**
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class J {

    private int id;

    public J(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "J{" + "id=" + id + "}";
    }
}

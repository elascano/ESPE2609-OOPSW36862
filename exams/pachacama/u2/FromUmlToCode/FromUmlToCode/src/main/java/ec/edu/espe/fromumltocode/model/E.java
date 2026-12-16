package ec.edu.espe.fromumltocode.model;

/**
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class E {

    private int id;
    
    @Override
    public String toString() {
        return "E{" + "id=" + id + "}";
    }

    public E(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    
}

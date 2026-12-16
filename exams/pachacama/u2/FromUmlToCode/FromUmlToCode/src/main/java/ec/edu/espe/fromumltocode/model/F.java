package ec.edu.espe.fromumltocode.model;

/**
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class F {

    private int id;

    @Override
    public String toString() {
        return "F{" + "id=" + id + "}";
    }
    
    public F(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    
}

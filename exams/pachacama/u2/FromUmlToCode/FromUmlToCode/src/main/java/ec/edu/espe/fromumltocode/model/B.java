package ec.edu.espe.fromumltocode.model;

import java.util.ArrayList;

/**
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class B extends A {

    private ArrayList<H> hs;
    
    @Override
    public String toString() {
        return "B{" + "id=" + getId() + ", as=" + getAs() + ", hs=" + hs + "}";
    }
    

    public B(int id, H h) {
        super(id);
        this.hs = new ArrayList<>();
        this.hs.add(h);
    }

    public void addH(H h) {
        hs.add(h);
    }

    public ArrayList<H> getHs() {
        return hs;
    }

    
}

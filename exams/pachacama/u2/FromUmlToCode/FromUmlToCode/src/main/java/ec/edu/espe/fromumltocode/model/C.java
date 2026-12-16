package ec.edu.espe.fromumltocode.model;

import java.util.ArrayList;

/**
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class C extends A {

    private ArrayList<E> es;

     @Override
    public String toString() {
        return "C{" + "id=" + getId() + ", as=" + getAs() + ", es=" + es + "}";
    }
    
    
    public C(int id) {
        super(id);
        this.es = new ArrayList<>();
    }

    public void addE(E e) {
        es.add(e);
    }

    public ArrayList<E> getEs() {
        return es;
    }

   
}

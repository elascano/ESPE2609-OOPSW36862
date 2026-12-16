package ec.edu.espe.fromumltocode.model;

import java.util.ArrayList;

/**
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class D extends A {

    private static final int MAX_ES = 5;
    private ArrayList<E> es;
    private ArrayList<F> fs;

    @Override
    public String toString() {
        return "D{" + "id=" + getId() + ", as=" + getAs() + ", es=" + es + ", fs=" + fs + "}";
    }
    
    
    public D(int id) {
        super(id);
        this.es = new ArrayList<>();
        this.fs = new ArrayList<>();
    }

    public boolean addE(E e) {
        if (es.size() >= MAX_ES) {
            return false;
        }
        es.add(e);
        return true;
    }

    public F addF(int id) {
        F f = new F(id);
        fs.add(f);
        return f;
    }

    public ArrayList<E> getEs() {
        return es;
    }

    public ArrayList<F> getFs() {
        return fs;
    }

    
}

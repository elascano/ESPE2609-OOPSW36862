package ec.edu.espe.fromumltocode.model;

import java.util.ArrayList;

/**
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class A {

    private int id;
    private ArrayList<A> as;
    
     @Override
    public String toString() {
        return "A{" + "id=" + id + ", as=" + as + "}";
    }

    public A(int id) {
        this.id = id;
        this.as = new ArrayList<>();
    }

    public A addA(int id) {
        A a = new A(id);
        as.add(a);
        return a;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ArrayList<A> getAs() {
        return as;
    }

}

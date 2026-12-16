package ec.edu.espe.exam2.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Enrique Ayala, Logical Lords, @ESPE
 */

public class B extends A {
    private final List<H> relatedInterfaces = new ArrayList<>();

    public B(String name) {
        super(name);
    }

    public void addRelatedInterface(H relatedInterface) {
        if (relatedInterface == null) {
            throw new IllegalArgumentException("The H reference cannot be null.");
        }
        relatedInterfaces.add(relatedInterface);
    }

    public List<H> getRelatedInterfaces() {
        return Collections.unmodifiableList(relatedInterfaces);
    }

    @Override
    public String displayInformation() {
        return "B -> name: " + getName() + ", related H objects: " + relatedInterfaces.size();
    }
}

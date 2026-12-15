package ec.edu.espe.exam2.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/**
 *
 * @author Enrique Ayala, Logical Lords, @ESPE
 */

public class D extends A {
    private final List<E> aggregatedObjects = new ArrayList<>();
    private final List<F> composedObjects = new ArrayList<>();

    public D(String name) {
        super(name);
    }

    public void addAggregatedObject(E object) {
        if (object == null) {
            throw new IllegalArgumentException("The E reference cannot be null.");
        }
        if (aggregatedObjects.size() >= 4) {
            throw new IllegalStateException("D can aggregate at most four E objects.");
        }
        aggregatedObjects.add(object);
    }

    public void addComposedObject(F object) {
        if (object == null) {
            throw new IllegalArgumentException("The F reference cannot be null.");
        }
        if (object.getOwner() != null) {
            throw new IllegalStateException("The F object already belongs to a D object.");
        }
        object.setOwner(this);
        composedObjects.add(object);
    }

    public List<E> getAggregatedObjects() {
        return Collections.unmodifiableList(aggregatedObjects);
    }

    public List<F> getComposedObjects() {
        return Collections.unmodifiableList(composedObjects);
    }

    @Override
    public String displayInformation() {
        return "D -> name: " + getName() + ", aggregated E objects: "
                + aggregatedObjects.size() + ", composed F objects: " + composedObjects.size();
    }
}

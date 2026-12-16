package ec.edu.espe.exam2.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Enrique Ayala, Logical Lords, @ESPE
 */

public class C extends A {
    private final List<E> aggregatedObjects = new ArrayList<>();

    public C(String name) {
        super(name);
    }

    public void addAggregatedObject(E object) {
        if (object == null) {
            throw new IllegalArgumentException("The E reference cannot be null.");
        }
        if (aggregatedObjects.size() >= 3) {
            throw new IllegalStateException("C can aggregate at most three E objects.");
        }
        aggregatedObjects.add(object);
    }

    public List<E> getAggregatedObjects() {
        return Collections.unmodifiableList(aggregatedObjects);
    }

    @Override
    public String displayInformation() {
        return "C -> name: " + getName() + ", aggregated E objects: " + aggregatedObjects.size();
    }
}

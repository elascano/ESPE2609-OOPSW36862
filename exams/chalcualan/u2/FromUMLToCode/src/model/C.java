package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class C extends A {
    private final List<E> aggregatedEs = new ArrayList<>();

    public C(String descriptiveName) {
        super(descriptiveName);
    }

    // Aggregation: E can exist independently of C.
    public void addE(E objectE) {
        Objects.requireNonNull(objectE);
        if (!aggregatedEs.contains(objectE)) {
            objectE.registerAggregatingC(this); // E may be related to at most 3 Cs.
            aggregatedEs.add(objectE);
        }
    }

    public List<E> getAggregatedEs() {
        return Collections.unmodifiableList(aggregatedEs);
    }

    @Override
    public String toString() {
        return "C{" + getDescriptiveName()
                + ", aggregated E count=" + aggregatedEs.size() + "}";
    }
}

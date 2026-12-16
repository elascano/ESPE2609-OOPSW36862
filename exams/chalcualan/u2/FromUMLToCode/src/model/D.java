package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class D extends A {
    private final List<E> aggregatedEs = new ArrayList<>();
    private final List<F> composedFs = new ArrayList<>();

    public D(String descriptiveName) {
        super(descriptiveName);
    }

    // Aggregation: each D can be associated with at most 5 Es.
    public void addE(E objectE) {
        Objects.requireNonNull(objectE);

        if (aggregatedEs.contains(objectE)) {
            return;
        }
        if (aggregatedEs.size() >= 5) {
            throw new IllegalStateException(
                    "A D object can aggregate at most 5 E objects.");
        }

        objectE.registerAggregatingD(this); // Each E can be associated with at most 4 Ds.
        aggregatedEs.add(objectE);
    }

    // Composition: each F belongs to exactly one D.
    public void addF(F objectF) {
        Objects.requireNonNull(objectF);

        if (composedFs.contains(objectF)) {
            return;
        }
        if (objectF.getOwningD() != null && objectF.getOwningD() != this) {
            throw new IllegalStateException("An F object can belong to only one D.");
        }

        composedFs.add(objectF);
        objectF.setOwningD(this);
    }

    public List<E> getAggregatedEs() {
        return Collections.unmodifiableList(aggregatedEs);
    }

    public List<F> getComposedFs() {
        return Collections.unmodifiableList(composedFs);
    }

    @Override
    public String toString() {
        return "D{" + getDescriptiveName()
                + ", aggregated E count=" + aggregatedEs.size()
                + ", composed F count=" + composedFs.size() + "}";
    }
}

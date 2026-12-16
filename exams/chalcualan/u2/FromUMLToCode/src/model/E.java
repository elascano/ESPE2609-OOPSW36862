package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class E {
    private final String descriptiveName;
    private final List<C> aggregatingCs = new ArrayList<>();
    private final List<D> aggregatingDs = new ArrayList<>();

    public E(String descriptiveName) {
        this.descriptiveName = Objects.requireNonNull(descriptiveName);
    }

    void registerAggregatingC(C objectC) {
        if (!aggregatingCs.contains(objectC)) {
            if (aggregatingCs.size() >= 3) {
                throw new IllegalStateException(
                        "An E object can be aggregated by at most 3 Cs.");
            }
            aggregatingCs.add(objectC);
        }
    }

    void registerAggregatingD(D objectD) {
        if (!aggregatingDs.contains(objectD)) {
            if (aggregatingDs.size() >= 4) {
                throw new IllegalStateException(
                        "An E object can be aggregated by at most 4 Ds.");
            }
            aggregatingDs.add(objectD);
        }
    }

    public String getDescriptiveName() {
        return descriptiveName;
    }

    public List<C> getAggregatingCs() {
        return Collections.unmodifiableList(aggregatingCs);
    }

    public List<D> getAggregatingDs() {
        return Collections.unmodifiableList(aggregatingDs);
    }

    @Override
    public String toString() {
        return "E{" + descriptiveName + "}";
    }
}

package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class B extends A {
    // Role r: each B is associated with at least one H.
    private final List<H> associatedInterfacesR = new ArrayList<>();

    public B(String descriptiveName, List<H> initialInterfacesR) {
        super(descriptiveName);
        Objects.requireNonNull(initialInterfacesR);

        if (initialInterfacesR.isEmpty()) {
            throw new IllegalArgumentException(
                    "B must be associated with at least one H.");
        }

        for (H interfaceH : initialInterfacesR) {
            addAssociatedInterfaceR(interfaceH);
        }
    }

    public void addAssociatedInterfaceR(H interfaceH) {
        Objects.requireNonNull(interfaceH);
        if (!associatedInterfacesR.contains(interfaceH)) {
            associatedInterfacesR.add(interfaceH);
        }
    }

    public List<H> getAssociatedInterfacesR() {
        return Collections.unmodifiableList(associatedInterfacesR);
    }

    @Override
    public String toString() {
        return "B{" + getDescriptiveName()
                + ", associated H count=" + associatedInterfacesR.size() + "}";
    }
}

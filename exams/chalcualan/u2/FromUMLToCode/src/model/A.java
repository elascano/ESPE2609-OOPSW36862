package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class A {
    private final String descriptiveName;
    private A parentA;
    private final List<A> childAs = new ArrayList<>();

    public A(String descriptiveName) {
        this.descriptiveName = Objects.requireNonNull(descriptiveName);
    }

    public void addChildA(A childA) {
        Objects.requireNonNull(childA);

        if (childA == this) {
            throw new IllegalArgumentException("An A object cannot contain itself.");
        }
        if (childA.parentA != null && childA.parentA != this) {
            throw new IllegalStateException("The child A already has a parent.");
        }

        // Prevent circular parent-child relationships.
        A currentA = this;
        while (currentA != null) {
            if (currentA == childA) {
                throw new IllegalArgumentException("This association would create a cycle.");
            }
            currentA = currentA.parentA;
        }

        if (!childAs.contains(childA)) {
            childAs.add(childA);
            childA.parentA = this;
        }
    }

    public void removeChildA(A childA) {
        if (childAs.remove(childA)) {
            childA.parentA = null;
        }
    }

    public String getDescriptiveName() {
        return descriptiveName;
    }

    public A getParentA() {
        return parentA;
    }

    public List<A> getChildAs() {
        return Collections.unmodifiableList(childAs);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "{descriptiveName='" + descriptiveName + "'}";
    }
}

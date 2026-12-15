package ec.edu.espe.exam2.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class A {
    private String name;
    private A parent;
    private final List<A> childObjects = new ArrayList<>();

    public A(String name) {
        setName(name);
    }

    public final String getName() {
        return name;
    }

    public final void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("The name cannot be empty.");
        }
        this.name = name;
    }

    public final A getParent() {
        return parent;
    }

    public final List<A> getChildObjects() {
        return Collections.unmodifiableList(childObjects);
    }

    /** Adds a child while preserving the one-parent composition relationship. */
    public final void addChild(A child) {
        if (child == null || child == this) {
            throw new IllegalArgumentException("A child must be a different, non-null object.");
        }
        if (child.parent != null) {
            throw new IllegalStateException("The child already belongs to another parent.");
        }
        child.parent = this;
        childObjects.add(child);
    }

    public String displayInformation() {
        return "A -> name: " + name + ", children: " + childObjects.size();
    }
}

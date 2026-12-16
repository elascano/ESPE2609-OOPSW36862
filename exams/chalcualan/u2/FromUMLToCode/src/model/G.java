package model;

import java.util.Objects;

public class G implements H {
    private final String descriptiveName;
    private final J dependencyJ;

    public G(String descriptiveName, J dependencyJ) {
        this.descriptiveName = Objects.requireNonNull(descriptiveName);
        this.dependencyJ = Objects.requireNonNull(dependencyJ);
    }

    @Override
    public String getInterfaceDescription() {
        return "H implementation provided by " + descriptiveName;
    }

    public J getDependencyJ() {
        return dependencyJ;
    }

    @Override
    public String toString() {
        return "G{" + descriptiveName + ", dependency=" + dependencyJ + "}";
    }
}

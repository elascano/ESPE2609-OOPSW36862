package model;

import java.util.Objects;

public class J {
    private final String descriptiveName;

    public J(String descriptiveName) {
        this.descriptiveName = Objects.requireNonNull(descriptiveName);
    }

    public String getDescriptiveName() {
        return descriptiveName;
    }

    @Override
    public String toString() {
        return "J{" + descriptiveName + "}";
    }
}

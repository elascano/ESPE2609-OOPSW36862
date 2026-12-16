package model;

import java.util.Objects;

public class F {
    private final String descriptiveName;
    private D owningD;

    public F(String descriptiveName) {
        this.descriptiveName = Objects.requireNonNull(descriptiveName);
    }

    void setOwningD(D owningD) {
        this.owningD = owningD;
    }

    public D getOwningD() {
        return owningD;
    }

    public String getDescriptiveName() {
        return descriptiveName;
    }

    @Override
    public String toString() {
        return "F{" + descriptiveName + "}";
    }
}

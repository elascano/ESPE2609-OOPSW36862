package ec.edu.espe.diagram.model;

public class E {
    private String name;

    public E(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "E{name=" + name + "}";
    }
}

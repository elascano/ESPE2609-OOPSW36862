package ec.edu.espe.diagram.model;

public class F {
    private int code;

    public F(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return "F{code=" + code + "}";
    }
}

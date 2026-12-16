package ec.edu.espe.FromUmlToCode.controller;

import ec.edu.espe.FromUmlToCode.model.A;
import ec.edu.espe.FromUmlToCode.model.C;
import ec.edu.espe.FromUmlToCode.model.B;
import ec.edu.espe.FromUmlToCode.model.D;
import ec.edu.espe.FromUmlToCode.model.G;
import ec.edu.espe.FromUmlToCode.model.E;
import ec.edu.espe.FromUmlToCode.model.J;
import java.util.List;

public class UmlController {
    public List<String> runDemo() {
        J j = new J(1);
        G g = new G(1);
        g.useJ(j);
        g.execute();
        A a = new A(1);
        a.addPart(new A(2));
        List<E> eList = List.of(new E(1), new E(2));
        B b = new B(3, g);
        C c = new C(4, eList);
        D d = new D(5, eList);
        return List.of(
                j.toString(),
                g.toString(),
                a.toString(),
                b.toString(),
                c.toString(),
                d.toString()
        );
    }
}

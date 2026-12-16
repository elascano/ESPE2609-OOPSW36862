package ec.edu.espe.fromumltocode.view;

import ec.edu.espe.fromumltocode.model.A;
import ec.edu.espe.fromumltocode.model.B;
import ec.edu.espe.fromumltocode.model.C;
import ec.edu.espe.fromumltocode.model.D;
import ec.edu.espe.fromumltocode.model.E;
import ec.edu.espe.fromumltocode.model.F;
import ec.edu.espe.fromumltocode.model.G;
import ec.edu.espe.fromumltocode.model.H;
import ec.edu.espe.fromumltocode.model.J;

/**
 *
 * @author Andrés Pachacama, ByteWorks, @ESPE
 */
public class FromUmlToCode {

    public static void main(String[] args) {
        System.out.println("===== From UML to Code =====");

        A a = new A(1);
        A childA = a.addA(2);
        childA.addA(3);
        System.out.println("A (recursive composition): " + a);

        G g = new G(1);
        H h = g;
        B b = new B(4, h);
        b.addH(new G(2));
        System.out.println("B (association r with H): " + b);

        E e1 = new E(1);
        E e2 = new E(2);
        C c = new C(5);
        c.addE(e1);
        c.addE(e2);
        System.out.println("C (aggregation with E): " + c);

        D d = new D(6);
        for (int id = 1; id <= 6; id++) {
            boolean added = d.addE(new E(id + 10));
            if (!added) {
                System.out.println("D cannot have more than 5 E objects");
            }
        }
        d.addF(1);
        d.addF(2);
        System.out.println("D (aggregation with E, composition with F): " + d);

        F f = d.getFs().get(0);
        System.out.println("F (part of D): " + f);

        J j = new J(1);
        System.out.println("G (realization of H): " + h.showH());
        System.out.println("G (dependency on J): " + g.useJ(j));

        A polymorphicA = new D(7);
        System.out.println("Polymorphism, D as A: " + polymorphicA);
    }
}

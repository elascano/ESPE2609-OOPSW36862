package ec.edu.espe.diagram.view;

import ec.edu.espe.diagram.model.A;
import ec.edu.espe.diagram.model.B;
import ec.edu.espe.diagram.model.C;
import ec.edu.espe.diagram.model.D;
import ec.edu.espe.diagram.model.E;
import ec.edu.espe.diagram.model.G;
import ec.edu.espe.diagram.model.J;

public class MainProgram {
    public static void main(String[] args) {
        A objA = new A("A1");
        A subA = new A("A2");
        objA.addSubPart(subA);

        G objG = new G("G1");
        J objJ = new J("Hello from J");

        B objB = new B("B1");
        objB.addH(objG);

        E e1 = new E("E1");
        E e2 = new E("E2");

        C objC = new C("C1");
        objC.addE(e1);

        D objD = new D("D1");
        objD.addE(e1);
        objD.addE(e2);
        objD.createF(200);

        System.out.println("=== Class Diagram Objects ===");
        System.out.println(objA);
        System.out.println(objB);
        System.out.println(objC);
        System.out.println(objD);
        System.out.println(objG);

        objG.doAction();
        objG.useJ(objJ);
    }
}

package view;

import java.util.List;
import model.A;
import model.B;
import model.C;
import model.D;
import model.E;
import model.F;
import model.G;
import model.H;
import model.J;

public class Main {
    public static void main(String[] args) {
        // A -- A: recursive composition
        A parentA = new A("Parent A");
        A childAOne = new A("Child A 1");
        A childATwo = new A("Child A 2");
        parentA.addChildA(childAOne);
        parentA.addChildA(childATwo);

        // G implements H and depends on J.
        J helperJ = new J("Helper J");
        G implementationG = new G("Implementation G", helperJ);

        // B -- H: association through role r.
        B objectB = new B("Object B", List.of(implementationG));

        // C -- E: aggregation.
        C objectC = new C("Object C");
        E objectE = new E("Object E");
        objectC.addE(objectE);

        // D -- E: aggregation.
        D objectD = new D("Object D");
        objectD.addE(objectE);

        // D -- F: composition.
        F objectF = new F("Object F");
        objectD.addF(objectF);

        System.out.println("========== UML CLASS DIAGRAM ==========");

        System.out.println("\\nCLASS A:");
        System.out.println(parentA);
        System.out.println("Children: " + parentA.getChildAs());

        System.out.println("\\nCLASS B:");
        System.out.println(objectB);
        System.out.println("Associated H objects: "
                + objectB.getAssociatedInterfacesR());

        System.out.println("\\nCLASS C:");
        System.out.println(objectC);
        System.out.println("Aggregated E objects: "
                + objectC.getAggregatedEs());

        System.out.println("\\nCLASS D:");
        System.out.println(objectD);
        System.out.println("Aggregated E objects: "
                + objectD.getAggregatedEs());
        System.out.println("Composed F objects: "
                + objectD.getComposedFs());

        System.out.println("\\nCLASS E:");
        System.out.println(objectE);
        System.out.println("Related C objects: "
                + objectE.getAggregatingCs());
        System.out.println("Related D objects: "
                + objectE.getAggregatingDs());

        System.out.println("\\nCLASS F:");
        System.out.println(objectF);
        System.out.println("Owning D: " + objectF.getOwningD());

        System.out.println("\\nCLASS G:");
        System.out.println(implementationG);
        System.out.println(implementationG.getInterfaceDescription());

        System.out.println("\\nCLASS H:");
        H interfaceReference = implementationG;
        System.out.println(interfaceReference.getInterfaceDescription());

        System.out.println("\\nCLASS J:");
        System.out.println(helperJ);

        System.out.println("\\n========== END PROGRAM ==========");
    }
}

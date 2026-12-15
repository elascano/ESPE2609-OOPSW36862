package ec.edu.espe.exam2.controller;

import ec.edu.espe.exam2.model.A;
import ec.edu.espe.exam2.model.B;
import ec.edu.espe.exam2.model.C;
import ec.edu.espe.exam2.model.D;
import ec.edu.espe.exam2.model.E;
import ec.edu.espe.exam2.model.F;
import ec.edu.espe.exam2.model.G;
import ec.edu.espe.exam2.model.H;
import ec.edu.espe.exam2.model.I;
import ec.edu.espe.exam2.model.J;
import java.util.ArrayList;
import java.util.List;


public class DiagramController {

    public List<String> createDemonstration() {
        List<String> outputLines = new ArrayList<>();

        A parentObject = new A("Parent A");
        B objectB = new B("B object");
        C objectC = new C("C object");
        D objectD = new D("D object");

        parentObject.addChild(objectB);
        parentObject.addChild(objectC);
        parentObject.addChild(objectD);

        E sharedE = new E("Shared E object");
        E secondE = new E("Second E object");
        objectC.addAggregatedObject(sharedE);
        objectD.addAggregatedObject(sharedE);
        objectD.addAggregatedObject(secondE);

        F firstF = new F("First F object");
        F secondF = new F("Second F object");
        objectD.addComposedObject(firstF);
        objectD.addComposedObject(secondF);

        G objectG = new G("G object");
        H interfaceReference = objectG;
        objectB.addRelatedInterface(interfaceReference);

        J objectJ = new J("Information supplied by J");
        I objectI = new I("Independent I object");

        outputLines.add("Class Diagram In Code");
        outputLines.add(parentObject.displayInformation());
        outputLines.add("Children of A:");
        for (A childObject : parentObject.getChildObjects()) {
            outputLines.add("  " + childObject.displayInformation());
        }
        outputLines.add("B association with H: "
                + objectB.getRelatedInterfaces().get(0).getInterfaceDescription());
        outputLines.add("C aggregation: " + objectC.getAggregatedObjects());
        outputLines.add("D aggregation: " + objectD.getAggregatedObjects());
        outputLines.add("D composition: " + objectD.getComposedObjects());
        outputLines.add("G implements H: " + objectG.getInterfaceDescription());
        outputLines.add("G uses J: " + objectG.useDependency(objectJ));
        outputLines.add("I object: " + objectI);
        outputLines.add("=== END OF DEMONSTRATION ===");

        return outputLines;
    }
}

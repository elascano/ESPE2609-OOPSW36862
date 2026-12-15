/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.exam2.controller;

import ec.edu.espe.exam2.model.A;
import ec.edu.espe.exam2.model.B;
import ec.edu.espe.exam2.model.C;
import ec.edu.espe.exam2.model.D;
import ec.edu.espe.exam2.model.E;
import ec.edu.espe.exam2.model.G;
import ec.edu.espe.exam2.model.J;
import ec.edu.espe.exam2.view.ConsoleView;
public class DiagramController {

    private final ConsoleView consoleView;

    public DiagramController(ConsoleView consoleView) {
        this.consoleView = consoleView;
    }
    
    public void run() {
        A instanceA = new A();
        instanceA.addComposedChild();

        B instanceB = new B();
        C instanceC = new C();
        D instanceD = new D();
        E instanceE = new E();
        G instanceG = new G();
        J instanceJ = new J();

        instanceB.addH(instanceG);
        instanceC.addE(instanceE);
        instanceD.addE(instanceE);
        instanceD.addF();
        instanceG.useJ(instanceJ);

        Object[] instances = {
            instanceA,
            instanceB,
            instanceC,
            instanceD,
            instanceE,
            instanceG,
            instanceJ
        };
        consoleView.showInstances(instances);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.umltocode.controller;


import ec.edu.espe.umltocode.model.A;
import ec.edu.espe.umltocode.model.B;
import ec.edu.espe.umltocode.model.C;
import ec.edu.espe.umltocode.model.D;
import ec.edu.espe.umltocode.model.E;
import ec.edu.espe.umltocode.model.G;
import ec.edu.espe.umltocode.model.J;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Ostin Torres, CodeLex, @ESPE
 */
public class ControllerOfDiagram {
    private List<A> aInstances;
    private List<E> eInstances;
    private List<G> gInstances;
    private List<J> jInstances;

    public ControllerOfDiagram() {
        this.aInstances = new ArrayList<>();
        this.eInstances = new ArrayList<>();
        this.gInstances = new ArrayList<>();
        this.jInstances = new ArrayList<>();
    }

    public void initializeSampleObjects() {
        G g1 = new G("G-Alpha");
        G g2 = new G("G-Beta");
        gInstances.add(g1);
        gInstances.add(g2);

        J j1 = new J("J-Service");
        jInstances.add(j1);

        E e1 = new E("E-01");
        E e2 = new E("E-02");
        E e3 = new E("E-03");
        eInstances.add(e1);
        eInstances.add(e2);
        eInstances.add(e3);

        B b1 = new B("B-100", g1);
        b1.addH(g2);

        C c1 = new C("C-200");
        c1.addE(e1);
        c1.addE(e2);

        D d1 = new D("D-300");
        d1.addE(e2);
        d1.addE(e3);
        d1.createAndAddF("F-Part1");
        d1.createAndAddF("F-Part2");

        b1.addSubPart(c1);
        b1.addSubPart(d1);

        aInstances.add(b1);
        aInstances.add(c1);
        aInstances.add(d1);
    }

    public B createB(String id, G initialG) {
        B b = new B(id, initialG);
        aInstances.add(b);
        return b;
    }

    public C createC(String id) {
        C c = new C(id);
        aInstances.add(c);
        return c;
    }

    public D createD(String id) {
        D d = new D(id);
        aInstances.add(d);
        return d;
    }

    public E createE(String code) {
        E e = new E(code);
        eInstances.add(e);
        return e;
    }

    public G createG(String label) {
        G g = new G(label);
        gInstances.add(g);
        return g;
    }

    public J createJ(String serviceName) {
        J j = new J(serviceName);
        jInstances.add(j);
        return j;
    }

    public List<A> getAInstances() {
        return aInstances;
    }

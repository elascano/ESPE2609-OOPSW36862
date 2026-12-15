/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src.main.java.Exam2Code.view;


import java.util.Scanner;
import src.main.java.Exam2Code.model.A;
import src.main.java.Exam2Code.model.B;
import src.main.java.Exam2Code.model.C;
import src.main.java.Exam2Code.model.D;
import src.main.java.Exam2Code.model.E;
import src.main.java.Exam2Code.model.F;
import src.main.java.Exam2Code.model.G;
import src.main.java.Exam2Code.model.J;

/**
 *
 * @author Mateo Nacimba
 */




public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

       
        B b = new B(1, "Object B");
        C c = new C(2, "Object C");
        D d = new D(3, "Object D");

        A parent = new A(10, "Parent A");
        A child = new A(11, "Child A");

        E e1 = new E(1, "Element E1");
        E e2 = new E(2, "Element E2");

        F f1 = new F(1, "Component F1");
        F f2 = new F(2, "Component F2");

        G g = new G(1, "Object G");
        J j = new J(1, "Object J");

        
        parent.addChild(child);

        c.addE(e1);

        d.addE(e2);
        d.addF(f1);
        d.addF(f2);

        b.addH(g);

        boolean running = true;

        while (running) {

            System.out.println("\n===== UML CLASS DIAGRAM =====");
            System.out.println("1. Show class A");
            System.out.println("2. Show class B");
            System.out.println("3. Show class C");
            System.out.println("4. Show class D");
            System.out.println("5. Show class E");
            System.out.println("6. Show class F");
            System.out.println("7. Show class G");
            System.out.println("8. Show class J");
            System.out.println("9. Show all relationships");
            System.out.println("0. Exit");

            System.out.print("Choose an option: ");

            int option = scanner.nextInt();

            switch (option) {

                case 1:
                    parent.showInfo();
                    System.out.println("Children: " +
                        parent.getChildren());
                    break;

                case 2:
                    b.showInfo();
                    break;

                case 3:
                    c.showInfo();
                    for (E e : c.getElements()) {
                        e.showInfo();
                    }
                    break;

                case 4:
                    d.showInfo();
                    for (E e : d.getElements()) {
                        e.showInfo();
                    }
                    for (F f : d.getComponents()) {
                        f.showInfo();
                    }
                    break;

                case 5:
                    e1.showInfo();
                    e2.showInfo();
                    break;

                case 6:
                    f1.showInfo();
                    f2.showInfo();
                    break;

                case 7:
                    g.showInfo();
                    g.performAction();
                    break;

                case 8:
                    j.showInfo();
                    break;

                case 9:
                    System.out.println("\n--- RELATIONSHIPS ---");

                    System.out.println("B inherits from A");
                    System.out.println("C inherits from A");
                    System.out.println("D inherits from A");

                    System.out.println("A contains child A objects");
                    System.out.println("B is associated with H");

                    System.out.println("C aggregates E");
                    System.out.println("D aggregates E");

                    System.out.println("D composes F");

                    System.out.println("G implements H");

                    System.out.println("G depends on J");

                    g.useJ(j);

                    break;

                case 0:
                    running = false;
                    System.out.println("Program finished.");
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }

        scanner.close();
    }
}

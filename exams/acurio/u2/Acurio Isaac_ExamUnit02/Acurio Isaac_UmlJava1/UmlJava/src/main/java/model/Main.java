package model;
/**
 *
 * @author Isaac Acurio, Logical Lords, @ESPE
 */


public class Main {
    public static void main(String[] args) {
        A a = new A("Parent");
        B b = new B("Object B");
        C c = new C("Object C");
        D d = new D("Object D");
        E e = new E("Object E");
        G g = new G("Object G");
        H h = g;
        J j = new J("Object J");

        a.addChild(b);
        a.addChild(c);
        a.addChild(d);

        b.setHelper(h);
        c.setElement(e);
        d.setElement(e);
        F f = d.addPart("Object F");

        System.out.println("UML CLASS DIAGRAM");
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
        System.out.println(g);
        System.out.println(j);

        System.out.println("Children of A: " + a.getChildrenCount());
        b.useHelper();
        g.useJ(j);

        A object = new B("Another B");
        System.out.println("Polymorphism: " + object);
    }
}

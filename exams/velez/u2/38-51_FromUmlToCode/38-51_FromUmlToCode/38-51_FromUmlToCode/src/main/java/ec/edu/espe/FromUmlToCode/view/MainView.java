package ec.edu.espe.FromUmlToCode.view;

import ec.edu.espe.FromUmlToCode.controller.UmlController;

public class MainView {
    public static void main(String[] args) {
        UmlController controller = new UmlController();
        for (String line : controller.runDemo()) {
            System.out.println(line);
        }
    }
}

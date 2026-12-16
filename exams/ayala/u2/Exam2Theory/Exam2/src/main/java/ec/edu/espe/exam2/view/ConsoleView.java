package ec.edu.espe.exam2.view;

import ec.edu.espe.exam2.controller.DiagramController;
import java.util.List;


public class ConsoleView {

    private final DiagramController diagramController;

    public ConsoleView() {
        diagramController = new DiagramController();
    }

    public void start() {
        List<String> outputLines = diagramController.createDemonstration();
        for (String line : outputLines) {
            System.out.println(line);
        }
    }

    public static void main(String[] args) {
        new ConsoleView().start();
    }
}

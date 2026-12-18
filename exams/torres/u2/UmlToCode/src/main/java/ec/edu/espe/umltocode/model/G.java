/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.umltocode.model;

/**
 *
 * @author Ostin Torres, CodeLex, @ESPE
 */
public class G implements H {
    private String label;

    public G(String label) {
        this.label = label;
    }

    public String useDependencyJ(J dependency) {
        if (dependency != null) {
            return dependency.performTask(this.label);
        }
        return "No dependency J provided";
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

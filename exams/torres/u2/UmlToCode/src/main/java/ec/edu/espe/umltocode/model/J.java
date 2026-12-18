/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.umltocode.model;

/**
 *
 * @author Ostin Torres, CodeLex, @ESPE
 */
public class J {
    private String serviceName;

    public J(String serviceName) {
        this.serviceName = serviceName;
    }

    public String performTask(String input) {
        return "J[" + serviceName + "] processed: " + input;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public String toString() {
        return "J{serviceName='" + serviceName + "'}";
    }
}

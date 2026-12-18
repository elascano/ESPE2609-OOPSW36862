/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.umltocode.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Ostin Torres, CodeLex, @ESPE
 */
public class C extends A {
    private List<E> aggregatedEs;

    public C(String id) {
        super(id);
        this.aggregatedEs = new ArrayList<>();
    }

    public boolean addE(E e) {
        if (e != null && aggregatedEs.size() < 3) {
            aggregatedEs.add(e);
            return true;
        }
        return false;
    }

    public List<E> getAggregatedEs() {
        return aggregatedEs;
    }

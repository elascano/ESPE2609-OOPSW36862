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
public class D extends A {
    private List<E> aggregatedEs;
    private List<F> composedFs;

    public D(String id) {
        super(id);
        this.aggregatedEs = new ArrayList<>();
        this.composedFs = new ArrayList<>();
    }

    public boolean addE(E e) {
        if (e != null && aggregatedEs.size() < 4) {
            aggregatedEs.add(e);
            return true;
        }
        return false;
    }

    public void createAndAddF(String fName) {
        this.composedFs.add(new F(fName));
    }

    public List<E> getAggregatedEs() {
        return aggregatedEs;
    }

    public void setAggregatedEs(List<E> aggregatedEs) {
        if (aggregatedEs != null && aggregatedEs.size() <= 4) {
            this.aggregatedEs = aggregatedEs;
        }
    }

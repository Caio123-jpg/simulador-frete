package com.example.simuladorfrete.model;

public class FreteRequest {
    private double pesoKg = 0;
    private boolean expresso;

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public boolean isExpresso() {
        return expresso;
    }

    public void setExpresso(boolean expresso) {
        this.expresso = expresso;
    }
}

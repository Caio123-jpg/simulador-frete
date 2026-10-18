package com.example.simuladorfrete.model;

public class FreteResponse {
    private double valorFrete;
    private int prazoDias;
    private String tipoServico;

    public FreteResponse(double valorFrete,  int prazoDias, String tipoServico) {
        this.valorFrete = valorFrete;
        this.prazoDias = prazoDias;
        this.tipoServico = tipoServico;
    }

    public double getValorFrete() {
        return valorFrete;
    }

    public int getPrazoDias() {
        return prazoDias;
    }

    public String getTipoServico() {
        return tipoServico;
    }
}

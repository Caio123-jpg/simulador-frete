package com.example.simuladorfrete.service;

import com.example.simuladorfrete.model.FreteRequest;
import com.example.simuladorfrete.model.FreteResponse;
import org.springframework.stereotype.Service;

@Service
public class FreteService {
    private double valor = 15.0;
    private double valorKG = 5.0;
    private int valorPrazo = 5;
    private int valorExpresso = 2;
    private double valorAcrescimo = 1.5;

    public FreteResponse calcularFrete(FreteRequest request) {
        double valorBase = valor;
        double custoPorKg = valorKG;

        double valorTotal = valorBase + (request.getPesoKg() * custoPorKg);
        int prazo = valorPrazo;
        String tipo = "Envio Normal!";

        if (request.isExpresso()) {
            valorTotal *= valorAcrescimo;
            prazo = valorExpresso;
            tipo = "Envio Expresso!";
        }

        return new FreteResponse(valorTotal, prazo, tipo);
    }
}

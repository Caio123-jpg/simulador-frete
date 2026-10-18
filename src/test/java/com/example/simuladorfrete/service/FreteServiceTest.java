package com.example.simuladorfrete.service;

import com.example.simuladorfrete.model.FreteRequest;
import com.example.simuladorfrete.model.FreteResponse;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FreteServiceTest {

    private final FreteService freteService = new FreteService();

    @Test
    void deveCalcularFreteNormal() {
        FreteRequest request = new FreteRequest();
        request.setPesoKg(2);
        request.setExpresso(false);

        FreteResponse response = freteService.calcularFrete(request);

        assertThat(response.getValorFrete()).isEqualTo(25.0);
        assertThat(response.getPrazoDias()).isEqualTo(5);
        assertThat(response.getTipoServico()).isEqualTo("Envio Normal!");
    }

    @Test
    void deveCalcularFreteExpresso() {
        FreteRequest request = new FreteRequest();
        request.setPesoKg(2);
        request.setExpresso(true);

        FreteResponse response = freteService.calcularFrete(request);

        assertThat(response.getValorFrete()).isEqualTo(37.5);
        assertThat(response.getPrazoDias()).isEqualTo(2);
        assertThat(response.getTipoServico()).isEqualTo("Envio Expresso!");
    }
}

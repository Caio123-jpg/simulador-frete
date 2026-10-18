package com.example.simuladorfrete.controller;

import com.example.simuladorfrete.model.FreteRequest;
import com.example.simuladorfrete.model.FreteResponse;
import com.example.simuladorfrete.service.FreteService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/frete")
public class FreteController {

    private final FreteService freteService;

    public FreteController(FreteService freteService) {
        this.freteService = freteService;
    }

    @PostMapping
    public FreteResponse calcular(@RequestBody FreteRequest request) {
        return freteService.calcularFrete(request);
    }
}

package com.example.simuladorfrete;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SimuladorFreteApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveCalcularFreteExpressoPeloEndpoint() throws Exception {
        mockMvc.perform(post("/api/frete")
                        .contentType("application/json")
                        .content("""
                                {
                                  "pesoKg": 2,
                                  "expresso": true
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.valorFrete").value(37.5))
                .andExpect(jsonPath("$.prazoDias").value(2))
                .andExpect(jsonPath("$.tipoServico").value("Envio Expresso!"));
    }

}

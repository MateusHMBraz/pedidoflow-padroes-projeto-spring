package com.pedidoflow.controller;

import com.pedidoflow.dto.CotacaoFreteResponse;
import com.pedidoflow.strategy.FreteStrategyFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/frete")
public class FreteController {

    private final FreteStrategyFactory freteFactory;

    public FreteController(FreteStrategyFactory freteFactory) {
        this.freteFactory = freteFactory;
    }

    /** Compara todos os tipos de frete de uma vez, ex.: GET /frete/cotacoes?valor=100&uf=SP */
    @GetMapping("/cotacoes")
    public List<CotacaoFreteResponse> cotar(@RequestParam BigDecimal valor, @RequestParam String uf) {
        return freteFactory.todas().stream()
                .map(s -> new CotacaoFreteResponse(s.tipo(), s.calcular(valor, uf), s.prazoEmDias(uf)))
                .toList();
    }
}

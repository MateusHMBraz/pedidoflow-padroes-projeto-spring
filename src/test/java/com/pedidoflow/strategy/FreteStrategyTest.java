package com.pedidoflow.strategy;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FreteStrategyTest {

    private static final BigDecimal CEM = new BigDecimal("100.00");

    @Test
    void pacNaMesmaUf() {
        assertEquals(new BigDecimal("17.00"), new FretePacStrategy().calcular(CEM, "MG"));
    }

    @Test
    void pacEmOutraUfCobraAdicional() {
        assertEquals(new BigDecimal("25.00"), new FretePacStrategy().calcular(CEM, "SP"));
    }

    @Test
    void sedexNaMesmaUf() {
        assertEquals(new BigDecimal("30.00"), new FreteSedexStrategy().calcular(CEM, "MG"));
    }

    @Test
    void sedexEmOutraUfCobraAdicional() {
        assertEquals(new BigDecimal("45.00"), new FreteSedexStrategy().calcular(CEM, "SP"));
    }

    @Test
    void retiradaNaoCobraFrete() {
        assertEquals(new BigDecimal("0.00"), new FreteRetiradaStrategy().calcular(CEM, "RJ"));
    }

    @Test
    void sedexEMaisRapidoQuePac() {
        assertEquals(2, new FreteSedexStrategy().prazoEmDias("MG"));
        assertEquals(7, new FretePacStrategy().prazoEmDias("MG"));
    }
}

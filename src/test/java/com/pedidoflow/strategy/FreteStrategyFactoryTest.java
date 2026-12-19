package com.pedidoflow.strategy;

import com.pedidoflow.model.TipoFrete;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FreteStrategyFactoryTest {

    private final FreteStrategyFactory factory = new FreteStrategyFactory(List.of(
            new FretePacStrategy(), new FreteSedexStrategy(), new FreteRetiradaStrategy()));

    @Test
    void devolveAStrategyCorretaParaCadaTipo() {
        assertInstanceOf(FretePacStrategy.class, factory.obter(TipoFrete.PAC));
        assertInstanceOf(FreteSedexStrategy.class, factory.obter(TipoFrete.SEDEX));
        assertInstanceOf(FreteRetiradaStrategy.class, factory.obter(TipoFrete.RETIRADA));
    }

    @Test
    void listaTodasAsStrategies() {
        assertEquals(3, factory.todas().size());
    }

    @Test
    void falhaQuandoNaoHaStrategyParaOTipo() {
        FreteStrategyFactory semNada = new FreteStrategyFactory(List.of());
        assertThrows(IllegalArgumentException.class, () -> semNada.obter(TipoFrete.PAC));
    }
}

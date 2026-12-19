package com.pedidoflow.strategy;

import com.pedidoflow.model.TipoFrete;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Padrao FACTORY: entrega a Strategy certa para cada TipoFrete.
 * O Spring injeta TODAS as implementacoes de FreteStrategy na lista; para criar um
 * novo tipo de frete basta criar outra classe @Component, sem mexer aqui (Open/Closed).
 */
@Component
public class FreteStrategyFactory {

    private final Map<TipoFrete, FreteStrategy> estrategias = new EnumMap<>(TipoFrete.class);

    public FreteStrategyFactory(List<FreteStrategy> implementacoes) {
        for (FreteStrategy estrategia : implementacoes) {
            estrategias.put(estrategia.tipo(), estrategia);
        }
    }

    public FreteStrategy obter(TipoFrete tipo) {
        FreteStrategy estrategia = estrategias.get(tipo);
        if (estrategia == null) {
            throw new IllegalArgumentException("Nenhuma estrategia de frete para: " + tipo);
        }
        return estrategia;
    }

    public Collection<FreteStrategy> todas() {
        return estrategias.values();
    }
}

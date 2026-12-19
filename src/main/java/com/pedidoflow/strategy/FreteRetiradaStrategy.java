package com.pedidoflow.strategy;

import com.pedidoflow.model.TipoFrete;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Retirada na loja: sem custo e sem prazo de entrega. */
@Component
public class FreteRetiradaStrategy implements FreteStrategy {

    @Override
    public TipoFrete tipo() {
        return TipoFrete.RETIRADA;
    }

    @Override
    public BigDecimal calcular(BigDecimal valorProdutos, String ufDestino) {
        return BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public int prazoEmDias(String ufDestino) {
        return 0;
    }
}

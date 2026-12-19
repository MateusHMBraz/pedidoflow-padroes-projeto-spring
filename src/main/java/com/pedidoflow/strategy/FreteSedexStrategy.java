package com.pedidoflow.strategy;

import com.pedidoflow.model.TipoFrete;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** SEDEX: mais caro e mais rapido. R$ 25 + 5% do valor (+ R$ 15 se for de outro estado). */
@Component
public class FreteSedexStrategy implements FreteStrategy {

    @Override
    public TipoFrete tipo() {
        return TipoFrete.SEDEX;
    }

    @Override
    public BigDecimal calcular(BigDecimal valorProdutos, String ufDestino) {
        BigDecimal frete = new BigDecimal("25.00")
                .add(valorProdutos.multiply(new BigDecimal("0.05")));
        if (!mesmaUfDaOrigem(ufDestino)) {
            frete = frete.add(new BigDecimal("15.00"));
        }
        return frete.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public int prazoEmDias(String ufDestino) {
        return mesmaUfDaOrigem(ufDestino) ? 2 : 4;
    }
}

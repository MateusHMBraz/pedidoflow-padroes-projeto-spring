package com.pedidoflow.strategy;

import com.pedidoflow.model.TipoFrete;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** PAC: mais barato e mais lento. R$ 15 + 2% do valor (+ R$ 8 se for de outro estado). */
@Component
public class FretePacStrategy implements FreteStrategy {

    @Override
    public TipoFrete tipo() {
        return TipoFrete.PAC;
    }

    @Override
    public BigDecimal calcular(BigDecimal valorProdutos, String ufDestino) {
        BigDecimal frete = new BigDecimal("15.00")
                .add(valorProdutos.multiply(new BigDecimal("0.02")));
        if (!mesmaUfDaOrigem(ufDestino)) {
            frete = frete.add(new BigDecimal("8.00"));
        }
        return frete.setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public int prazoEmDias(String ufDestino) {
        return mesmaUfDaOrigem(ufDestino) ? 7 : 12;
    }
}

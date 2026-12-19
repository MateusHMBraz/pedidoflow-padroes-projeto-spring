package com.pedidoflow.strategy;

import com.pedidoflow.model.TipoFrete;

import java.math.BigDecimal;

/**
 * Padrao STRATEGY: cada forma de calcular frete e uma implementacao desta interface.
 * Quem usa (PedidoFacade) so conhece o contrato, nunca o "if/else" de cada tipo.
 */
public interface FreteStrategy {

    /** UF de onde a loja envia os pedidos. */
    String UF_ORIGEM = "MG";

    TipoFrete tipo();

    BigDecimal calcular(BigDecimal valorProdutos, String ufDestino);

    int prazoEmDias(String ufDestino);

    default boolean mesmaUfDaOrigem(String ufDestino) {
        return UF_ORIGEM.equalsIgnoreCase(ufDestino);
    }
}

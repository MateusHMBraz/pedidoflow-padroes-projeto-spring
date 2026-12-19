package com.pedidoflow.dto;

import com.pedidoflow.model.Pedido;
import com.pedidoflow.model.StatusPedido;
import com.pedidoflow.model.TipoFrete;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PedidoResponse(
        Long id,
        Long clienteId,
        String cliente,
        String descricao,
        BigDecimal valorProdutos,
        TipoFrete tipoFrete,
        BigDecimal valorFrete,
        BigDecimal total,
        StatusPedido status,
        LocalDateTime criadoEm
) {
    public static PedidoResponse de(Pedido p) {
        return new PedidoResponse(p.getId(), p.getCliente().getId(), p.getCliente().getNome(),
                p.getDescricao(), p.getValorProdutos(), p.getTipoFrete(), p.getValorFrete(),
                p.getTotal(), p.getStatus(), p.getCriadoEm());
    }
}

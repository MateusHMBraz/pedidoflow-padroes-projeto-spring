package com.pedidoflow.event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/** Segundo observer do mesmo evento: simula a reserva de estoque. */
@Component
public class EstoqueListener {

    private static final Logger log = LoggerFactory.getLogger(EstoqueListener.class);

    @EventListener
    public void aoCriarPedido(PedidoCriadoEvent evento) {
        log.info("[ESTOQUE] Reservando itens do pedido #{}: {}",
                evento.pedido().getId(), evento.pedido().getDescricao());
    }
}

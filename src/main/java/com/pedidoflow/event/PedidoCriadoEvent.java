package com.pedidoflow.event;

import com.pedidoflow.model.Pedido;

/** Evento publicado sempre que um pedido novo e salvo. */
public record PedidoCriadoEvent(Pedido pedido) {
}

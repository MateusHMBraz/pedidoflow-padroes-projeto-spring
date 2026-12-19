package com.pedidoflow.event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Padrao OBSERVER: este listener "observa" o PedidoCriadoEvent.
 * O PedidoFacade nao sabe que ele existe; para adicionar mais reacoes
 * (ex.: enviar SMS) basta criar outro listener.
 */
@Component
public class NotificacaoPedidoListener {

    private static final Logger log = LoggerFactory.getLogger(NotificacaoPedidoListener.class);

    @EventListener
    public void aoCriarPedido(PedidoCriadoEvent evento) {
        var pedido = evento.pedido();
        log.info("[E-MAIL] Enviando confirmacao do pedido #{} para {} (total R$ {})",
                pedido.getId(), pedido.getCliente().getEmail(), pedido.getTotal());
    }
}

package com.pedidoflow.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PedidoBuilderTest {

    private final Cliente cliente = new Cliente("Ana", "ana@email.com", new Endereco());

    @Test
    void calculaTotalEIniciaComoCriado() {
        Pedido pedido = Pedido.builder()
                .cliente(cliente)
                .descricao("Teclado")
                .valorProdutos(new BigDecimal("100.00"))
                .tipoFrete(TipoFrete.PAC)
                .valorFrete(new BigDecimal("17.00"))
                .build();

        assertEquals(new BigDecimal("117.00"), pedido.getTotal());
        assertEquals(StatusPedido.CRIADO, pedido.getStatus());
    }

    @Test
    void naoPermiteCriarPedidoSemCliente() {
        Pedido.Builder builder = Pedido.builder()
                .valorProdutos(BigDecimal.TEN)
                .tipoFrete(TipoFrete.PAC)
                .valorFrete(BigDecimal.ONE);

        assertThrows(NullPointerException.class, builder::build);
    }
}

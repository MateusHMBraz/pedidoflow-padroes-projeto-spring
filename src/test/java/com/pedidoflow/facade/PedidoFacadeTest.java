package com.pedidoflow.facade;

import com.pedidoflow.dto.PedidoRequest;
import com.pedidoflow.event.PedidoCriadoEvent;
import com.pedidoflow.model.Cliente;
import com.pedidoflow.model.Endereco;
import com.pedidoflow.model.Pedido;
import com.pedidoflow.model.TipoFrete;
import com.pedidoflow.repository.PedidoRepository;
import com.pedidoflow.service.ClienteService;
import com.pedidoflow.strategy.FretePacStrategy;
import com.pedidoflow.strategy.FreteRetiradaStrategy;
import com.pedidoflow.strategy.FreteSedexStrategy;
import com.pedidoflow.strategy.FreteStrategyFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.context.ApplicationEventPublisher;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PedidoFacadeTest {

    private ClienteService clienteService;
    private PedidoRepository pedidoRepository;
    private ApplicationEventPublisher publisher;
    private PedidoFacade facade;

    @BeforeEach
    void setUp() {
        clienteService = mock(ClienteService.class);
        pedidoRepository = mock(PedidoRepository.class);
        publisher = mock(ApplicationEventPublisher.class);

        when(pedidoRepository.save(any(Pedido.class))).thenAnswer(inv -> inv.getArgument(0));

        FreteStrategyFactory factory = new FreteStrategyFactory(List.of(
                new FretePacStrategy(), new FreteSedexStrategy(), new FreteRetiradaStrategy()));
        facade = new PedidoFacade(clienteService, factory, pedidoRepository, publisher);
    }

    @Test
    void criaPedidoComFreteDaStrategyEscolhidaEPublicaEvento() {
        Endereco endereco = new Endereco();
        endereco.setUf("SP");
        Cliente cliente = new Cliente("Ana", "ana@email.com", endereco);
        when(clienteService.buscarPorId(1L)).thenReturn(cliente);

        Pedido pedido = facade.criarPedido(new PedidoRequest(
                1L, "Teclado", new BigDecimal("100.00"), TipoFrete.SEDEX));

        // SEDEX para SP com R$ 100: 25 + 5 + 15 = 45
        assertEquals(new BigDecimal("45.00"), pedido.getValorFrete());
        assertEquals(new BigDecimal("145.00"), pedido.getTotal());

        ArgumentCaptor<PedidoCriadoEvent> captor = ArgumentCaptor.forClass(PedidoCriadoEvent.class);
        verify(publisher).publishEvent(captor.capture());
        assertEquals(pedido, captor.getValue().pedido());
    }
}

package com.pedidoflow.facade;

import com.pedidoflow.dto.PedidoRequest;
import com.pedidoflow.event.PedidoCriadoEvent;
import com.pedidoflow.exception.RecursoNaoEncontradoException;
import com.pedidoflow.model.Cliente;
import com.pedidoflow.model.Pedido;
import com.pedidoflow.repository.PedidoRepository;
import com.pedidoflow.service.ClienteService;
import com.pedidoflow.strategy.FreteStrategy;
import com.pedidoflow.strategy.FreteStrategyFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Padrao FACADE: uma unica porta de entrada simples (criarPedido) que esconde
 * a coordenacao de varias partes: buscar cliente, escolher a strategy de frete (Factory),
 * montar o pedido (Builder), salvar e avisar os observers (Observer).
 * O controller so chama um metodo e nao conhece nada disso.
 */
@Service
public class PedidoFacade {

    private final ClienteService clienteService;
    private final FreteStrategyFactory freteFactory;
    private final PedidoRepository pedidoRepository;
    private final ApplicationEventPublisher eventPublisher;

    public PedidoFacade(ClienteService clienteService,
                        FreteStrategyFactory freteFactory,
                        PedidoRepository pedidoRepository,
                        ApplicationEventPublisher eventPublisher) {
        this.clienteService = clienteService;
        this.freteFactory = freteFactory;
        this.pedidoRepository = pedidoRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public Pedido criarPedido(PedidoRequest request) {
        Cliente cliente = clienteService.buscarPorId(request.clienteId());

        FreteStrategy strategy = freteFactory.obter(request.tipoFrete());
        BigDecimal valorFrete = strategy.calcular(request.valorProdutos(), cliente.getEndereco().getUf());

        Pedido pedido = Pedido.builder()
                .cliente(cliente)
                .descricao(request.descricao())
                .valorProdutos(request.valorProdutos())
                .tipoFrete(request.tipoFrete())
                .valorFrete(valorFrete)
                .build();

        Pedido salvo = pedidoRepository.save(pedido);
        eventPublisher.publishEvent(new PedidoCriadoEvent(salvo));
        return salvo;
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido " + id + " nao encontrado"));
    }

    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }
}

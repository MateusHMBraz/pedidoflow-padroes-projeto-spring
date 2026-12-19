package com.pedidoflow.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Cliente cliente;

    private String descricao;
    private BigDecimal valorProdutos;

    @Enumerated(EnumType.STRING)
    private TipoFrete tipoFrete;

    private BigDecimal valorFrete;
    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    private StatusPedido status;

    private LocalDateTime criadoEm;

    protected Pedido() {
        // exigido pelo JPA
    }

    // Construtor privado: o unico jeito de criar um Pedido e pelo Builder.
    private Pedido(Builder b) {
        this.cliente = b.cliente;
        this.descricao = b.descricao;
        this.valorProdutos = b.valorProdutos;
        this.tipoFrete = b.tipoFrete;
        this.valorFrete = b.valorFrete;
        this.total = b.valorProdutos.add(b.valorFrete);
        this.status = StatusPedido.CRIADO;
        this.criadoEm = LocalDateTime.now();
    }

    public static Builder builder() {
        return new Builder();
    }

    public Long getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public String getDescricao() { return descricao; }
    public BigDecimal getValorProdutos() { return valorProdutos; }
    public TipoFrete getTipoFrete() { return tipoFrete; }
    public BigDecimal getValorFrete() { return valorFrete; }
    public BigDecimal getTotal() { return total; }
    public StatusPedido getStatus() { return status; }
    public LocalDateTime getCriadoEm() { return criadoEm; }

    /**
     * Padrao BUILDER: monta o objeto passo a passo e valida tudo no build(),
     * evitando construtores gigantes e pedidos "pela metade".
     */
    public static class Builder {
        private Cliente cliente;
        private String descricao;
        private BigDecimal valorProdutos;
        private TipoFrete tipoFrete;
        private BigDecimal valorFrete;

        public Builder cliente(Cliente cliente) { this.cliente = cliente; return this; }
        public Builder descricao(String descricao) { this.descricao = descricao; return this; }
        public Builder valorProdutos(BigDecimal valorProdutos) { this.valorProdutos = valorProdutos; return this; }
        public Builder tipoFrete(TipoFrete tipoFrete) { this.tipoFrete = tipoFrete; return this; }
        public Builder valorFrete(BigDecimal valorFrete) { this.valorFrete = valorFrete; return this; }

        public Pedido build() {
            Objects.requireNonNull(cliente, "cliente e obrigatorio");
            Objects.requireNonNull(valorProdutos, "valorProdutos e obrigatorio");
            Objects.requireNonNull(tipoFrete, "tipoFrete e obrigatorio");
            Objects.requireNonNull(valorFrete, "valorFrete e obrigatorio");
            return new Pedido(this);
        }
    }
}

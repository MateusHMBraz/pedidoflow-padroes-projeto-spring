package com.pedidoflow.dto;

import com.pedidoflow.model.TipoFrete;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record PedidoRequest(
        @NotNull(message = "clienteId e obrigatorio") Long clienteId,
        @NotBlank(message = "descricao e obrigatoria") String descricao,
        @NotNull(message = "valorProdutos e obrigatorio")
        @DecimalMin(value = "0.01", message = "valorProdutos deve ser maior que zero") BigDecimal valorProdutos,
        @NotNull(message = "tipoFrete e obrigatorio (PAC, SEDEX ou RETIRADA)") TipoFrete tipoFrete
) {
}

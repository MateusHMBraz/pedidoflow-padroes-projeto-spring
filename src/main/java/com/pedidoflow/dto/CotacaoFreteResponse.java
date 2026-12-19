package com.pedidoflow.dto;

import com.pedidoflow.model.TipoFrete;

import java.math.BigDecimal;

public record CotacaoFreteResponse(TipoFrete tipo, BigDecimal valor, int prazoEmDias) {
}

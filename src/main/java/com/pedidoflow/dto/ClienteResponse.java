package com.pedidoflow.dto;

import com.pedidoflow.model.Cliente;
import com.pedidoflow.model.Endereco;

public record ClienteResponse(Long id, String nome, String email, Endereco endereco) {

    public static ClienteResponse de(Cliente cliente) {
        return new ClienteResponse(cliente.getId(), cliente.getNome(),
                cliente.getEmail(), cliente.getEndereco());
    }
}

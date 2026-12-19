package com.pedidoflow.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ClienteRequest(
        @NotBlank(message = "nome e obrigatorio") String nome,
        @NotBlank(message = "email e obrigatorio") @Email(message = "email invalido") String email,
        @NotBlank(message = "cep e obrigatorio")
        @Pattern(regexp = "\\d{5}-?\\d{3}", message = "cep deve ter 8 digitos (ex.: 36570-000)") String cep
) {
}

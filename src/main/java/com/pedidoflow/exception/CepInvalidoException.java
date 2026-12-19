package com.pedidoflow.exception;

public class CepInvalidoException extends RuntimeException {

    public CepInvalidoException(String cep) {
        super("CEP nao encontrado: " + cep);
    }
}

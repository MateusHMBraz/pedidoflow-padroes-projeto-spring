package com.pedidoflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Padrao SINGLETON (via Spring): todo bean anotado com @Component/@Service/@Repository
 * e criado uma unica vez pelo container de IoC e compartilhado na aplicacao.
 */
@SpringBootApplication
@EnableFeignClients
public class PedidoFlowApplication {

    public static void main(String[] args) {
        SpringApplication.run(PedidoFlowApplication.class, args);
    }
}

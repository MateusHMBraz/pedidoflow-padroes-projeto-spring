# PedidoFlow — Padrões de Projeto com Spring Boot

API REST de pedidos criada como desafio do bootcamp de Java (Itaú / DIO) sobre **Padrões de Projeto (GoF) e Spring Framework**.
A ideia: um cliente faz um pedido, escolhe o tipo de frete e a aplicação calcula o total, salva e dispara notificações.

## Padrões utilizados

| Padrão | Onde está | Para que serve aqui |
|---|---|---|
| **Singleton** | Todos os beans do Spring (`@Service`, `@Component`, `@Repository`) | O container de IoC cria **uma única instância** de cada bean e a injeta onde precisar (`PedidoFlowApplication`). |
| **Strategy** | `strategy/FreteStrategy` + `FretePac`, `FreteSedex`, `FreteRetirada` | Cada tipo de frete tem seu cálculo isolado, sem `if/else` gigante. |
| **Factory** | `strategy/FreteStrategyFactory` | Recebe um `TipoFrete` e devolve a Strategy certa. O Spring injeta todas as Strategies na lista, então para criar um novo frete basta criar uma nova classe `@Component`. |
| **Facade** | `facade/PedidoFacade` | Uma única porta de entrada (`criarPedido`) que esconde a coordenação de cliente, frete, persistência e eventos. O controller só chama um método. |
| **Builder** | `model/Pedido.Builder` | Monta o pedido passo a passo, valida os campos obrigatórios e calcula o total no `build()`. |
| **Observer** | `event/PedidoCriadoEvent` + `NotificacaoPedidoListener` + `EstoqueListener` | Ao criar um pedido, o evento é publicado e os listeners reagem (e-mail e estoque simulados no log) sem a Facade conhecer nenhum deles. |

Também usa **OpenFeign** (`client/ViaCepClient`) para consultar a API pública [ViaCEP](https://viacep.com.br) e **Spring Data JPA** com banco **H2** em memória, como nos labs das aulas.

## Estrutura

```
src/main/java/com/pedidoflow
├── client/       ViaCepClient (Feign)
├── controller/   Cliente, Pedido e Frete (REST)
├── dto/          records de request/response + validações
├── event/        PedidoCriadoEvent e listeners (Observer)
├── exception/    exceções e @RestControllerAdvice
├── facade/       PedidoFacade (Facade)
├── model/        Cliente, Endereco, Pedido (+Builder), enums
├── repository/   Spring Data JPA
├── service/      ClienteService (busca CEP no banco; se não achar, chama a ViaCEP)
└── strategy/     FreteStrategy + implementações + Factory
```

## Como rodar

Requisitos: **Java 17+** e **Maven 3.9+** (ou abra no IntelliJ/VS Code e rode `PedidoFlowApplication`).

```bash
mvn test            # roda os testes unitários
mvn spring-boot:run # sobe a API em http://localhost:8080
```

- Swagger UI: http://localhost:8080/swagger-ui.html
- Console do H2: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:pedidoflow`, usuário `sa`, senha vazia)
- O arquivo `requests.http` tem exemplos prontos (IntelliJ ou extensão REST Client do VS Code).

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| POST | `/clientes` | Cadastra cliente; o endereço vem da ViaCEP a partir do CEP |
| GET | `/clientes` · `/clientes/{id}` | Lista / busca clientes |
| GET | `/frete/cotacoes?valor=150&uf=SP` | Compara PAC, SEDEX e RETIRADA |
| POST | `/pedidos` | Cria pedido (Facade → Factory → Strategy → Builder → Observer) |
| GET | `/pedidos` · `/pedidos/{id}` | Lista / busca pedidos |

Exemplo:

```bash
curl -X POST localhost:8080/clientes -H "Content-Type: application/json" \
  -d '{"nome":"Ana Souza","email":"ana@email.com","cep":"36570-000"}'

curl -X POST localhost:8080/pedidos -H "Content-Type: application/json" \
  -d '{"clienteId":1,"descricao":"Teclado mecanico","valorProdutos":150.00,"tipoFrete":"SEDEX"}'
```

No console da aplicação aparecem os logs dos observers:

```
[E-MAIL] Enviando confirmacao do pedido #1 para ana@email.com (total R$ ...)
[ESTOQUE] Reservando itens do pedido #1: Teclado mecanico
```

## Regras de frete (origem: MG)

| Tipo | Cálculo | Prazo (mesma UF / outra UF) |
|---|---|---|
| PAC | R$ 15 + 2% do valor (+ R$ 8 fora de MG) | 7 / 12 dias |
| SEDEX | R$ 25 + 5% do valor (+ R$ 15 fora de MG) | 2 / 4 dias |
| RETIRADA | R$ 0 | 0 |

## Ideias para evoluir

- Padrão **State** para o `StatusPedido` (CRIADO → PAGO → ENVIADO → ENTREGUE) com transições válidas.
- Padrão **Decorator** ou novas Strategies para cupons de desconto.
- Trocar o H2 por PostgreSQL e adicionar testes de integração com `@SpringBootTest`.
- Testar o `ClienteService` mockando o `ViaCepClient`.

# Baozi Store — API REST

Projeto acadêmico de Desenvolvimento Web Back-End. API REST para cadastro de clientes, produtos e pedidos.

## Tecnologias
- Java 17
- Spring Boot 3.3.5
- Spring Web
- Spring Data JPA
- H2 (banco relacional em arquivo)
- Maven

## Como executar
1. Instale o JDK 17 ou superior e Maven.
2. Abra um terminal na pasta do projeto.
3. Execute `mvn spring-boot:run`.
4. A API ficará disponível em `http://localhost:8080`.
5. Console H2: `http://localhost:8080/h2-console`
   - JDBC URL: `jdbc:h2:file:./data/baozidb`
   - User: `sa`
   - Password: deixe vazio.

## Endpoints
Todos os recursos aceitam e retornam JSON.

| Método | Endpoint | Ação |
|---|---|---|
| POST | `/api/clientes` | Criar cliente |
| GET | `/api/clientes` | Listar clientes |
| GET | `/api/clientes/{id}` | Consultar cliente |
| PUT | `/api/clientes/{id}` | Atualizar cliente |
| DELETE | `/api/clientes/{id}` | Excluir cliente |
| POST | `/api/produtos` | Criar produto |
| GET | `/api/produtos` | Listar produtos |
| GET | `/api/produtos/{id}` | Consultar produto |
| PUT | `/api/produtos/{id}` | Atualizar produto |
| DELETE | `/api/produtos/{id}` | Excluir produto |
| POST | `/api/pedidos` | Criar pedido |
| GET | `/api/pedidos` | Listar pedidos |
| GET | `/api/pedidos/{id}` | Consultar pedido |
| PUT | `/api/pedidos/{id}` | Atualizar pedido |
| DELETE | `/api/pedidos/{id}` | Excluir pedido |

## Testes no Postman

Configure `Content-Type: application/json` nas requisições POST e PUT.

### 1. Criar cliente
POST `http://localhost:8080/api/clientes`
```json
{
  "nome": "SEU NOME + SEU RU",
  "clienteDesde": "2026-11-30"
}
```
Guarde o `id` retornado para usar nos pedidos.

### 2. Criar produto
POST `http://localhost:8080/api/produtos`
```json
{
  "nome": "Baozi tradicional",
  "preco": 8.50,
  "estoque": true
}
```
Guarde o `id` retornado.

### 3. Criar pedido
POST `http://localhost:8080/api/pedidos`
```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 3
}
```
Substitua os IDs pelos valores retornados nos cadastros.

### 4. Consultas e exclusão
- GET `http://localhost:8080/api/clientes`
- GET `http://localhost:8080/api/clientes/1`
- GET `http://localhost:8080/api/produtos`
- GET `http://localhost:8080/api/produtos/1`
- GET `http://localhost:8080/api/pedidos`
- GET `http://localhost:8080/api/pedidos/1`
- DELETE `http://localhost:8080/api/pedidos/1` (repita para cliente/produto, se necessário)

**Atenção:** os prints do Postman devem ser feitos após executar essas requisições no seu computador. Não são incluídos prints fictícios neste projeto.

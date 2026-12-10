# API Biblioteca

API REST pra cadastrar livros e controlar o que eu já li. Fiz esse projeto sozinho, do zero, pra aprender Spring Boot.

## Tecnologias

- Java 21
- Spring Boot (Web e Data JPA)
- PostgreSQL
- Maven

## Endpoints

| Método | Rota | O que faz | Status |
| --- | --- | --- | --- |
| POST | `/api/livros` | Cadastra um livro | 201 |
| GET | `/api/livros` | Lista todos os livros | 200 |
| GET | `/api/livros/{id}` | Busca um livro pelo id | 200 ou 404 |
| PUT | `/api/livros/{id}` | Atualiza um livro | 200 ou 404 |
| DELETE | `/api/livros/{id}` | Apaga um livro | 204 ou 404 |
| GET | `/api/livros/buscar?autor=...` | Busca os livros de um autor | 200 |

Exemplo de livro:

```json
{
  "titulo": "Dom Casmurro",
  "autor": "Machado de Assis",
  "paginas": 256,
  "lido": false
}
```

## Regras

- O livro precisa ter pelo menos 1 página. Se não tiver, a API devolve **400**.
- Buscar, atualizar ou apagar um id que não existe devolve **404**.
- A busca por autor não diferencia maiúscula de minúscula.

## Como rodar

1. Crie um banco no PostgreSQL chamado `biblioteca`.
2. Crie o arquivo `src/main/resources/secrets.properties` com a linha `DB_PASSWORD=sua_senha`.
3. Rode a classe `BibliotecaApplication` ou use `./mvnw spring-boot:run`.

A API sobe em `http://localhost:8080`. A tabela `livros` é criada sozinha na primeira vez.

## Estrutura

```
controller  -> recebe as requisições
service     -> regras de negócio
repository  -> acesso ao banco
model       -> entidade Livro
exceptions  -> erros e tratamento (404 e 400)
```

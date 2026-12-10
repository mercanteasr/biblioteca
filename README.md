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

## Demonstração

Testes feitos no Postman com a API rodando.

**Cadastrar um livro** (201 Created)

![Cadastrar livro](docs/01-criar-livro.png)

**Listar todos os livros** (200 OK)

![Listar livros](docs/03-listar-livros.png)

**Buscar um livro pelo id** (200 OK)

![Buscar por id](docs/04-buscar-por-id.png)

**Buscar por autor, sem diferenciar maiúscula de minúscula** (200 OK)

![Buscar por autor](docs/05-buscar-por-autor.png)

**Atualizar um livro** (200 OK)

![Atualizar livro](docs/07-atualizar-livro.png)

**Apagar um livro** (204 No Content)

![Apagar livro](docs/08-deletar-livro.png)

**Livro com 0 páginas** (400 Bad Request)

![Erro 400](docs/02-erro-400.png)

**Id que não existe** (404 Not Found)

![Erro 404](docs/06-erro-404.png)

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

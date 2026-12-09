# Chamados - API de manutenção

API REST (Spring Boot, Java 17, PostgreSQL, Flyway) para cadastrar categorias e gerenciar chamados de manutenção. Não tem login: todas as rotas são abertas.

## CRIAR BANCO

Cria o banco vazio onde a aplicação vai guardar os dados. No pgAdmin, clique com o botão direito em **Databases > Create > Database...** e crie o banco `chamados`. Ou rode no Query Tool:

```sql
CREATE DATABASE chamados;
```

A aplicação usa `localhost:5432`, usuário `postgres` e senha `postgres`. Se a senha do seu PostgreSQL for outra, é só trocar `spring.datasource.password` no `application.properties`.

## RODAR APLICAÇÃO

Sobe a API em `http://localhost:8080`.

Windows:

```sh
.\mvnw.cmd spring-boot:run
```

Mac (se der permissão negada, rode `chmod +x mvnw` antes):

```sh
./mvnw spring-boot:run
```

## VER AS TABELAS

As migrations do Flyway criam as tabelas quando a aplicação sobe. No pgAdmin: **chamados > Schemas > public > Tables** (se não aparecerem, botão direito > **Refresh**). Para ver os dados, botão direito na tabela > **View/Edit Data > All Rows**.

## Login

Não há autenticação nem autorização: não precisa de usuário e senha.

## Endpoints

| Método | Rota | Sucesso |
|---|---|---|
| POST | `/categorias` | 201 |
| GET | `/categorias` | 200 |
| POST | `/chamados` | 201 |
| GET | `/chamados` | 200 |
| GET | `/chamados/{id}` | 200 |
| PUT | `/chamados/{id}` | 200 |
| DELETE | `/chamados/{id}` | 204 (sem corpo) |

Regras: o chamado nasce com status `ABERTO` e data de abertura preenchida pela aplicação; prioridade aceita `BAIXA`, `MEDIA`, `ALTA`; status aceita `ABERTO`, `EM_ATENDIMENTO`, `CONCLUIDO`. O `PUT` preserva o id e a data de abertura.

Erros (corpo `{ "erro": "mensagem" }`, ou `{ "campo": "mensagem" }` na validação):
400 campo obrigatório ausente, JSON ou valor de enum inválido, id não numérico,
404 chamado ou categoria não encontrado.

Exemplos:

```sh
curl -H "Content-Type: application/json" -X POST localhost:8080/categorias \
  -d '{"nome":"Equipamentos","descricao":"Problemas relacionados a computadores e periféricos"}'

curl -H "Content-Type: application/json" -X POST localhost:8080/chamados \
  -d '{"titulo":"Computador não liga","descricao":"Sem sinal de energia","local":"Laboratório 3","prioridade":"ALTA","categoriaId":1}'

curl -H "Content-Type: application/json" -X PUT localhost:8080/chamados/1 \
  -d '{"titulo":"Computador não liga","descricao":"Problema na fonte","local":"Laboratório 3","prioridade":"ALTA","status":"EM_ATENDIMENTO","categoriaId":1}'

curl -X DELETE localhost:8080/chamados/1
```

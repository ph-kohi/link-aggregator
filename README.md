# Link Aggregator

API REST para cadastrar e gerenciar links (URL, título e descrição), construída com **Java 21** e **Spring Boot**. O projeto segue uma arquitetura em camadas, usa **PostgreSQL** com **migrations versionadas (Flyway)** e roda o banco em **Docker**.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.1-6DB33F)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-336791)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED)

## Funcionalidades

- CRUD completo de links
- Validação dos dados de entrada (URL válida, tamanhos máximos)
- Tratamento global de erros com respostas JSON padronizadas
- Banco de dados versionado com Flyway (`V1__create_links.sql`)
- PostgreSQL em container, com um único comando para subir

## Tecnologias

| Camada | Tecnologia |
|---|---|
| Linguagem | Java 21 |
| Framework | Spring Boot 4.2.1 (Web, Data JPA, Validation) |
| Banco de dados | PostgreSQL 16 |
| Migrations | Flyway |
| ORM | Hibernate |
| Build | Maven (Maven Wrapper incluído) |
| Infraestrutura | Docker e Docker Compose |
| Outros | Lombok, Spring Boot DevTools |

## Como executar

### Pré-requisitos

- JDK 21
- Docker e Docker Compose
- Git

### Passo a passo

```bash
# 1. Clonar o repositório
git clone https://github.com/ph-kohi/link-aggregator.git
cd link-aggregator

# 2. Subir o PostgreSQL
docker compose up -d

# 3. Rodar a aplicação (no Windows: .\mvnw spring-boot:run)
./mvnw spring-boot:run
```

A API fica disponível em `http://localhost:8081`. As tabelas são criadas automaticamente pelo Flyway na primeira execução.

> As credenciais do banco (`postgres`/`postgres`) são apenas para desenvolvimento local.

## Endpoints

| Método | Rota | Descrição | Resposta |
|---|---|---|---|
| `POST` | `/api/links` | Cadastra um link | `201 Created` |
| `GET` | `/api/links` | Lista todos os links | `200 OK` |
| `GET` | `/api/links/{id}` | Busca um link por id | `200 OK` / `404` |
| `PUT` | `/api/links/{id}` | Atualiza um link | `200 OK` / `404` |
| `DELETE` | `/api/links/{id}` | Remove um link | `204 No Content` / `404` |

### Exemplo

**Requisição**

```http
POST /api/links
Content-Type: application/json

{
  "url": "https://spring.io",
  "title": "Spring",
  "description": "Site oficial do Spring"
}
```

**Resposta (`201 Created`)**

```json
{
  "id": 1,
  "url": "https://spring.io",
  "title": "Spring",
  "description": "Site oficial do Spring",
  "createdAt": "2026-12-20T18:10:00.123456"
}
```

**Erro de validação (`400 Bad Request`)**

```json
{
  "timestamp": "2026-12-20T18:10:00.123456",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "details": ["url: must be a valid URL"]
}
```

Há requisições prontas para testar a API em [`docs/requests/links.http`](docs/requests/links.http), usando a extensão **REST Client** do VS Code.

## Arquitetura

```
Controller  →  Service  →  Repository  →  PostgreSQL
(REST/JSON)    (regras)    (Spring Data JPA)
```

```
src/main/java/com/phelipe/link_aggregator/
├── controller/   # endpoints REST
├── service/      # regras de negócio e transações
├── repository/   # acesso ao banco
├── model/        # entidade Link
├── dto/          # LinkRequest e LinkResponse
└── exception/    # handler global e exceções
src/main/resources/
├── application.yml
└── db/migration/ # scripts do Flyway
```

Decisões de projeto:

- **DTOs** isolam o contrato da API da entidade do banco.
- **Flyway** cria e altera a estrutura do banco; o Hibernate apenas valida (`ddl-auto: validate`).
- **Handler global** (`@RestControllerAdvice`) mantém um formato único para todos os erros.

## Roadmap

- [x] CRUD de links com validação
- [x] Tratamento global de erros
- [x] Migrations versionadas com Flyway
- [ ] Documentação com Swagger/OpenAPI
- [ ] Testes automatizados (JUnit 5 e Mockito)
- [ ] CI com GitHub Actions
- [ ] Credenciais por variáveis de ambiente
- [ ] Tags, busca e paginação
- [ ] Autenticação com JWT

## Autor

Desenvolvido por **Phelipe Oliveira** como projeto de estudo e portfólio.
[GitHub](https://github.com/ph-kohi) · [LinkedIn](https://www.linkedin.com/in/phelipeob)

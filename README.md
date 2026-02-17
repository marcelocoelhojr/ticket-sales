# Ticket Sales - Microsserviço de Vendas de Ingressos

Microsserviço responsável por registrar eventos e realizar a venda de ingressos para usuários.

## Tecnologias

- Java 21
- Spring Boot 3.5
- PostgreSQL 16
- Docker / Docker Compose
- Maven

## Como executar

```bash
docker-compose up
```

A aplicação estará disponível em `http://localhost:4000`.

## Endpoints

### Events

| Método | Rota              | Descrição           |
|--------|-------------------|---------------------|
| POST   | `/events`         | Criar evento        |
| GET    | `/events`         | Listar eventos      |
| GET    | `/events/{id}`    | Buscar por ID       |
| PUT    | `/events/{id}`    | Atualizar evento    |
| DELETE | `/events/{id}`    | Deletar evento      |

#### Exemplo - Criar evento

```json
POST /events

{
  "description": "Show do Metallica",
  "type": "SHOW",
  "date": "2026-06-15T20:00:00",
  "startSales": "2026-03-01T00:00:00",
  "endSales": "2026-06-14T23:59:59",
  "price": 250.00
}
```

Tipos disponíveis: `PALESTRA`, `SHOW`, `TEATRO`, `CURSO`, `WORKSHOP`, `FESTIVAL`

### Sales

| Método | Rota                    | Descrição              |
|--------|-------------------------|------------------------|
| POST   | `/sales`                | Criar venda            |
| GET    | `/sales`                | Listar vendas          |
| GET    | `/sales/{id}`           | Buscar por ID          |
| GET    | `/sales/user/{userId}`  | Vendas por usuário     |
| PUT    | `/sales/{id}`           | Atualizar venda        |
| DELETE | `/sales/{id}`           | Deletar venda          |

#### Exemplo - Criar venda

```json
POST /sales

{
  "userId": "550e8400-e29b-41d4-a716-446655440000",
  "eventId": "id-do-evento"
}
```

#### Exemplo - Atualizar status

```json
PUT /sales/{id}

{
  "userId": "550e8400-e29b-41d4-a716-446655440000",
  "eventId": "id-do-evento",
  "saleStatus": "PAGO"
}
```

Status disponíveis: `EM_ABERTO`, `PAGO`, `CANCELADO`, `ESTORNADO`

## Modelo de dados

### Events

| Campo       | Tipo         |
|-------------|--------------|
| id          | UUID (PK)    |
| description | VARCHAR      |
| type        | INTEGER      |
| date        | DATETIME     |
| startSales  | DATETIME     |
| endSales    | DATETIME     |
| price       | FLOAT        |
| createdAt   | TIMESTAMP    |
| updatedAt   | TIMESTAMP    |

### Sales

| Campo      | Tipo         |
|------------|--------------|
| id         | UUID (PK)    |
| user_id    | UUID         |
| event_id   | UUID (FK)    |
| saleDate   | DATETIME     |
| saleStatus | INTEGER      |
| createdAt  | TIMESTAMP    |
| updatedAt  | TIMESTAMP    |
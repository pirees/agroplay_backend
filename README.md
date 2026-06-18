# Agroplay — API REST

API REST para gerenciamento de cadastros agrícolas desenvolvida como parte do teste técnico da **Agrotis Agroinformática S/A**.

## Tecnologias

- Java 21
- Spring Boot 4.1.0
- Spring Data JPA
- Spring Validation
- SQL Server 2022
- Lombok
- Springdoc OpenAPI (Swagger UI)
- JUnit 5 + Mockito

## Pré-requisitos

- Java 21+
- Maven 3.8+
- Docker (para o banco de dados)

## Como executar

### 1. Subir o banco de dados

```bash
docker-compose up -d
```

Isso sobe um SQL Server 2022 na porta `1433` com as credenciais configuradas no `application.yaml`.

### 2. Rodar a aplicação

```bash
./mvnw spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

## Documentação (Swagger)

Após subir a aplicação, acesse:

```
http://localhost:8080/swagger-ui/index.html
```

## Endpoints

### Produtor

| Método | URL | Descrição |
|--------|-----|-----------|
| `GET` | `/produtor` | Lista todos os produtores |
| `GET` | `/produtor/{id}` | Busca produtor por ID |
| `POST` | `/produtor` | Cria novo produtor |
| `PUT` | `/produtor/{id}` | Atualiza produtor existente |
| `DELETE` | `/produtor/{id}` | Remove produtor |

### Laboratório

| Método | URL | Descrição |
|--------|-----|-----------|
| `GET` | `/laboratorio` | Lista todos os laboratórios |

### Propriedade

| Método | URL | Descrição |
|--------|-----|-----------|
| `GET` | `/propriedade` | Lista todas as propriedades |

## Exemplo de payload (POST/PUT Produtor)

```json
{
  "nome": "Manoel da Silva Ribeiro",
  "inscricaoFiscal": "123.456.789-00",
  "endereco": "Rodovia BR 101, Km 45",
  "dataInicial": "2026-06-11T12:00:00Z",
  "dataFinal": "2026-06-15T18:00:00Z",
  "laboratorioId": 1,
  "propriedadeIds": [1, 2],
  "observacoes": "Iniciando testes de integração",
  "faturamentoProducao": 50000.00
}
```

## Tratamento de erros

Todos os erros retornam o seguinte formato:

```json
{
  "status": 404,
  "erro": "Não encontrado",
  "mensagem": "Produtor não encontrado com id: 99",
  "timestamp": "2026-06-17T22:00:00Z"
}
```

| Status | Situação |
|--------|----------|
| `400` | Dados inválidos (campos obrigatórios ausentes) |
| `404` | Recurso não encontrado |
| `500` | Erro interno do servidor |

## Testes unitários

```bash
./mvnw test
```

Cobertura das camadas de serviço:

| Classe | Testes |
|--------|--------|
| `ProdutorServiceTest` | 11 |
| `LaboratorioServiceTest` | 5 |
| `PropriedadeServiceTest` | 4 |

## Arquitetura

```
src/main/java/com/project/agroplay/
├── config/          # Configurações (Swagger, DatabaseSeeder)
├── controller/      # Controllers REST
├── entity/          # Entidades JPA (herança via @MappedSuperclass)
├── exception/       # Exceções customizadas e GlobalExceptionHandler
├── mapper/          # Conversão entidade → response record
├── payment/         # Interface CalculadoraPagamento (polimorfismo)
├── record/          # DTOs de request e response
├── repository/      # Repositórios Spring Data JPA
└── service/         # Regras de negócio
```

## Regras de negócio

- **Herança:** `Produtor`, `Propriedade` e `Laboratório` herdam de `Cadastro` (nome, inscrição fiscal, endereço).
- **Relacionamentos:** Um produtor pode ter N propriedades (ManyToMany) e deve ter 1 laboratório (ManyToOne).
- **Pagamento:** Cada entidade implementa `CalculadoraPagamento` com sua própria lógica:
  - `Produtor` → 8% do faturamento bruto (comissão)
  - `Propriedade` → R$ 12,50 por hectare (taxa territorial)
  - `Laboratório` → R$ 500,00 base + R$ 35,00 por produtor vinculado (taxa operacional)

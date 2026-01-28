# Tech Items API

API REST completa para gerenciamento de itens de tecnologia (notebooks, desktops, tablets, smartphones e acessórios) desenvolvida com Spring Boot.

## 📋 Índice

- [Funcionalidades](#funcionalidades)
- [Tecnologias](#tecnologias)
- [Pré-requisitos](#pré-requisitos)
- [Instalação e Execução](#instalação-e-execução)
- [Documentação da API](#documentação-da-api)
- [Endpoints](#endpoints)
- [Modelo de Dados](#modelo-de-dados)
- [Exemplos de Uso](#exemplos-de-uso)
- [Estrutura do Projeto](#estrutura-do-projeto)

## ✨ Funcionalidades

- ✅ CRUD completo de itens de tecnologia
- ✅ Validações robustas com Bean Validation
- ✅ Tratamento de exceções personalizado
- ✅ Documentação interativa com Swagger UI
- ✅ Persistência com PostgreSQL e JPA/Hibernate
- ✅ Busca por categoria e marca
- ✅ Timestamps automáticos (criação e atualização)
- ✅ CORS configurado
- ✅ Logs estruturados

## 🚀 Tecnologias

- **Java 17**
- **Spring Boot 3.2.1**
  - Spring Web
  - Spring Data JPA
  - Spring Validation
- **PostgreSQL 16**
- **Lombok**
- **SpringDoc OpenAPI 3** (Swagger)
- **Docker & Docker Compose**
- **Maven**

## 📦 Pré-requisitos

- Java 17 ou superior
- Maven 3.6 ou superior
- Docker e Docker Compose

## 🔧 Instalação e Execução

### 1. Clone o repositório
```bash
git clone <url-do-repositorio>
cd teste_api
```

### 2. Inicie o banco de dados PostgreSQL
```bash
docker-compose up -d
```

### 3. Execute a aplicação
```bash
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

### 4. Parar o ambiente
```bash
# Parar a aplicação: Ctrl+C

# Parar o banco de dados
docker-compose down
```

## 📚 Documentação da API

Após iniciar a aplicação, acesse a documentação interativa:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs

A interface Swagger permite:
- Visualizar todos os endpoints disponíveis
- Testar as requisições diretamente no navegador
- Ver os modelos de dados e validações
- Consultar códigos de resposta HTTP

## 🔌 Endpoints

### Tech Items

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `GET` | `/api/tech-items` | Lista todos os itens |
| `GET` | `/api/tech-items/{id}` | Busca item por ID |
| `GET` | `/api/tech-items/category/{category}` | Lista itens por categoria |
| `GET` | `/api/tech-items/brand/{brand}` | Lista itens por marca |
| `POST` | `/api/tech-items` | Cria novo item |
| `PUT` | `/api/tech-items/{id}` | Atualiza item existente |
| `DELETE` | `/api/tech-items/{id}` | Remove item |

## 📊 Modelo de Dados

### TechItem

```json
{
  "id": 1,
  "name": "MacBook Pro M3",
  "brand": "Apple",
  "model": "MacBook Pro 14\" 2024",
  "price": 15999.99,
  "description": "Notebook profissional com chip M3",
  "quantity": 10,
  "category": "NOTEBOOK",
  "createdAt": "2026-01-27T22:00:00",
  "updatedAt": "2026-01-27T22:00:00"
}
```

### Categorias Válidas
- `NOTEBOOK`
- `DESKTOP`
- `TABLET`
- `SMARTPHONE`
- `ACCESSORY`

### Validações

- **name**: obrigatório, 3-100 caracteres
- **brand**: obrigatório, 2-50 caracteres
- **model**: obrigatório, 2-100 caracteres
- **price**: obrigatório, maior que 0
- **description**: opcional, máximo 500 caracteres
- **quantity**: obrigatório, não pode ser negativo
- **category**: obrigatório, deve ser uma das categorias válidas

## 💡 Exemplos de Uso

### Criar um novo item

```bash
curl -X POST http://localhost:8080/api/tech-items \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Dell XPS 15",
    "brand": "Dell",
    "model": "XPS 15 9530",
    "price": 12999.90,
    "description": "Notebook de alta performance",
    "quantity": 5,
    "category": "NOTEBOOK"
  }'
```

### Listar todos os itens

```bash
curl http://localhost:8080/api/tech-items
```

### Buscar por categoria

```bash
curl http://localhost:8080/api/tech-items/category/NOTEBOOK
```

### Atualizar um item

```bash
curl -X PUT http://localhost:8080/api/tech-items/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Dell XPS 15 (Atualizado)",
    "brand": "Dell",
    "model": "XPS 15 9530",
    "price": 11999.90,
    "description": "Notebook de alta performance - Preço promocional",
    "quantity": 3,
    "category": "NOTEBOOK"
  }'
```

### Deletar um item

```bash
curl -X DELETE http://localhost:8080/api/tech-items/1
```

## 📁 Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/techitems/
│   │   ├── config/           # Configurações (OpenAPI, CORS, Web)
│   │   ├── controller/       # Controllers REST
│   │   ├── dto/              # Data Transfer Objects
│   │   ├── exception/        # Tratamento de exceções
│   │   ├── mapper/           # Mapeamento Entity <-> DTO
│   │   ├── model/            # Entidades JPA
│   │   ├── repository/       # Repositories Spring Data
│   │   ├── service/          # Lógica de negócio
│   │   └── TechItemsApplication.java
│   └── resources/
│       ├── application.yml          # Configuração principal
│       ├── application-dev.yml      # Perfil desenvolvimento
│       └── application-prod.yml     # Perfil produção
├── docker-compose.yml        # Configuração PostgreSQL
└── pom.xml                   # Dependências Maven
```

## 🔒 Tratamento de Erros

A API retorna respostas padronizadas para erros:

### Exemplo de erro de validação (400)
```json
{
  "timestamp": "2026-01-27T22:00:00",
  "status": 400,
  "error": "Validation Error",
  "message": "Erro de validação nos campos",
  "path": "/api/tech-items",
  "fieldErrors": [
    {
      "field": "name",
      "message": "Nome é obrigatório"
    }
  ]
}
```

### Exemplo de recurso não encontrado (404)
```json
{
  "timestamp": "2026-01-27T22:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Item não encontrado com ID: 1",
  "path": "/api/tech-items/1"
}
```

## 🗄️ Banco de Dados

O banco PostgreSQL é configurado automaticamente via Docker Compose:

- **Host**: localhost
- **Porta**: 5432
- **Database**: techitemsdb
- **Usuário**: postgres
- **Senha**: postgres

As tabelas são criadas automaticamente pelo Hibernate na primeira execução.

## 👨‍💻 Desenvolvimento

### Perfis disponíveis

- **default**: Configuração padrão
- **dev**: Logs detalhados e debug habilitado
- **prod**: Logs otimizados para produção

Para executar com perfil específico:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

## 📝 Licença

Este projeto foi desenvolvido para fins educacionais.

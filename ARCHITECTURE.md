# 🏗️ Arquitetura do Sistema

## Visão Geral

O **Conference Manager System** é uma aplicação distribuída baseada em microserviços que segue os princípios de arquitetura moderna e boas práticas de desenvolvimento.

## 📊 Diagrama de Arquitetura

```
┌─────────────────────────────────────────────────────────────┐
│                         FRONTEND                             │
│                   React + TypeScript                         │
│                     Redux Toolkit                            │
│                       (Port 5173)                            │
└────────────┬──────────────────────────┬─────────────────────┘
             │                          │
             │  HTTP + JWT              │  HTTP + JWT
             │                          │
    ┌────────▼────────┐        ┌───────▼──────────┐
    │  Auth Service   │        │ Conference Svc   │
    │  (Port 8081)    │        │  (Port 8082)     │
    │                 │        │                  │
    │  Spring Boot    │        │  Spring Boot     │
    │  + Kotlin       │        │  + Kotlin        │
    │  + JWT          │        │                  │
    │  + H2 DB        │        │  + H2 DB         │
    │  (authdb)       │        │  (conferencedb)  │
    └─────────────────┘        └──────────────────┘
```

## 🎯 Microserviços

### 1. Auth Service (Autenticação e Autorização)

**Responsabilidades:**
- Registro de usuários
- Autenticação (login)
- Geração de tokens JWT
- Validação de tokens
- Gerenciamento de roles e capabilities

**Tecnologias:**
- Spring Boot 3.2.0
- Spring Security
- JWT (JSON Web Tokens)
- H2 Database (in-memory)
- OpenAPI 3.0

**Endpoints Principais:**
```
POST /api/auth/register
POST /api/auth/login
POST /api/auth/validate
```

**Database Schema (H2 - authdb):**
- `users` - Informações dos usuários
- `user_roles` - Roles dos usuários
- `user_capabilities` - Capabilities dos usuários

### 2. Conference Service (Gestão de Conferências)

**Responsabilidades:**
- CRUD de conferências
- Upload e armazenamento de logos (BLOB)
- CRUD de submissões (papers)
- Upload e armazenamento de papers (BLOB)
- Sistema de review

**Tecnologias:**
- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database (in-memory)
- OpenAPI 3.0
- Multipart file upload

**Endpoints Principais:**
```
GET/POST/PUT/DELETE  /api/conferences
POST                 /api/conferences/{id}/logo
GET                  /api/conferences/{id}/logo
GET/POST/PUT/DELETE  /api/submissions
POST                 /api/submissions/{id}/paper
POST                 /api/submissions/{id}/review
```

**Database Schema (H2 - conferencedb):**
- `conferences` - Dados das conferências
- `submissions` - Submissões de papers
- `submission_authors` - Autores das submissões

### 3. Frontend (Interface do Usuário)

**Responsabilidades:**
- Interface do usuário (SPA)
- Gerenciamento de estado (Redux)
- Integração com APIs
- Roteamento
- Autenticação client-side

**Tecnologias:**
- React 18
- TypeScript
- Redux Toolkit
- React Router
- Axios
- Vite

**Estrutura de Componentes:**
```
App
├── Navigation
└── Pages
    ├── Home
    ├── Login / Register
    ├── ConferenceList
    ├── ConferenceDetails
    ├── CreateConference
    ├── MyConferences
    ├── SubmissionList
    └── CreateSubmission
```

## 🔒 Segurança

### JWT (JSON Web Tokens)

**Fluxo de Autenticação:**
1. Usuário faz login no Auth Service
2. Auth Service valida credenciais
3. Auth Service gera JWT com roles e capabilities
4. Frontend armazena o token
5. Frontend envia token em todas as requisições (Header: Authorization: Bearer <token>)
6. Conference Service valida token com Auth Service
7. Conference Service verifica capabilities para autorização

**Estrutura do Token JWT:**
```json
{
  "sub": "username",
  "roles": ["ADMIN", "ORGANIZER"],
  "capabilities": [
    "conference:create",
    "conference:read",
    "conference:update",
    "conference:delete"
  ],
  "iat": 1234567890,
  "exp": 1234654290
}
```

### Capability-Based Access Control

O sistema usa **capabilities** para controle de acesso granular:

| Capability               | Descrição                          |
|-------------------------|------------------------------------|
| conference:create       | Criar conferências                 |
| conference:read         | Ler conferências                   |
| conference:update       | Atualizar conferências             |
| conference:delete       | Deletar conferências               |
| submission:create       | Criar submissões                   |
| submission:read         | Ler submissões                     |
| submission:update       | Atualizar submissões               |
| submission:review       | Revisar submissões                 |
| submission:accept       | Aceitar/rejeitar submissões        |
| submission:manage       | Gerenciar todas as submissões      |
| user:manage             | Gerenciar usuários                 |

## 💾 Persistência de Dados

### H2 In-Memory Database

**Vantagens:**
- Zero configuração
- Rápido para desenvolvimento
- Console web para inspeção
- Reinício limpo a cada execução

**Desvantagens:**
- Dados perdidos ao reiniciar
- Não adequado para produção

**Para Produção:**
- Trocar por PostgreSQL, MySQL ou MongoDB
- Configurar apenas no `application.yml`
- Nenhuma alteração de código necessária

### BLOB Storage

**Logos de Conferências:**
- Armazenados como `BLOB` no H2
- Tipos suportados: image/jpeg, image/png, image/gif
- Limite: 10MB por arquivo

**Papers (PDFs):**
- Armazenados como `BLOB` no H2
- Tipos suportados: application/pdf, text/plain
- Limite: 10MB por arquivo

## 🌐 Comunicação Entre Serviços

### HTTP REST

**Conference Service → Auth Service:**
```
POST http://localhost:8081/api/auth/validate
Header: Authorization: Bearer <token>
```

**Frontend → Backend:**
```
Proxy Vite:
/api        → http://localhost:8082
/auth-api   → http://localhost:8081/api
```

## 📦 Padrões de Projeto

### Backend (Spring + Kotlin)

**Arquitetura em Camadas:**
1. **Controller** - Endpoints REST
2. **Service** - Lógica de negócio
3. **Repository** - Acesso a dados
4. **Model/Entity** - Entidades do domínio
5. **DTO** - Objetos de transferência de dados
6. **Security** - Autenticação e autorização

**Padrões Utilizados:**
- Repository Pattern
- DTO Pattern
- Dependency Injection
- Builder Pattern (Data Classes Kotlin)

### Frontend (React + TypeScript)

**Arquitetura:**
1. **Components** - Componentes reutilizáveis
2. **Pages** - Páginas da aplicação
3. **Services** - Comunicação com APIs
4. **Store** - Gerenciamento de estado (Redux)
5. **Types** - Definições TypeScript

**Padrões Utilizados:**
- Container/Presentational Components
- Redux Slices
- Custom Hooks
- Async Thunks

## 🔄 Fluxo de Dados

### Criar Conferência

```
User Action (Frontend)
    ↓
Redux Action (createConference)
    ↓
Axios HTTP POST /api/conferences
    ↓
Conference Controller (Spring)
    ↓
JWT Authentication Filter
    ↓
Validate Token with Auth Service
    ↓
Check Capability (conference:create)
    ↓
Conference Service (Business Logic)
    ↓
Conference Repository (JPA)
    ↓
H2 Database (Save)
    ↓
Return Response
    ↓
Update Redux Store
    ↓
Re-render UI
```

## 📈 Escalabilidade

**Atual (Desenvolvimento):**
- Todos os serviços em localhost
- Databases in-memory
- Single instance de cada serviço

**Produção (Sugestões):**
- Deploy em containers (Docker)
- Orquestração com Kubernetes
- Database externo (PostgreSQL)
- API Gateway (Spring Cloud Gateway)
- Service Discovery (Eureka)
- Distributed tracing (Zipkin/Jaeger)
- Load balancing
- Cache (Redis)
- Message Queue (RabbitMQ/Kafka)

## 🧪 Testes

**Backend:**
- Unit tests com JUnit 5
- Integration tests com @SpringBootTest
- Repository tests com @DataJpaTest

**Frontend:**
- Component tests com React Testing Library
- Redux tests
- E2E tests com Playwright/Cypress

## 📝 OpenAPI / Swagger

**Documentação Automática:**
- Auth Service: http://localhost:8081/swagger-ui.html
- Conference Service: http://localhost:8082/swagger-ui.html

**Features:**
- Descrição de todos os endpoints
- Request/Response schemas
- Try-it-out functionality
- Export OpenAPI JSON/YAML

## 🔍 Monitoramento

**Endpoints de Saúde (Spring Actuator):**
```
GET /actuator/health
GET /actuator/info
GET /actuator/metrics
```

**Logs:**
- Console output para desenvolvimento
- File logging para produção
- Log levels configuráveis

---

**Última atualização:** Outubro 2025

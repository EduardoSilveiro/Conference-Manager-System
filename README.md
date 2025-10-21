# Conference Manager System

Sistema completo de gerenciamento de conferências com microserviços Spring Boot + Kotlin no backend e React + TypeScript no frontend.

## 🚀 Tecnologias

### Backend
- **Spring Boot 3.2.0** + **Kotlin 1.9.20**
- **H2 Database** (In-Memory)
- **Spring Data JPA**
- **Spring Security** com **JWT**
- **OpenAPI 3.0** (Swagger UI)
- **Arquitetura de Microserviços**

### Frontend
- **React 18** + **TypeScript**
- **Redux Toolkit** (gerenciamento de estado)
- **React Router** (navegação)
- **Axios** (HTTP client)
- **Vite** (build tool)

## 📋 Pré-requisitos

- **Java 17** ou superior
- **Maven** (incluído no wrapper)
- **Node.js 18** ou superior
- **npm** ou **yarn**

## 🏗️ Arquitetura

O sistema é composto por 2 microserviços:

### 1. Auth Service (Porta 8081)
- Autenticação e autorização com JWT
- Gerenciamento de usuários e roles
- **Capabilities-based access control**
- Database H2: `authdb`

### 2. Conference Service (Porta 8082)
- Gerenciamento de conferências
- Gerenciamento de submissões (papers)
- **Armazenamento de imagens em BLOB**
- Database H2: `conferencedb`

### 3. Frontend (Porta 5173)
- SPA (Single Page Application)
- Integração com OpenAPI
- Proxy para os microserviços

## 🎯 Funcionalidades

### Roles e Capabilities
- **ADMIN**: Acesso total ao sistema
- **ORGANIZER**: Criar e gerenciar conferências
- **REVIEWER**: Revisar submissões
- **AUTHOR**: Submeter papers
- **USER**: Visualizar conferências

### Recursos
- ✅ Autenticação JWT
- ✅ CRUD de conferências
- ✅ Upload de logos (BLOB storage)
- ✅ Submissão de papers
- ✅ Sistema de review
- ✅ Controle de acesso baseado em capabilities
- ✅ Documentação OpenAPI automática

## 🚀 Como Executar

### Opção 1: Executar tudo com scripts (Recomendado)

#### Windows (PowerShell):
```powershell
.\start-all.ps1
```

#### Linux/Mac:
```bash
./start-all.sh
```

### Opção 2: Executar manualmente

#### 1. Iniciar Auth Service
```bash
cd backend/auth-service
mvnw spring-boot:run
```

#### 2. Iniciar Conference Service (em outro terminal)
```bash
cd backend/conference-service
mvnw spring-boot:run
```

#### 3. Iniciar Frontend (em outro terminal)
```bash
cd frontend
npm install
npm run dev
```

## 🌐 Acessar a Aplicação

- **Frontend**: http://localhost:5173
- **Auth Service API**: http://localhost:8081
- **Conference Service API**: http://localhost:8082
- **Auth Service Swagger**: http://localhost:8081/swagger-ui.html
- **Conference Service Swagger**: http://localhost:8082/swagger-ui.html
- **H2 Console (Auth)**: http://localhost:8081/h2-console
- **H2 Console (Conference)**: http://localhost:8082/h2-console

## 👥 Usuários de Teste

O sistema vem pré-carregado com os seguintes usuários:

| Username   | Password       | Roles                                    |
|------------|----------------|------------------------------------------|
| admin      | admin123       | ADMIN, ORGANIZER, REVIEWER, AUTHOR, USER |
| organizer  | organizer123   | ORGANIZER, AUTHOR, USER                  |
| reviewer   | reviewer123    | REVIEWER, AUTHOR, USER                   |
| author     | author123      | AUTHOR, USER                             |
| user       | user123        | USER                                     |

## 📚 Documentação da API

### Auth Service Endpoints

#### POST /api/auth/register
Registrar novo usuário
```json
{
  "username": "newuser",
  "password": "password123",
  "email": "user@example.com",
  "roles": ["USER", "AUTHOR"]
}
```

#### POST /api/auth/login
Fazer login
```json
{
  "username": "admin",
  "password": "admin123"
}
```

#### POST /api/auth/validate
Validar token JWT (Header: `Authorization: Bearer <token>`)

### Conference Service Endpoints

#### GET /api/conferences
Listar todas as conferências

#### POST /api/conferences
Criar nova conferência (requer token + capability `conference:create`)
```json
{
  "name": "My Conference 2025",
  "description": "Description here",
  "startDate": "2025-06-01",
  "endDate": "2025-06-05",
  "location": "Lisbon, Portugal",
  "website": "https://myconf.com",
  "status": "PUBLISHED"
}
```

#### POST /api/conferences/{id}/logo
Upload de logo (multipart/form-data)

#### POST /api/submissions
Criar nova submissão (requer token + capability `submission:create`)
```json
{
  "conferenceId": 1,
  "title": "My Paper Title",
  "abstract": "Paper abstract",
  "authors": ["Author 1", "Author 2"]
}
```

## 🔒 Segurança

- **JWT Tokens**: Autenticação stateless
- **Capability-based Access Control**: Controle granular de permissões
- **Password Encryption**: BCrypt
- **CORS**: Configurado para localhost
- **Spring Security**: Proteção de endpoints

## 🗄️ Banco de Dados H2

### Configurações de Acesso:

**Auth Service:**
- JDBC URL: `jdbc:h2:mem:authdb`
- Username: `sa`
- Password: (vazio)

**Conference Service:**
- JDBC URL: `jdbc:h2:mem:conferencedb`
- Username: `sa`
- Password: (vazio)

## 📦 Estrutura do Projeto

```
Conference Manager System/
├── backend/
│   ├── auth-service/          # Microserviço de autenticação
│   │   ├── src/main/kotlin/
│   │   └── pom.xml
│   └── conference-service/    # Microserviço de conferências
│       ├── src/main/kotlin/
│       └── pom.xml
├── frontend/                  # Aplicação React
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   ├── store/
│   │   └── types/
│   └── package.json
└── README.md
```

## 🛠️ Desenvolvimento

### Compilar Backend
```bash
cd backend/auth-service
mvnw clean install

cd backend/conference-service
mvnw clean install
```

### Compilar Frontend
```bash
cd frontend
npm run build
```

## 📝 Notas

- Os dados são armazenados em memória (H2) e serão perdidos ao reiniciar os serviços
- As portas padrão são 8081 (Auth), 8082 (Conference), e 5173 (Frontend)
- O frontend usa proxy para evitar problemas de CORS durante o desenvolvimento

## 🤝 Contribuindo

Este é um projeto de demonstração desenvolvido para fins acadêmicos.

## 📄 Licença

Este projeto é de código aberto e está disponível sob a licença MIT.

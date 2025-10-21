# 🎯 GUIA RÁPIDO - Como Executar o Projeto

## ✅ Você já tem tudo instalado!

Verificamos que você tem:
- ✅ Java 17
- ✅ Node.js 22.20.0
- ✅ Dependências npm instaladas

## 🚀 INICIAR O SISTEMA (3 Passos)

### Passo 1: Configurar JAVA_HOME

No PowerShell, execute:

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.1"
```

### Passo 2: Abrir 3 Terminais

**Terminal 1 - Auth Service:**
```powershell
cd "C:\Users\eduar\Documents\GitHub\Conference Manager System\backend\auth-service"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.1"
.\mvnw.cmd spring-boot:run
```

Aguarde ver: `Started AuthServiceApplication in ... seconds`

**Terminal 2 - Conference Service:**
```powershell
cd "C:\Users\eduar\Documents\GitHub\Conference Manager System\backend\conference-service"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.1"
.\mvnw.cmd spring-boot:run
```

Aguarde ver: `Started ConferenceServiceApplication in ... seconds`

**Terminal 3 - Frontend:**
```powershell
cd "C:\Users\eduar\Documents\GitHub\Conference Manager System\frontend"
npm run dev
```

Aguarde ver: `Local: http://localhost:5173/`

### Passo 3: Abrir no Navegador

Abra: **http://localhost:5173**

## 🔐 TESTAR O SISTEMA

### 1. Fazer Login
- Usuário: `admin`
- Senha: `admin123`

### 2. Ver Conferências
- Click em "Conferences" no menu
- Você verá 3 conferências pré-carregadas

### 3. Criar Nova Conferência
- Click em "Create Conference"
- Preencha o formulário
- Submit
- Veja sua conferência em "My Conferences"

### 4. Ver Documentação da API
- Auth Service: http://localhost:8081/swagger-ui.html
- Conference Service: http://localhost:8082/swagger-ui.html

### 5. Explorar o Banco de Dados
- H2 Console: http://localhost:8081/h2-console
  - JDBC URL: `jdbc:h2:mem:authdb`
  - Username: `sa`
  - Password: (vazio)

## 📋 CREDENCIAIS DE TESTE

| Usuário | Senha | Permissões |
|---------|-------|------------|
| admin | admin123 | Todas |
| organizer | organizer123 | Criar/Editar conferências |
| reviewer | reviewer123 | Revisar papers |
| author | author123 | Submeter papers |
| user | user123 | Visualizar apenas |

## ⚠️ PROBLEMAS?

### Maven Wrapper não funciona?

Se o `mvnw.cmd` não funcionar, você pode usar Maven diretamente (se tiver instalado):

```powershell
cd backend\auth-service
mvn spring-boot:run
```

### Porta em uso?

Se alguma porta (8081, 8082, 5173) estiver em uso:
1. Feche outros programas
2. Ou mude as portas nos arquivos `application.yml` e `vite.config.ts`

### Frontend não conecta?

1. Verifique se os 3 serviços estão rodando
2. Aguarde 1-2 minutos para tudo iniciar completamente
3. Limpe o cache do navegador (Ctrl+Shift+Del)

## 🎉 PRONTO!

Agora você tem um sistema completo de gerenciamento de conferências rodando!

### O que você pode fazer:

✅ Criar conferências
✅ Fazer upload de logos
✅ Gerenciar usuários
✅ Ver documentação da API
✅ Explorar o código
✅ Modificar e experimentar

---

**Divirta-se! 🚀**

Para mais detalhes, veja:
- `README.md` - Documentação completa
- `ARCHITECTURE.md` - Arquitetura do sistema
- `PROJECT_SUMMARY.md` - Resumo do que foi criado

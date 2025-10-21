# ✅ Checklist de Instalação

## Pré-requisitos Instalados

- [ ] Java 17+ instalado
- [ ] Node.js 18+ instalado
- [ ] Git instalado (opcional)

## Verificação da Instalação

Execute os comandos para verificar:

```bash
java -version
node --version
npm --version
```

## Passos de Instalação

### 1. Preparar o Frontend
```bash
cd frontend
npm install
```

### 2. Executar o Sistema

#### No Windows (PowerShell):
```powershell
.\start-all.ps1
```

#### No Linux/Mac:
```bash
chmod +x start-all.sh
./start-all.sh
```

### 3. Aguardar Inicialização

- ⏳ Auth Service: ~30 segundos
- ⏳ Conference Service: ~30 segundos  
- ⏳ Frontend: ~5 segundos

### 4. Acessar a Aplicação

Abra no navegador: **http://localhost:5173**

### 5. Testar Login

Use as credenciais de demonstração:
- Usuário: `admin`
- Senha: `admin123`

## URLs Importantes

| Serviço | URL |
|---------|-----|
| Frontend | http://localhost:5173 |
| Auth API Docs | http://localhost:8081/swagger-ui.html |
| Conference API Docs | http://localhost:8082/swagger-ui.html |
| H2 Console (Auth) | http://localhost:8081/h2-console |
| H2 Console (Conference) | http://localhost:8082/h2-console |

## Credenciais de Teste

| Usuário | Senha | Roles |
|---------|-------|-------|
| admin | admin123 | ADMIN, ORGANIZER, REVIEWER, AUTHOR, USER |
| organizer | organizer123 | ORGANIZER, AUTHOR, USER |
| reviewer | reviewer123 | REVIEWER, AUTHOR, USER |
| author | author123 | AUTHOR, USER |
| user | user123 | USER |

## Verificação de Funcionamento

### ✅ Backend (Auth Service)
1. Acesse: http://localhost:8081/swagger-ui.html
2. Deve ver a documentação da API

### ✅ Backend (Conference Service)
1. Acesse: http://localhost:8082/swagger-ui.html
2. Deve ver a documentação da API

### ✅ Frontend
1. Acesse: http://localhost:5173
2. Deve ver a página inicial
3. Click em "Login"
4. Entre com `admin` / `admin123`
5. Deve ser redirecionado para a home autenticado

### ✅ Criar Conferência
1. Faça login como `admin` ou `organizer`
2. Click em "Create Conference"
3. Preencha o formulário
4. Submit
5. Deve aparecer em "My Conferences"

### ✅ H2 Database
1. Acesse: http://localhost:8081/h2-console
2. JDBC URL: `jdbc:h2:mem:authdb`
3. Username: `sa`
4. Password: (deixe vazio)
5. Click "Connect"
6. Deve ver as tabelas do banco

## Problemas Comuns

### ❌ "Port already in use"
**Solução:** Mude as portas ou feche aplicações que estejam usando 8081, 8082 ou 5173

### ❌ "Cannot find module"
**Solução:** Execute `npm install` no diretório frontend

### ❌ "Java not found"
**Solução:** Instale Java 17+ e reinicie o terminal

### ❌ Frontend não carrega dados
**Solução:** Aguarde ~1 minuto para os serviços backend iniciarem completamente

### ❌ Erro de CORS
**Solução:** Certifique-se de acessar via http://localhost:5173 (não 127.0.0.1)

## Parar os Serviços

### Windows:
- Feche as janelas do PowerShell que foram abertas

### Linux/Mac:
- Pressione `Ctrl+C` no terminal onde executou `./start-all.sh`

## Reiniciar com Dados Limpos

Como o banco é in-memory, basta:
1. Parar todos os serviços
2. Iniciar novamente

Os dados de exemplo serão recarregados automaticamente.

## Próximos Passos

- [ ] Leia o `README.md` para mais detalhes
- [ ] Explore o `ARCHITECTURE.md` para entender a arquitetura
- [ ] Teste todas as funcionalidades
- [ ] Explore a documentação OpenAPI
- [ ] Inspecione o banco de dados H2

## Suporte

Se encontrar problemas:
1. Verifique os logs nos terminais
2. Consulte a documentação
3. Verifique as versões do Java e Node.js

---

**Divirta-se explorando o Conference Manager System! 🚀**

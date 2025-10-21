# 🚀 COMO INICIAR O SISTEMA - PASSO A PASSO

## ⚠️ IMPORTANTE: Você precisa dos 3 serviços rodando para usar o sistema!

### 📋 O que cada serviço faz:
1. **Auth Service (8081)** - Processa login e autenticação
2. **Conference Service (8082)** - Gerencia conferências  
3. **Frontend (5173)** - Interface web

**SEM os backends rodando, você só verá "Login Failed"!**

---

## 🎯 INICIAR TUDO (Windows PowerShell)

### Abra 3 janelas do PowerShell separadas:

### 🔐 TERMINAL 1 - Auth Service

```powershell
cd "C:\Users\eduar\Documents\GitHub\Conference Manager System\backend\auth-service"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.1"
.\mvnw.cmd spring-boot:run
```

**AGUARDE VER:** `Started AuthServiceApplication in XX seconds`

---

### 📊 TERMINAL 2 - Conference Service

```powershell
cd "C:\Users\eduar\Documents\GitHub\Conference Manager System\backend\conference-service"
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.1"
.\mvnw.cmd spring-boot:run
```

**AGUARDE VER:** `Started ConferenceServiceApplication in XX seconds`

---

### 🎨 TERMINAL 3 - Frontend

```powershell
cd "C:\Users\eduar\Documents\GitHub\Conference Manager System\frontend"
npm run dev
```

**AGUARDE VER:** `Local: http://localhost:5173/`

---

## ✅ VERIFICAR SE ESTÁ TUDO RODANDO

Abra estas URLs no navegador:

1. ✅ Frontend: http://localhost:5173
2. ✅ Auth API: http://localhost:8081/swagger-ui.html
3. ✅ Conference API: http://localhost:8082/swagger-ui.html

**Se todas as 3 abrirem, está funcionando!**

---

## 🔐 AGORA PODE FAZER LOGIN

- Usuário: `admin`
- Senha: `admin123`

---

## ⚠️ PROBLEMAS COMUNS

### "Login Failed"
**Causa:** Auth Service não está rodando
**Solução:** Verifique o Terminal 1, deve mostrar "Started AuthServiceApplication"

### "Connection refused" ou "Network Error"
**Causa:** Serviços backend não iniciaram
**Solução:** Aguarde 1-2 minutos para os serviços iniciarem completamente

### Maven baixa muitas coisas
**Normal!** Na primeira vez, o Maven baixa todas as dependências (2-5 minutos)

### "Port already in use"
**Causa:** Outro programa usando as portas 8081, 8082 ou 5173
**Solução:** Feche outros programas ou reinicie o computador

---

## 📝 ORDEM DE INICIALIZAÇÃO

1. **PRIMEIRO:** Auth Service (Terminal 1)
2. **SEGUNDO:** Conference Service (Terminal 2)  
3. **TERCEIRO:** Frontend (Terminal 3)

**NÃO feche os terminais enquanto usa o sistema!**

---

## 🛑 PARAR TUDO

Pressione `Ctrl+C` em cada terminal.

---

## 💡 DICA RÁPIDA

Para testar se o Auth Service está funcionando, abra:
http://localhost:8081/swagger-ui.html

Se abrir a página Swagger, o serviço está OK!

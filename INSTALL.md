# 🚀 Guia de Instalação Rápida

## Para quem NUNCA usou Spring Boot, Kotlin ou essas tecnologias

### Passo 1: Instalar Java ☕

1. Baixe o Java 17 ou superior:
   - Windows: https://www.oracle.com/java/technologies/downloads/#java17
   - Ou use OpenJDK: https://adoptium.net/

2. Após instalar, verifique no terminal:
   ```bash
   java -version
   ```
   Deve mostrar a versão 17 ou superior.

### Passo 2: Instalar Node.js 📦

1. Baixe o Node.js 18 ou superior:
   - https://nodejs.org/ (escolha a versão LTS)

2. Após instalar, verifique:
   ```bash
   node --version
   npm --version
   ```

### Passo 3: Clonar ou Baixar o Projeto 📥

Se você já tem o projeto, pule para o Passo 4.

### Passo 4: Instalar Dependências do Frontend 🎨

```bash
cd "Conference Manager System/frontend"
npm install
```

Aguarde a instalação terminar (pode demorar alguns minutos na primeira vez).

### Passo 5: Configurar JAVA_HOME (Windows) ⚙️

No PowerShell, configure o JAVA_HOME (substitua o caminho pelo seu Java):

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-17.0.1"
```

Para tornar permanente, adicione às variáveis de ambiente do Windows:
1. Painel de Controle → Sistema → Configurações avançadas
2. Variáveis de Ambiente
3. Nova variável do sistema: `JAVA_HOME` = `C:\Program Files\Java\jdk-17.0.1`

### Passo 6: Executar o Projeto 🎯

#### Opção A - Executar Manualmente (Recomendado para primeira vez):

**Terminal 1 - Auth Service:**
```powershell
cd "backend\auth-service"
.\mvnw.cmd spring-boot:run
```

Aguarde a mensagem: `Started AuthServiceApplication`

**Terminal 2 - Conference Service:**
```powershell
cd "backend\conference-service"
.\mvnw.cmd spring-boot:run
```

Aguarde a mensagem: `Started ConferenceServiceApplication`

**Terminal 3 - Frontend:**
```powershell
cd frontend
npm run dev
```

#### Opção B - Script Automático:

**Windows:**
```powershell
.\start-all.ps1
```

**Linux/Mac:**
```bash
chmod +x start-all.sh
./start-all.sh
```

### Passo 7: Aguardar os Serviços Iniciarem ⏳

- Auth Service levará ~30 segundos para iniciar
- Conference Service levará ~30 segundos para iniciar
- Frontend iniciará em ~5 segundos

Você verá mensagens no terminal indicando que os serviços estão rodando.

### Passo 8: Acessar a Aplicação 🌐

Abra seu navegador e acesse:
```
http://localhost:5173
```

### Passo 9: Fazer Login 🔐

Use uma das credenciais de teste:

- **Admin completo:**
  - Usuário: `admin`
  - Senha: `admin123`

- **Organizador:**
  - Usuário: `organizer`
  - Senha: `organizer123`

- **Autor:**
  - Usuário: `author`
  - Senha: `author123`

## 📋 O que você NÃO precisa instalar

✅ **Maven** - Incluído no projeto (Maven Wrapper)
✅ **Kotlin** - Gerenciado automaticamente pelo Maven
✅ **Spring Boot** - Gerenciado automaticamente pelo Maven
✅ **Banco de Dados** - H2 roda em memória, não precisa instalar nada

## ❓ Problemas Comuns

### "Java não é reconhecido como comando interno"
- Reinicie o terminal após instalar o Java
- Verifique se o Java está no PATH do sistema

### "node não é reconhecido como comando interno"
- Reinicie o terminal após instalar o Node.js
- Verifique se o Node.js está no PATH do sistema

### Porta 8081, 8082 ou 5173 já está em uso
- Feche outras aplicações que possam estar usando essas portas
- Ou modifique as portas nos arquivos de configuração

### Frontend não carrega os dados
- Verifique se os 3 serviços estão rodando
- Aguarde ~1 minuto para todos os serviços iniciarem completamente

## 🎓 Próximos Passos

1. ✅ Explore a interface em http://localhost:5173
2. ✅ Veja a documentação da API em http://localhost:8081/swagger-ui.html
3. ✅ Crie uma nova conferência (faça login como admin ou organizer)
4. ✅ Submeta um paper (faça login como author)
5. ✅ Explore o banco de dados H2 em http://localhost:8081/h2-console

## 📚 Recursos de Aprendizado

- **Spring Boot**: https://spring.io/guides
- **Kotlin**: https://kotlinlang.org/docs/getting-started.html
- **React**: https://react.dev/learn
- **TypeScript**: https://www.typescriptlang.org/docs/

## 💬 Dúvidas?

Leia o README.md principal para mais detalhes sobre a arquitetura e funcionalidades.

---

**Dica**: Mantenha os 3 terminais abertos enquanto usa a aplicação. Você pode ver os logs em tempo real!

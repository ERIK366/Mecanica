# Deploy do Mecanicanum — Render + Railway + Brevo

## 1. Arquitetura

- Render executa o WAR em Tomcat 10.1 com Java 17, por meio do Dockerfile.
- Railway hospeda o MySQL. O banco pode permanecer com o nome `railway`.
- Brevo envia os e-mails transacionais de recuperação de senha pela API HTTPS.

## 2. Importar o backup para o banco `railway`

O arquivo `sql/backup_mecanica_railway.sql` foi preparado a partir do backup original, substituindo o nome do schema `mecanica_erikpedros` por `railway`. Importe esse arquivo no MySQL do Railway usando um cliente MySQL (por exemplo, DBeaver ou MySQL Workbench) conectado ao endereço TCP público do Railway.

**Atenção:** o backup original contém instruções `DROP TABLE IF EXISTS` e recria objetos. Importe-o em um banco vazio ou faça backup do banco de destino antes. Não execute sobre dados que deseja preservar.

## 3. Variáveis do serviço MySQL no Railway

O Railway cria o banco com o nome definido pela variável `MYSQLDATABASE` (na instalação padrão, frequentemente `railway`). Confira os valores na aba Variables/Connect do serviço MySQL. As variáveis usuais são `MYSQLHOST`, `MYSQLPORT`, `MYSQLUSER`, `MYSQLPASSWORD`, `MYSQLDATABASE` e `MYSQL_URL`.

Como a aplicação será executada no Render, ela está fora da rede privada do Railway. No serviço MySQL do Railway, abra **Settings → Networking → Public Networking / TCP Proxy** e habilite um TCP Proxy para a porta MySQL interna (normalmente 3306). O Railway fornecerá um host público e uma porta externa. Não use o `MYSQLHOST` privado no Render.

## 4. Variáveis do serviço Web no Render

Crie um **Web Service** a partir do repositório Git que contém este diretório. Escolha **Docker** como runtime. O Render detectará o `Dockerfile`. Configure estas variáveis no painel do Render:

| Variável | Valor |
|---|---|
| `DB_HOST` | Host do TCP Proxy público do Railway |
| `DB_PORT` | Porta pública do TCP Proxy do Railway (não necessariamente 3306) |
| `DB_NAME` | `railway` (ou o valor exato de `MYSQLDATABASE`) |
| `DB_USER` | Valor de `MYSQLUSER` do Railway |
| `DB_PASSWORD` | Valor de `MYSQLPASSWORD` do Railway |
| `DB_SSL_MODE` | `PREFERRED` inicialmente; se o provedor exigir TLS, use `REQUIRED` |
| `APP_BASE_URL` | URL HTTPS pública do Render, por exemplo `https://seu-app.onrender.com` |
| `BREVO_API_KEY` | Chave de API transacional da Brevo |
| `MAIL_FROM` | Endereço de remetente verificado na Brevo |
| `MAIL_FROM_NAME` | `Mecanicanum` |

Não defina `DB_URL` se estiver usando as variáveis separadas acima. `DB_URL` tem prioridade caso exista. Não cole segredos em arquivos do GitHub.

O serviço Render deve ser do tipo **Web Service**, não Background Worker. O `start.sh` ajusta o Tomcat para a variável `PORT` fornecida pelo Render.

## 5. Configurar a Brevo

1. Crie/acesse a conta Brevo e habilite o envio transacional.
2. Em Senders & IP, cadastre e verifique o remetente que será usado em `MAIL_FROM`.
3. Para produção, autentique o domínio de envio com os registros DNS recomendados pela Brevo (SPF/DKIM; configure DMARC conforme sua política de domínio).
4. Gere uma API key e salve-a como `BREVO_API_KEY` no Render.
5. Salve `MAIL_FROM` com o mesmo endereço verificado na Brevo e `MAIL_FROM_NAME=Mecanicanum`.

O código usa `POST https://api.brevo.com/v3/smtp/email` com o cabeçalho `api-key`. Se `BREVO_API_KEY` estiver definida, usa a API. Se não estiver, tenta SMTP com `MAIL_USER` e `MAIL_PASS`.

## 6. Teste de ponta a ponta

1. Confirme que o deploy do Render terminou sem erro.
2. Abra a URL do Render e faça login.
3. Use “Esqueci minha senha” com um e-mail que esteja cadastrado na tabela `usuario`.
4. Confira a entrega na caixa de entrada/spam e no log transacional da Brevo.
5. Abra o link recebido e conclua a redefinição.
6. Teste o login com a nova senha.

A tabela `token_recuperacao` precisa existir. Ela já faz parte do backup SQL e guarda somente o hash do token, não o token em texto puro.

## 7. Desenvolvimento local

Copie `.env.example` para `.env` apenas para referência local (não faça commit do arquivo `.env`). Configure as variáveis no ambiente da IDE/terminal ou use as configurações equivalentes. Para o MySQL local, use `DB_NAME=mecanica_erikpedros`. Para a URL pública local, `APP_BASE_URL=http://localhost:8080`.

## 8. Observações importantes

- O projeto foi preparado para Java 17 + Tomcat 10.1 (Jakarta Servlet 6.0). O ambiente antigo GlassFish não é o runtime usado neste deploy.
- O nome `railway` é apenas o nome do schema no servidor. As tabelas e consultas da aplicação não dependem do schema codificado nos SQLs Java; a conexão escolhe o schema por `DB_NAME`.
- O Render e o Railway são serviços separados. A conexão do Render ao MySQL Railway via TCP Proxy trafega pela internet pública; use senha forte, mantenha credenciais privadas e evite expor a porta do banco sem necessidade.
- O build local não foi executado neste ambiente porque o Maven não está instalado. O Render fará o build Docker no deploy; valide o log de build e, se aparecer erro, envie o log completo para correção.

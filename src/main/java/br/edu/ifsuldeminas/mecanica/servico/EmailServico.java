package br.edu.ifsuldeminas.mecanica.servico;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/** Envia e-mails transacionais pela API Brevo; SMTP fica como alternativa local. */
public final class EmailServico {
    private static final Logger LOG = Logger.getLogger(EmailServico.class.getName());
    private EmailServico() {}

    public static boolean enviarLinkRecuperacao(String destino, String nomeUsuario, String link, int validadeMinutos) {
        String apiKey = AppConfig.get("BREVO_API_KEY", null);
        if (apiKey != null) return enviarBrevo(apiKey, destino, nomeUsuario, link, validadeMinutos);
        return enviarSmtp(destino, nomeUsuario, link, validadeMinutos);
    }

    private static boolean enviarBrevo(String apiKey, String destino, String nomeUsuario, String link, int minutos) {
        String remetente = AppConfig.get("MAIL_FROM", null);
        if (remetente == null) {
            LOG.severe("BREVO_API_KEY está configurada, mas MAIL_FROM (remetente verificado) não foi definido.");
            return false;
        }
        String nomeRemetente = AppConfig.get("MAIL_FROM_NAME", "Mecanicanum");
        String assunto = "Recuperação de senha - Mecanicanum";
        String corpo = "Olá, " + nomeUsuario + "!\n\n"
                + "Recebemos um pedido para redefinir a senha da sua conta no Mecanicanum.\n"
                + "Acesse o link a seguir em até " + minutos + " minutos. Ele só pode ser usado uma vez:\n\n"
                + link + "\n\nSe você não solicitou a alteração, ignore esta mensagem.";
        String json = "{\"sender\":{\"name\":\"" + jsonEscape(nomeRemetente)
                + "\",\"email\":\"" + jsonEscape(remetente) + "\"},"
                + "\"to\":[{\"email\":\"" + jsonEscape(destino) + "\",\"name\":\"" + jsonEscape(nomeUsuario) + "\"}],"
                + "\"subject\":\"" + jsonEscape(assunto) + "\","
                + "\"textContent\":\"" + jsonEscape(corpo) + "\"}";
        try {
            HttpClient cliente = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(15)).build();
            HttpRequest req = HttpRequest.newBuilder(URI.create("https://api.brevo.com/v3/smtp/email"))
                    .timeout(Duration.ofSeconds(20))
                    .header("accept", "application/json")
                    .header("api-key", apiKey)
                    .header("content-type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8)).build();
            HttpResponse<String> resp = cliente.send(req, HttpResponse.BodyHandlers.ofString());
            if (resp.statusCode() >= 200 && resp.statusCode() < 300) return true;
            LOG.severe("Brevo recusou o envio. HTTP " + resp.statusCode() + ": " + resp.body());
            return false;
        } catch (IOException e) {
            LOG.log(Level.SEVERE, "Falha de comunicação com a API Brevo.", e);
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOG.log(Level.SEVERE, "Envio pela API Brevo interrompido.", e);
            return false;
        }
    }

    private static boolean enviarSmtp(String destino, String nomeUsuario, String link, int minutos) {
        String usuario = AppConfig.get("MAIL_USER", null);
        String senha = AppConfig.get("MAIL_PASS", null);
        if (usuario == null || senha == null) {
            LOG.warning("E-mail não enviado: configure BREVO_API_KEY + MAIL_FROM ou MAIL_USER + MAIL_PASS.");
            return false;
        }
        String host = AppConfig.get("MAIL_HOST", "smtp-relay.brevo.com");
        int porta = Integer.parseInt(AppConfig.get("MAIL_PORT", "587"));
        String remetente = AppConfig.get("MAIL_FROM", usuario);
        Properties props = new Properties();
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", String.valueOf(porta));
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.starttls.required", "true");
        props.put("mail.smtp.ssl.checkserveridentity", "true");
        props.put("mail.smtp.connectiontimeout", "10000");
        props.put("mail.smtp.timeout", "10000");
        Session sessao = Session.getInstance(props, new Authenticator() {
            @Override protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(usuario, senha);
            }
        });
        try {
            MimeMessage msg = new MimeMessage(sessao);
            msg.setFrom(new InternetAddress(remetente, AppConfig.get("MAIL_FROM_NAME", "Mecanicanum"), "UTF-8"));
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destino, false));
            msg.setSubject("Recuperação de senha - Mecanicanum", "UTF-8");
            msg.setText("Olá, " + nomeUsuario + "!\n\nPara redefinir sua senha (link válido por " + minutos
                    + " minutos), acesse:\n" + link + "\n\nSe não solicitou, ignore esta mensagem.", "UTF-8");
            Transport.send(msg);
            return true;
        } catch (MessagingException | java.io.UnsupportedEncodingException e) {
            LOG.log(Level.SEVERE, "Falha ao enviar e-mail via SMTP.", e);
            return false;
        }
    }

    private static String jsonEscape(String s) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '\"': b.append("\\\""); break;
                case '\\': b.append("\\\\"); break;
                case '\n': b.append("\\n"); break;
                case '\r': b.append("\\r"); break;
                case '\t': b.append("\\t"); break;
                default: if (c < 0x20) b.append(String.format("\\u%04x", (int)c)); else b.append(c);
            }
        }
        return b.toString();
    }
}

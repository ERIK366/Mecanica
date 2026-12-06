package br.edu.ifsuldeminas.mecanica.modelo.dao;

import br.edu.ifsuldeminas.mecanica.servico.AppConfig;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/** Conexões JDBC configuradas por variáveis de ambiente. */
public final class ConnectionFactory {
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_URL = montarUrl();
    private static final String DB_USER = primeiro("DB_USER", "MYSQLUSER", "root");
    private static final String DB_PASSWORD = primeiro("DB_PASSWORD", "MYSQLPASSWORD", "");
    private static volatile ConnectionFactory instance;

    private ConnectionFactory() {
        try {
            Class.forName(DB_DRIVER);
        } catch (ClassNotFoundException ex) {
            throw new IllegalStateException("Driver MySQL não encontrado no WAR.", ex);
        }
    }

    private static String montarUrl() {
        String url = AppConfig.get("DB_URL", null);
        if (url != null) return url;
        String host = primeiro("DB_HOST", "MYSQLHOST", "localhost");
        String porta = primeiro("DB_PORT", "MYSQLPORT", "3306");
        String banco = primeiro("DB_NAME", "MYSQLDATABASE", "mecanica_erikpedros");
        String sslMode = AppConfig.get("DB_SSL_MODE", "PREFERRED");
        return "jdbc:mysql://" + host + ":" + porta + "/" + banco
                + "?sslMode=" + sslMode + "&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    }

    private static String primeiro(String principal, String alternativo, String padrao) {
        String valor = AppConfig.get(principal, null);
        return valor != null ? valor : AppConfig.get(alternativo, padrao);
    }

    public static ConnectionFactory getInstance() {
        if (instance == null) {
            synchronized (ConnectionFactory.class) {
                if (instance == null) instance = new ConnectionFactory();
            }
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public PreparedStatement getPreparedStatement(String sql) throws SQLException {
        return getConnection().prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
    }
}

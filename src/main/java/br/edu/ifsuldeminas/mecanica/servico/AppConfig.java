/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.servico;

/**
 *
 * @author erik1
 */
/**
 * Lê configurações sensíveis (SMTP, URL pública) de variáveis de ambiente
 * ou de propriedades da JVM (-DNOME=valor), para que senhas NUNCA fiquem no código.
 */
public final class AppConfig {

    private AppConfig() {
    }

    public static String get(String chave, String padrao) {
        String valor = System.getenv(chave);
        if (valor == null || valor.isBlank()) {
            valor = System.getProperty(chave);
        }
        return (valor == null || valor.isBlank()) ? padrao : valor.trim();
    }
}
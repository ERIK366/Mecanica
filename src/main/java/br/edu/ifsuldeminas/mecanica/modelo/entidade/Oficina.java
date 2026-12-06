/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/System/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.modelo.entidade;

/**
 *
 * @author 11197304657
 */
public class Oficina {

    private Integer codOficina;
    private String nomeOficina;
    private String enderecooficina;
    private String responsavel;
    private String cnpj;
    private String telefoneOficina;
    private String emailOficina;
    private String data_fundacao;

    public Integer getCodOficina() {
        return codOficina;
    }

    public void setCodOficina(Integer codOficina) {
        this.codOficina = codOficina;
    }

    public String getNomeOficina() {
        return nomeOficina;
    }

    public void setNomeOficina(String nomeOficina) {
        this.nomeOficina = nomeOficina;
    }

    public String getEnderecooficina() {
        return enderecooficina;
    }

    public void setEnderecooficina(String enderecooficina) {
        this.enderecooficina = enderecooficina;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getTelefoneOficina() {
        return telefoneOficina;
    }

    public void setTelefoneOficina(String telefoneOficina) {
        this.telefoneOficina = telefoneOficina;
    }

    public String getEmailOficina() {
        return emailOficina;
    }

    public void setEmailOficina(String emailOficina) {
        this.emailOficina = emailOficina;
    }

    public String getData_fundacao() {
        return data_fundacao;
    }

    public void setData_fundacao(String data_fundacao) {
        this.data_fundacao = data_fundacao;
    }

}
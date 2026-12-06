/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.modelo.entidade;

/**
 *
 * @author erik1
 */
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Funcionario {

    private Integer codFuncionario;
    private String nomeFuncionario;
    private String cpfFuncionario;
    private LocalDate data_Contratacao;
    private String telefone;
    private String emailFuncionario;
    private String bairroFuncionario;
    private String cidade;
    private String enderecoFuncionario;
    private LocalDate data_Demissao;
    private Double salario_Atual;

    private Oficina oficina = new Oficina();
    private Cargo cargo = new Cargo();

    public Integer getCodFuncionario() {
        return codFuncionario;
    }

    public void setCodFuncionario(Integer codFuncionario) {
        this.codFuncionario = codFuncionario;
    }

    public String getNomeFuncionario() {
        return nomeFuncionario;
    }

    public void setNomeFuncionario(String nomeFuncionario) {
        this.nomeFuncionario = nomeFuncionario;
    }

    public String getCpfFuncionario() {
        return cpfFuncionario;
    }

    public void setCpfFuncionario(String cpfFuncionario) {
        this.cpfFuncionario = cpfFuncionario;
    }

    public LocalDate getData_Contratacao() {
        return data_Contratacao;
    }

    public void setData_Contratacao(LocalDate data_Contratacao) {
        this.data_Contratacao = data_Contratacao;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmailFuncionario() {
        return emailFuncionario;
    }

    public void setEmailFuncionario(String emailFuncionario) {
        this.emailFuncionario = emailFuncionario;
    }

    public String getBairroFuncionario() {
        return bairroFuncionario;
    }

    public void setBairroFuncionario(String bairroFuncionario) {
        this.bairroFuncionario = bairroFuncionario;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEnderecoFuncionario() {
        return enderecoFuncionario;
    }

    public void setEnderecoFuncionario(String enderecoFuncionario) {
        this.enderecoFuncionario = enderecoFuncionario;
    }

    public LocalDate getData_Demissao() {
        return data_Demissao;
    }

    public void setData_Demissao(LocalDate data_Demissao) {
        this.data_Demissao = data_Demissao;
    }

    public Double getSalario_Atual() {
        return salario_Atual;
    }

    public void setSalario_Atual(Double salario_Atual) {
        this.salario_Atual = salario_Atual;
    }

    public Oficina getOficina() {
        return oficina;
    }

    public void setOficina(Oficina oficina) {
        this.oficina = oficina;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public String getDataContratacaoFormatada() {
        if (data_Contratacao == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return data_Contratacao.format(formatter);
    }

    public String getDataDemissaoFormatada() {
        if (data_Demissao == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return data_Demissao.format(formatter);
    }
}
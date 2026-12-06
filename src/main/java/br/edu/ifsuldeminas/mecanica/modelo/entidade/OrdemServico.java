package br.edu.ifsuldeminas.mecanica.modelo.entidade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class OrdemServico {

    private Integer codOrdemServico;
    private LocalDate data_abertura;
    private String descricao_problema;
    private String status;
    private LocalDate data_fechamento;
    private String prioridade;
    private String observacoes;
    private Double valorTotal;
    private LocalDate garantia_dias;

    private Veiculo veiculo = new Veiculo();

    public Integer getCodOrdemServico() {
        return codOrdemServico;
    }

    public void setCodOrdemServico(Integer codOrdemServico) {
        this.codOrdemServico = codOrdemServico;
    }

    public LocalDate getData_abertura() {
        return data_abertura;
    }

    public void setData_abertura(LocalDate data_abertura) {
        this.data_abertura = data_abertura;
    }

    public String getDescricao_problema() {
        return descricao_problema;
    }

    public void setDescricao_problema(String descricao_problema) {
        this.descricao_problema = descricao_problema;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getData_fechamento() {
        return data_fechamento;
    }

    public void setData_fechamento(LocalDate data_fechamento) {
        this.data_fechamento = data_fechamento;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public LocalDate getGarantia_dias() {
        return garantia_dias;
    }

    public void setGarantia_dias(LocalDate garantia_dias) {
        this.garantia_dias = garantia_dias;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public String getDataAberturaFormatada() {
        if (data_abertura == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return data_abertura.format(formatter);
    }

    public String getDataFechamentoFormatada() {
        if (data_fechamento == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return data_fechamento.format(formatter);
    }

    public String getGarantiaFormatada() {
        if (garantia_dias == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return garantia_dias.format(formatter);
    }
}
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

public class Agendamento {

    private Integer codAgendamento;
    private LocalDate dataAgendamento;
    private String horaAgendamento;
    private String status;
    private String observacoesAgendamento;

    private Veiculo veiculo = new Veiculo();

    public Integer getCodAgendamento() {
        return codAgendamento;
    }

    public void setCodAgendamento(Integer codAgendamento) {
        this.codAgendamento = codAgendamento;
    }

    public LocalDate getDataAgendamento() {
        return dataAgendamento;
    }

    public void setDataAgendamento(LocalDate dataAgendamento) {
        this.dataAgendamento = dataAgendamento;
    }

    public String getHoraAgendamento() {
        return horaAgendamento;
    }

    public void setHoraAgendamento(String horaAgendamento) {
        this.horaAgendamento = horaAgendamento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getObservacoesAgendamento() {
        return observacoesAgendamento;
    }

    public void setObservacoesAgendamento(String observacoesAgendamento) {
        this.observacoesAgendamento = observacoesAgendamento;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public String getDataAgendamentoFormatada() {
        if (dataAgendamento == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return dataAgendamento.format(formatter);
    }
}

package br.edu.ifsuldeminas.mecanica.modelo.entidade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author erik1
 */
public class Veiculo {
    private Integer codVeiculo;
    private String placa; // Atributo adicionado
    private String marca;
    private String modelo;
    private String tipoDoVeiculo;
    private String cor;
    private String chassi;
    private String combustivel;
    private LocalDate ano;
    private LocalDate data_ultima_revisao;
    
    private Cliente cliente = new Cliente();

    public Integer getCodVeiculo() {
        return codVeiculo;
    }

    public void setCodVeiculo(Integer codVeiculo) {
        this.codVeiculo = codVeiculo;
    }

    // Getter para a propriedade 'placa' exigida pela Expression Language (EL)
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getTipoDoVeiculo() {
        return tipoDoVeiculo;
    }

    public void setTipoDoVeiculo(String tipoDoVeiculo) {
        this.tipoDoVeiculo = tipoDoVeiculo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getChassi() {
        return chassi;
    }

    public void setChassi(String chassi) {
        this.chassi = chassi;
    }

    public String getCombustivel() {
        return combustivel;
    }

    public void setCombustivel(String combustivel) {
        this.combustivel = combustivel;
    }

    public LocalDate getAno() {
        return ano;
    }

    public void setAno(LocalDate ano) {
        this.ano = ano;
    }

    public LocalDate getData_ultima_revisao() {
        return data_ultima_revisao;
    }

    public void setData_ultima_revisao(LocalDate data_ultima_revisao) {
        this.data_ultima_revisao = data_ultima_revisao;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    public String getAnoFormatado() {
        if (ano == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return ano.format(formatter);
    }

    public String getRevisaoFormatado() {
        if (data_ultima_revisao == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return data_ultima_revisao.format(formatter);
    }
}
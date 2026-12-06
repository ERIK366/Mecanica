package br.edu.ifsuldeminas.mecanica.modelo.entidade;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ServicosOrdemServico {

    private Integer codServicosOrdemServico;
    private Servico servico = new Servico();
    private OrdemServico ordemServico = new OrdemServico();
    private Integer quantidade;
    private LocalDate data;
    private Double valor;

    public Integer getCodServicosOrdemServico() {
        return codServicosOrdemServico;
    }

    public void setCodServicosOrdemServico(Integer codServicosOrdemServico) {
        this.codServicosOrdemServico = codServicosOrdemServico;
    }

    public Servico getServico() {
        return servico;
    }

    public void setServico(Servico servico) {
        this.servico = servico;
    }

    public OrdemServico getOrdemServico() {
        return ordemServico;
    }

    public void setOrdemServico(OrdemServico ordemServico) {
        this.ordemServico = ordemServico;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Double getSubtotal() {
        if (quantidade == null || valor == null) {
            return 0.0;
        }
        return quantidade * valor;
    }
    
    public String getDataContratacaoFormatada() {
        if (data == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return data.format(formatter);
    }


    @Override
    public String toString() {
        return "ServicosOrdemServico{" +
                "codServicosOrdemServico=" + codServicosOrdemServico +
                ", servico=" + (servico != null ? servico.getDescricaoServico() : null) +
                ", ordemServico=" + (ordemServico != null ? ordemServico.getCodOrdemServico() : null) +
                ", quantidade=" + quantidade +
                ", data=" + data +
                ", valor=" + valor +
                '}';
    }
}

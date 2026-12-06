package br.edu.ifsuldeminas.mecanica.modelo.entidade;

public class Servico {


private Integer codServico;
private String descricaoServico;
private Double valorServico;
private String categoriaServico;
private String tempo_estimado;

public Integer getCodServico() {
    return codServico;
}

public void setCodServico(Integer codServico) {
    this.codServico = codServico;
}

public String getDescricaoServico() {
    return descricaoServico;
}

public void setDescricaoServico(String descricaoServico) {
    this.descricaoServico = descricaoServico;
}

public Double getValorServico() {
    return valorServico;
}

public void setValorServico(Double valorServico) {
    this.valorServico = valorServico;
}

public String getCategoriaServico() {
    return categoriaServico;
}

public void setCategoriaServico(String categoriaServico) {
    this.categoriaServico = categoriaServico;
}

public String getTempo_estimado() {
    return tempo_estimado;
}

public void setTempo_estimado(String tempo_estimado) {
    this.tempo_estimado = tempo_estimado;
}

@Override
public String toString() {
    return "Servico{" +
            "codServico=" + codServico +
            ", descricaoServico='" + descricaoServico + '\'' +
            ", valorServico=" + valorServico +
            ", categoriaServico='" + categoriaServico + '\'' +
            ", tempo_estimado='" + tempo_estimado + '\'' +
            '}';
}


}

package br.edu.ifsuldeminas.mecanica.modelo.dao;

import br.edu.ifsuldeminas.mecanica.modelo.entidade.Servico;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ServicoDao extends GenericoDAO<Servico> {


public void salvar(Servico objServico) {
    String sql = "INSERT INTO tbl_servico(DESCRICAOSERVICO, VALORSERVICO, CATEGORIASERVICO, TEMPO_ESTIMADO) VALUES(?,?,?,?)";
    save(sql,
            objServico.getDescricaoServico(),
            objServico.getValorServico(),
            objServico.getCategoriaServico(),
            objServico.getTempo_estimado());
}

public void alterar(Servico objServico) {
    String sql = "UPDATE tbl_servico SET DESCRICAOSERVICO=?, VALORSERVICO=?, CATEGORIASERVICO=?, TEMPO_ESTIMADO=? WHERE CODSERVICO=?";
    save(sql,
            objServico.getDescricaoServico(),
            objServico.getValorServico(),
            objServico.getCategoriaServico(),
            objServico.getTempo_estimado(),
            objServico.getCodServico());
}

public void excluir(Servico objServico) {
    String sql = "DELETE FROM tbl_servico WHERE CODSERVICO=?";
    save(sql, objServico.getCodServico());
}

public List<Servico> buscarTodosServico() {
    String sql = "SELECT * FROM tbl_servico";
    return buscarTodos(sql, new ServicoRowMapper());
}

public Servico buscarServicoPorId(int id) {
    String sql = "SELECT * FROM tbl_servico WHERE CODSERVICO=?";
    return buscarPorId(sql, new ServicoRowMapper(), id);
}

private static class ServicoRowMapper implements RowMapper<Servico> {

    @Override
    public Servico mapRow(ResultSet rs) throws SQLException {
        Servico objServico = new Servico();

        objServico.setCodServico(rs.getInt("CODSERVICO"));
        objServico.setDescricaoServico(rs.getString("DESCRICAOSERVICO"));
        objServico.setValorServico(rs.getDouble("VALORSERVICO"));
        objServico.setCategoriaServico(rs.getString("CATEGORIASERVICO"));
        objServico.setTempo_estimado(rs.getString("TEMPO_ESTIMADO"));

        System.out.println("Mapeando serviço: " + objServico.toString());

        return objServico;
    }
}


}

package br.edu.ifsuldeminas.mecanica.modelo.dao;

import br.edu.ifsuldeminas.mecanica.modelo.entidade.ServicosOrdemServico;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ServicosOrdemServicoDao extends GenericoDAO<ServicosOrdemServico> {

    public void salvar(ServicosOrdemServico obj) {
        String sql = "INSERT INTO tbl_servicosordemservico(servico_codServico, ordemServico_codOrdemServico, quantidade, data, valor) VALUES(?,?,?,?,?)";
        save(sql,obj.getServico().getCodServico(),obj.getOrdemServico().getCodOrdemServico(), obj.getQuantidade(),obj.getData(), obj.getValor());
    }

    public void alterar(ServicosOrdemServico obj) {
        String sql = "UPDATE tbl_servicosordemservico SET servico_codServico=?,ordemServico_codOrdemServico=?, quantidade=?, data=?, valor=? WHERE codServicosOrdemServico=?";
        save(sql,obj.getServico().getCodServico(),obj.getOrdemServico().getCodOrdemServico(),obj.getQuantidade(),obj.getData(),obj.getValor(),obj.getCodServicosOrdemServico());
    }

    public void excluir(ServicosOrdemServico obj) {
        String sql = "DELETE FROM tbl_servicosordemservico WHERE codServicosOrdemServico=?";
        save(sql, obj.getCodServicosOrdemServico());
    }

    public void excluirPorOrdemServico(int codOrdemServico) {
        String sql = "DELETE FROM tbl_servicosordemservico WHERE ordemServico_codOrdemServico=?";
        save(sql, codOrdemServico);
    }

    public List<ServicosOrdemServico> buscarTodosServicosOrdemServico() {
        String sql = "SELECT * FROM tbl_servicosordemservico";
        return buscarTodos(sql, new ServicosOrdemServicoRowMapper());
    }

    public ServicosOrdemServico buscarServicosOrdemServicoPorId(int id) {
        String sql = "SELECT * FROM tbl_servicosordemservico WHERE codServicosOrdemServico=?";
        return buscarPorId(sql, new ServicosOrdemServicoRowMapper(), id);
    }

    
    public List<ServicosOrdemServico> buscarPorOrdemServico(int codOrdemServico) {
        List<ServicosOrdemServico> todos = buscarTodosServicosOrdemServico();
        List<ServicosOrdemServico> filtrados = new ArrayList<>();

        for (ServicosOrdemServico item : todos) {
            if (item.getOrdemServico().getCodOrdemServico() == codOrdemServico) {
                filtrados.add(item);
            }
        }
        return filtrados;
    }

    private static class ServicosOrdemServicoRowMapper implements RowMapper<ServicosOrdemServico> {
        ServicoDao servicoDao = new ServicoDao();

        @Override
        public ServicosOrdemServico mapRow(ResultSet rs) throws SQLException {
            ServicosOrdemServico obj = new ServicosOrdemServico();
            obj.setCodServicosOrdemServico(rs.getInt("codServicosOrdemServico"));
            obj.setServico(servicoDao.buscarServicoPorId(rs.getInt("servico_codServico")));
            obj.getOrdemServico().setCodOrdemServico(rs.getInt("ordemServico_codOrdemServico"));
            obj.setQuantidade(rs.getInt("quantidade"));
            obj.setData(converterData(rs.getDate("data")));
            obj.setValor(rs.getDouble("valor"));

            System.out.println("Mapeando o objeto " + obj.toString());
            return obj;
        }
        private LocalDate converterData(java.sql.Date data) {
            return data != null ? data.toLocalDate() : null;
        }
    }
}

package br.edu.ifsuldeminas.mecanica.modelo.dao;

import br.edu.ifsuldeminas.mecanica.modelo.entidade.OrdemServico;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class OrdemServicoDao extends GenericoDAO<OrdemServico> {

    public void salvar(OrdemServico objOrdemServico) {
        String sql = "INSERT INTO tbl_ordemservico(data_abertura, descricao_problema, status, data_fechamento, prioridade, observacoes, valorTotal, garantia_dias, veiculo_codVeiculo) VALUES(?,?,?,?,?,?,?,?,?)";
        save(sql, objOrdemServico.getData_abertura(), objOrdemServico.getDescricao_problema(), objOrdemServico.getStatus(), objOrdemServico.getData_fechamento(), objOrdemServico.getPrioridade(), objOrdemServico.getObservacoes(), objOrdemServico.getValorTotal(), objOrdemServico.getGarantia_dias(), objOrdemServico.getVeiculo().getCodVeiculo());
    }

    public void alterar(OrdemServico objOrdemServico) {
        String sql = "UPDATE tbl_ordemservico SET data_abertura=?, descricao_problema=?, status=?, data_fechamento=?, prioridade=?, observacoes=?, valorTotal=?, garantia_dias=?, veiculo_codVeiculo=? WHERE codOrdemServico=?";
        save(sql, objOrdemServico.getData_abertura(), objOrdemServico.getDescricao_problema(), objOrdemServico.getStatus(), objOrdemServico.getData_fechamento(), objOrdemServico.getPrioridade(), objOrdemServico.getObservacoes(), objOrdemServico.getValorTotal(), objOrdemServico.getGarantia_dias(), objOrdemServico.getVeiculo().getCodVeiculo(), objOrdemServico.getCodOrdemServico());
    }

    public void excluir(OrdemServico objOrdemServico) {
        String sql = "DELETE FROM tbl_ordemservico WHERE codOrdemServico=?";
        save(sql, objOrdemServico.getCodOrdemServico());
    }

    public List<OrdemServico> buscarTodasOrdensServico() {
        String sql = "SELECT * FROM tbl_ordemservico";
        return buscarTodos(sql, new OrdemServicoRowMapper());
    }

    public OrdemServico buscarOrdemServicoPorId(int id) {
        String sql = "SELECT * FROM tbl_ordemservico WHERE codOrdemServico=?";
        return buscarPorId(sql, new OrdemServicoRowMapper(), id);
    }

    // Retorna o código da última OS inserida (usado ao gravar os serviços da OS)
    public int getUltimoId() {
        String sql = "SELECT * FROM tbl_ordemservico ORDER BY codOrdemServico DESC LIMIT 1";
        List<OrdemServico> lista = buscarTodos(sql, new OrdemServicoRowMapper());
        return lista.isEmpty() ? 0 : lista.get(0).getCodOrdemServico();
    }

    private static class OrdemServicoRowMapper implements RowMapper<OrdemServico> {
        VeiculoDao veiculoDao = new VeiculoDao();

        @Override
        public OrdemServico mapRow(ResultSet rs) throws SQLException {
            OrdemServico objOrdemServico = new OrdemServico();
            objOrdemServico.setCodOrdemServico(rs.getInt("codOrdemServico"));
            objOrdemServico.setData_abertura(converterData(rs.getDate("data_abertura")));
            objOrdemServico.setDescricao_problema(rs.getString("descricao_problema"));
            objOrdemServico.setStatus(rs.getString("status"));
            objOrdemServico.setData_fechamento(converterData(rs.getDate("data_fechamento")));
            objOrdemServico.setPrioridade(rs.getString("prioridade"));
            objOrdemServico.setObservacoes(rs.getString("observacoes"));
            objOrdemServico.setValorTotal(rs.getDouble("valorTotal"));
            objOrdemServico.setGarantia_dias(converterData(rs.getDate("garantia_dias")));
            objOrdemServico.setVeiculo(veiculoDao.buscarVeiculoPorId(rs.getInt("veiculo_codVeiculo")));

            System.out.println("Mapeando o objeto " + objOrdemServico.toString());
            return objOrdemServico;
        }

        // Converte java.sql.Date para LocalDate, tratando coluna nula
        private LocalDate converterData(java.sql.Date data) {
            return data != null ? data.toLocalDate() : null;
        }
    }
}

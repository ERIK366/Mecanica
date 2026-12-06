/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.modelo.dao;

/**
 *
 * @author erik1
 */

import br.edu.ifsuldeminas.mecanica.modelo.entidade.Agendamento;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class AgendamentoDao extends GenericoDAO<Agendamento>{

    public void salvar (Agendamento objAgendamento){
        String sql = "INSERT INTO tbl_agendamento(dataAgendamento, horaAgendamento, status, observacoesAgendamento, veiculo_codVeiculo) VALUES(?,?,?,?,?)";
        save(sql, objAgendamento.getDataAgendamento(), objAgendamento.getHoraAgendamento(), objAgendamento.getStatus(), objAgendamento.getObservacoesAgendamento(), objAgendamento.getVeiculo().getCodVeiculo());
    }

    public void alterar(Agendamento objAgendamento){
        String sql= "UPDATE tbl_agendamento SET dataAgendamento=?, horaAgendamento=?, status=?, observacoesAgendamento=?, veiculo_codVeiculo=? WHERE codAgendamento=?";
        save(sql, objAgendamento.getDataAgendamento(), objAgendamento.getHoraAgendamento(), objAgendamento.getStatus(), objAgendamento.getObservacoesAgendamento(), objAgendamento.getVeiculo().getCodVeiculo(), objAgendamento.getCodAgendamento());
    }

    public void excluir(Agendamento objAgendamento){
        String sql= "DELETE FROM tbl_agendamento WHERE codAgendamento=?";
        save(sql, objAgendamento.getCodAgendamento());
    }

    public List<Agendamento> buscarTodosAgendamentos(){
        String sql = "SELECT * FROM tbl_agendamento";
        return buscarTodos(sql, new AgendamentoRowMapper());
    }

    public Agendamento buscarAgendamentoPorId(int id){
        String sql = "SELECT * FROM tbl_agendamento WHERE codAgendamento=?";
        return buscarPorId(sql, new AgendamentoRowMapper(), id);
    }

    private static class AgendamentoRowMapper implements RowMapper<Agendamento>{

        VeiculoDao veiculoDao = new VeiculoDao();

        @Override
        public Agendamento mapRow(ResultSet rs) throws SQLException {

            Agendamento objAgendamento = new Agendamento();
            objAgendamento.setCodAgendamento(rs.getInt("codAgendamento"));
            objAgendamento.setDataAgendamento(rs.getDate("dataAgendamento").toLocalDate());
            objAgendamento.setHoraAgendamento(rs.getString("horaAgendamento"));
            objAgendamento.setStatus(rs.getString("status"));
            objAgendamento.setObservacoesAgendamento(rs.getString("observacoesAgendamento"));
            objAgendamento.setVeiculo(veiculoDao.buscarVeiculoPorId(rs.getInt("veiculo_codVeiculo")));

            System.out.println("Mapeando o objeto " + objAgendamento.toString());
            return objAgendamento;
        }

    }
}

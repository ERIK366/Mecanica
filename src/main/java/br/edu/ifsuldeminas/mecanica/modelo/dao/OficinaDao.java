/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.modelo.dao;

import br.edu.ifsuldeminas.mecanica.modelo.entidade.Oficina;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 11197304657
 */
public class OficinaDao extends GenericoDAO<Oficina> {

    public void salvar(Oficina objOficina) {
        String sql = "INSERT INTO tbl_oficina(NOMEOFICINA,ENDERECOOFICINA,RESPONSAVEL,CNPJ,TELEFONEOFICINA,EMAILOFICINA,DATA_FUNDACAO) VALUES(?,?,?,?,?,?,?)";

        save(sql,
                objOficina.getNomeOficina(),
                objOficina.getEnderecooficina(),
                objOficina.getResponsavel(),
                objOficina.getCnpj(),
                objOficina.getTelefoneOficina(),
                objOficina.getEmailOficina(),
                objOficina.getData_fundacao());
    }

    public void alterar(Oficina objOficina) {
        String sql = "UPDATE tbl_oficina SET NOMEOFICINA=?,ENDERECOOFICINA=?,RESPONSAVEL=?,CNPJ=?,TELEFONEOFICINA=?,EMAILOFICINA=?,DATA_FUNDACAO=? WHERE CODOFICINA=?";

        save(sql,
                objOficina.getNomeOficina(),
                objOficina.getEnderecooficina(),
                objOficina.getResponsavel(),
                objOficina.getCnpj(),
                objOficina.getTelefoneOficina(),
                objOficina.getEmailOficina(),
                objOficina.getData_fundacao(),
                objOficina.getCodOficina());
    }

    public void excluir(Oficina objOficina) {
        String sql = "DELETE FROM tbl_oficina WHERE CODOFICINA=?";
        save(sql, objOficina.getCodOficina());
    }

    public List<Oficina> buscarTodosOficina() {
        String sql = "SELECT * FROM tbl_oficina";
        return buscarTodos(sql, new OficinaRowMapper());
    }

    public Oficina buscarOficinaPorId(int id) {
        String sql = "SELECT * FROM tbl_oficina WHERE CODOFICINA=?";
        return buscarPorId(sql, new OficinaRowMapper(), id);
    }

    private static class OficinaRowMapper implements RowMapper<Oficina> {

        @Override
        public Oficina mapRow(ResultSet rs) throws SQLException {

            Oficina objOficina = new Oficina();

            objOficina.setCodOficina(rs.getInt("CODOFICINA"));
            objOficina.setNomeOficina(rs.getString("NOMEOFICINA"));
            objOficina.setEnderecooficina(rs.getString("ENDERECOOFICINA"));
            objOficina.setResponsavel(rs.getString("RESPONSAVEL"));
            objOficina.setCnpj(rs.getString("CNPJ"));
            objOficina.setTelefoneOficina(rs.getString("TELEFONEOFICINA"));
            objOficina.setEmailOficina(rs.getString("EMAILOFICINA"));
            objOficina.setData_fundacao(rs.getString("DATA_FUNDACAO"));

            System.out.println("Mapeando o objeto: " + objOficina.toString());

            return objOficina;
        }
    }
}
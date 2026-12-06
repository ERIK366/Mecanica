/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.modelo.dao;

import br.edu.ifsuldeminas.mecanica.modelo.entidade.Peca;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PecaDao extends GenericoDAO<Peca> {

    public void salvar(Peca objPeca) {
        String sql = "INSERT INTO tbl_peca (NOMEPECA, VALORPECA, QUANTESTOQUE, FABRICANTE, GARANTIA, VALIDADE) VALUES (?,?,?,?,?,?)";
        save(sql, objPeca.getNomePeca(), objPeca.getValorPeca(), objPeca.getQuantEstoque(), objPeca.getFabricante(), objPeca.getGarantia(), objPeca.getValidade());
    }

    public void alterar(Peca objPeca) {
        String sql = "UPDATE tbl_peca SET NOMEPECA=?, VALORPECA=?, QUANTESTOQUE=?, FABRICANTE=?, GARANTIA=?, VALIDADE=? WHERE CODPECA=?";
        save(sql, objPeca.getNomePeca(), objPeca.getValorPeca(), objPeca.getQuantEstoque(), objPeca.getFabricante(), objPeca.getGarantia(), objPeca.getValidade(), objPeca.getCodPeca());
    }

    public void excluir(Peca objPeca) {
        String sql = "DELETE FROM tbl_peca WHERE CODPECA=?";
        save(sql, objPeca.getCodPeca());
    }

    public List<Peca> buscarTodasPecas() {
        String sql = "SELECT * FROM tbl_peca";
        return buscarTodos(sql, new PecaRowMapper());
    }

    public Peca buscarPecaPorId(int id) {
        String sql = "SELECT * FROM tbl_peca WHERE CODPECA=?";
        return buscarPorId(sql, new PecaRowMapper(), id);
    }

    private static class PecaRowMapper implements RowMapper<Peca> {

        @Override
        public Peca mapRow(ResultSet rs) throws SQLException {
            Peca objPeca = new Peca();

            objPeca.setCodPeca(rs.getInt("CODPECA"));
            objPeca.setNomePeca(rs.getString("NOMEPECA"));
            objPeca.setValorPeca(rs.getDouble("VALORPECA"));
            objPeca.setQuantEstoque(rs.getInt("QUANTESTOQUE"));
            objPeca.setFabricante(rs.getString("FABRICANTE"));
            objPeca.setGarantia(rs.getString("GARANTIA"));
            objPeca.setValidade(rs.getString("VALIDADE"));

            return objPeca;
        }
    }
}
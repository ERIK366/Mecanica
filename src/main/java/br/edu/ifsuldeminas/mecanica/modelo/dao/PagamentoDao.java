/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.modelo.dao;

/**
 *
 * @author erik1
 */

import br.edu.ifsuldeminas.mecanica.modelo.entidade.Pagamento;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PagamentoDao extends GenericoDAO<Pagamento>{
    public void salvar (Pagamento objPagamento){
        String sql = "INSERT INTO tbl_pagamento(valor, forma_pagamento, dataPagamento, numero_parcelas, desconto, acrescimo, comprovante, statusPagamento, ordemServico_codOrdemServico) VALUES(?,?,?,?,?,?,?,?,?)";
        save(sql, objPagamento.getValor(), objPagamento.getForma_pagamento(), objPagamento.getDataPagamento(), objPagamento.getNumero_parcelas(), objPagamento.getDesconto(), objPagamento.getAcrescimo(), objPagamento.getComprovante(), objPagamento.getStatusPagamento(), objPagamento.getOrdemServico().getCodOrdemServico());
    }

    public void alterar(Pagamento objPagamento){
        String sql= "UPDATE tbl_pagamento SET valor=?, forma_pagamento=?, dataPagamento=?, numero_parcelas=?, desconto=?, acrescimo=?, comprovante=?, statusPagamento=?, ordemServico_codOrdemServico=? WHERE codPagamento=?";
        save(sql, objPagamento.getValor(), objPagamento.getForma_pagamento(), objPagamento.getDataPagamento(), objPagamento.getNumero_parcelas(), objPagamento.getDesconto(), objPagamento.getAcrescimo(), objPagamento.getComprovante(), objPagamento.getStatusPagamento(), objPagamento.getOrdemServico().getCodOrdemServico(), objPagamento.getCodPagamento());
    }

    public void excluir(Pagamento objPagamento){
        String sql= "DELETE FROM tbl_pagamento WHERE codPagamento=?";
        save(sql, objPagamento.getCodPagamento());
    }

    public List<Pagamento> buscarTodosPagamentos(){
        String sql = "SELECT * FROM tbl_pagamento";
        return buscarTodos(sql, new PagamentoRowMapper());
    }

    public Pagamento buscarPagamentoPorId(int id){
        String sql = "SELECT * FROM tbl_pagamento WHERE codPagamento=?";
        return buscarPorId(sql, new PagamentoRowMapper(), id);
    }

    private static class PagamentoRowMapper implements RowMapper<Pagamento>{
        OrdemServicoDao ordemServicoDao = new OrdemServicoDao();

        @Override
        public Pagamento mapRow(ResultSet rs) throws SQLException {
            Pagamento objPagamento = new Pagamento();
            objPagamento.setCodPagamento(rs.getInt("codPagamento"));
            objPagamento.setValor(rs.getDouble("valor"));
            objPagamento.setForma_pagamento(rs.getString("forma_pagamento"));
            java.sql.Date dataPagamento = rs.getDate("dataPagamento");
            objPagamento.setDataPagamento(dataPagamento != null ? dataPagamento.toLocalDate() : null);
            objPagamento.setNumero_parcelas(rs.getInt("numero_parcelas"));
            objPagamento.setDesconto(rs.getDouble("desconto"));
            objPagamento.setAcrescimo(rs.getDouble("acrescimo"));
            objPagamento.setComprovante(rs.getString("comprovante"));
            objPagamento.setStatusPagamento(rs.getString("statusPagamento"));
            objPagamento.setOrdemServico(ordemServicoDao.buscarOrdemServicoPorId(rs.getInt("ordemServico_codOrdemServico")));

            System.out.println("Mapeando o objeto "+objPagamento.toString());
            return objPagamento;
        }

    }
}


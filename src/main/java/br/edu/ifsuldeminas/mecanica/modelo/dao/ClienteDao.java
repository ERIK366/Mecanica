/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.modelo.dao;

import br.edu.ifsuldeminas.mecanica.modelo.entidade.Cliente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 11197304657
 */
public class ClienteDao extends GenericoDAO<Cliente>{
    public void salvar(Cliente objCliente) {
        String sql = "INSERT INTO tbl_cliente(NOMECLIENTE,CPFCLIENTE,TELEFONECLIENTE,DATA_CADASTRO,ENDERECOCLIENTE,EMAILCLIENTE,BAIRROCLIENTE,CIDADECLIENTE,UF,CEP) VALUES(?,?,?,?,?,?,?,?,?,?)";
        save(sql, objCliente.getNomeCliente(), objCliente.getCpfCliente(), objCliente.getTelefoneCliente(), objCliente.getData_cadastro(), objCliente.getEnderecoCliente(), objCliente.getEmailCliente(), objCliente.getBairroCliente(), objCliente.getCidadeCliente(), objCliente.getUf(), objCliente.getCep());
    }

    public void alterar(Cliente objCliente) {
        String sql = "UPDATE tbl_cliente SET NOMECLIENTE=?,CPFCLIENTE=?,TELEFONECLIENTE=?,DATA_CADASTRO=?,ENDERECOCLIENTE=?,EMAILCLIENTE=?,BAIRROCLIENTE=?,CIDADECLIENTE=?,UF=?,CEP=?  WHERE CODCLIENTE=?";
        save(sql, objCliente.getNomeCliente(), objCliente.getCpfCliente(), objCliente.getTelefoneCliente(), objCliente.getData_cadastro(), objCliente.getEnderecoCliente(), objCliente.getEmailCliente(), objCliente.getBairroCliente(), objCliente.getCidadeCliente(), objCliente.getUf(), objCliente.getCep(), objCliente.getCodCliente());    
    }

    public void excluir(Cliente objCliente) {
        String sql = "DELETE FROM tbl_cliente WHERE CODCLIENTE=?";
        save(sql, objCliente.getCodCliente());
    }

    public List<Cliente> buscarTodosCliente() {
        String sql = "SELECT * FROM tbl_cliente";
        return buscarTodos(sql, new ClienteRowMapper());
    }

    public Cliente buscarClientePorld(int id) {
        String sql = "SELECT * FROM tbl_cliente WHERE CODCLIENTE=?";
        return buscarPorId(sql, new ClienteRowMapper(), id);
    }

    private static class ClienteRowMapper implements RowMapper<Cliente> {

        @Override
        public Cliente mapRow(ResultSet rs) throws SQLException {
            Cliente objCliente = new Cliente();

            objCliente.setCodCliente(rs.getInt("CODCLIENTE"));
            objCliente.setNomeCliente(rs.getString("NOMECLIENTE"));
            objCliente.setCpfCliente(rs.getString("CPFCLIENTE"));
            objCliente.setTelefoneCliente(rs.getString("TELEFONECLIENTE"));
            objCliente.setData_cadastro(rs.getString("DATA_CADASTRO"));
            objCliente.setEnderecoCliente(rs.getString("ENDERECOCLIENTE"));
            objCliente.setEmailCliente(rs.getString("EMAILCLIENTE"));
            objCliente.setBairroCliente(rs.getString("BAIRROCLIENTE"));
            objCliente.setCidadeCliente(rs.getString("CIDADECLIENTE"));
            objCliente.setUf(rs.getString("UF"));
            objCliente.setCep(rs.getString("CEP"));
            
          System.out.println("Mapeando o objeto: " + objCliente.toString());

            return objCliente;
        }
    }
}
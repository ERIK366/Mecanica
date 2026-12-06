/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.modelo.dao;

import br.edu.ifsuldeminas.mecanica.modelo.entidade.Veiculo;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author erik1
 */
public class VeiculoDao extends GenericoDAO<Veiculo>{
    public void salvar (Veiculo objVeiculo){
        String sql = "INSERT INTO tbl_veiculo(marca, modelo, tipoDoVeiculo, cor, chassi, combustivel, ano, data_ultima_revisao, cliente_codCliente) VALUES(?,?,?,?,?,?,?,?,?)";
        save(sql, objVeiculo.getMarca(),objVeiculo.getModelo(), objVeiculo.getTipoDoVeiculo(), objVeiculo.getCor(), objVeiculo.getChassi(), objVeiculo.getCombustivel(), objVeiculo.getAno(), objVeiculo.getData_ultima_revisao(), objVeiculo.getCliente().getCodCliente());
    }
    
    public void alterar(Veiculo objVeiculo){
        String sql= "UPDATE tbl_veiculo SET marca=?, modelo=?, tipoDoVeiculo=?, cor=?, chassi=?, combustivel=?, ano=?, data_ultima_revisao=?, cliente_codCliente=? WHERE codVeiculo=?";
        save(sql, objVeiculo.getMarca(), objVeiculo.getModelo(), objVeiculo.getTipoDoVeiculo(), objVeiculo.getCor(), objVeiculo.getChassi(), objVeiculo.getCombustivel(), objVeiculo.getAno(), objVeiculo.getData_ultima_revisao(), objVeiculo.getCliente().getCodCliente(), objVeiculo.getCodVeiculo());
    }
    
    public void excluir(Veiculo objVeiculo){
        String sql= "DELETE FROM tbl_veiculo WHERE codVeiculo=?";
        save(sql, objVeiculo.getCodVeiculo());
    }
    
    public List<Veiculo> buscarTodosVeiculos(){
        String sql = "SELECT * FROM tbl_veiculo";
        return buscarTodos(sql, new VeiculoRowMapper());
    }
    
    public Veiculo buscarVeiculoPorId(int id){
        String sql = "SELECT * FROM tbl_veiculo WHERE codVeiculo=?";
        return buscarPorId(sql, new VeiculoRowMapper(), id);
    }
    
    
    private static class VeiculoRowMapper implements RowMapper<Veiculo>{
        ClienteDao clienteDao = new ClienteDao();
        
        @Override
        public Veiculo mapRow(ResultSet rs) throws SQLException {
            Veiculo objVeiculo = new Veiculo();
            objVeiculo.setCodVeiculo(rs.getInt("codVeiculo"));
            objVeiculo.setMarca(rs.getString("marca"));
            objVeiculo.setModelo(rs.getString("modelo"));
            objVeiculo.setTipoDoVeiculo(rs.getString("tipoDoVeiculo"));
            objVeiculo.setCor(rs.getString("cor"));
            objVeiculo.setChassi(rs.getString("chassi"));
            objVeiculo.setCombustivel(rs.getString("combustivel"));
            objVeiculo.setAno(rs.getDate("ano").toLocalDate());
            objVeiculo.setData_ultima_revisao(rs.getDate("data_ultima_revisao").toLocalDate());
            objVeiculo.setCliente(clienteDao.buscarClientePorld(rs.getInt("cliente_codCliente")));
            
            System.out.println("Mapeando o objeto "+objVeiculo.toString());
            return objVeiculo;
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.modelo.dao;

/**
 *
 * @author erik1
 */
import br.edu.ifsuldeminas.mecanica.modelo.entidade.Funcionario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FuncionarioDao extends GenericoDAO<Funcionario>{
    public void salvar (Funcionario objFuncionario){
        String sql = "INSERT INTO tbl_funcionario(nomeFuncionario, cpfFuncionario, data_Contratacao, telefone, emailFuncionario, bairroFuncionario, cidade, enderecoFuncionario, data_Demissao, salario_Atual, oficina_codOficina, cargo_codCargo) VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";
        save(sql, objFuncionario.getNomeFuncionario(), objFuncionario.getCpfFuncionario(), objFuncionario.getData_Contratacao(), objFuncionario.getTelefone(), objFuncionario.getEmailFuncionario(), objFuncionario.getBairroFuncionario(), objFuncionario.getCidade(), objFuncionario.getEnderecoFuncionario(), objFuncionario.getData_Demissao(), objFuncionario.getSalario_Atual(), objFuncionario.getOficina().getCodOficina(), objFuncionario.getCargo().getCodCargo());
    }
    
    public void alterar(Funcionario objFuncionario){
        String sql= "UPDATE tbl_funcionario SET nomeFuncionario=?, cpfFuncionario=?, data_Contratacao=?, telefone=?, emailFuncionario=?, bairroFuncionario=?, cidade=?, enderecoFuncionario=?, data_Demissao=?, salario_Atual=?, oficina_codOficina=?, cargo_codCargo=? WHERE codFuncionario=?";
        save(sql, objFuncionario.getNomeFuncionario(), objFuncionario.getCpfFuncionario(), objFuncionario.getData_Contratacao(), objFuncionario.getTelefone(), objFuncionario.getEmailFuncionario(), objFuncionario.getBairroFuncionario(), objFuncionario.getCidade(), objFuncionario.getEnderecoFuncionario(), objFuncionario.getData_Demissao(), objFuncionario.getSalario_Atual(), objFuncionario.getOficina().getCodOficina(), objFuncionario.getCargo().getCodCargo(), objFuncionario.getCodFuncionario());
    }
    
    public void excluir(Funcionario objFuncionario){
        String sql= "DELETE FROM tbl_funcionario WHERE codFuncionario=?";
        save(sql, objFuncionario.getCodFuncionario());
    }
    
    public List<Funcionario> buscarTodosFuncionarios(){
        String sql = "SELECT * FROM tbl_funcionario";
        return buscarTodos(sql, new FuncionarioRowMapper());
    }
    
    public Funcionario buscarFuncionarioPorId(int id){
        String sql = "SELECT * FROM tbl_funcionario WHERE codFuncionario=?";
        return buscarPorId(sql, new FuncionarioRowMapper(), id);
    }
    
    private static class FuncionarioRowMapper implements RowMapper<Funcionario>{
        OficinaDao oficinaDao = new OficinaDao();
        CargoDao cargoDao = new CargoDao();
        
        @Override
        public Funcionario mapRow(ResultSet rs) throws SQLException {
            Funcionario objFuncionario = new Funcionario();
            objFuncionario.setCodFuncionario(rs.getInt("codFuncionario"));
            objFuncionario.setNomeFuncionario(rs.getString("nomeFuncionario"));
            objFuncionario.setCpfFuncionario(rs.getString("cpfFuncionario"));
            objFuncionario.setData_Contratacao(converterData(rs.getDate("data_Contratacao")));
            objFuncionario.setTelefone(rs.getString("telefone"));
            objFuncionario.setEmailFuncionario(rs.getString("emailFuncionario"));
            objFuncionario.setBairroFuncionario(rs.getString("bairroFuncionario"));
            objFuncionario.setCidade(rs.getString("cidade"));
            objFuncionario.setEnderecoFuncionario(rs.getString("enderecoFuncionario"));
            objFuncionario.setData_Demissao(converterData(rs.getDate("data_Demissao")));
            objFuncionario.setSalario_Atual(rs.getObject("salario_Atual", Double.class));
            objFuncionario.setOficina(oficinaDao.buscarOficinaPorId(rs.getInt("oficina_codOficina")));
            objFuncionario.setCargo(cargoDao.buscarCargoPorId(rs.getInt("cargo_codCargo")));
            
            System.out.println("Mapeando o objeto "+objFuncionario.toString());
            return objFuncionario;
        }

        private java.time.LocalDate converterData(java.sql.Date data) {
            return data != null ? data.toLocalDate() : null;
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.modelo.dao;

import br.edu.ifsuldeminas.mecanica.modelo.entidade.Cargo;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author 11197304657
 */
public class CargoDao extends GenericoDAO<Cargo> {

    public void salvar(Cargo objCargo) {

        String sql = "INSERT INTO tbl_cargo(NOMECARGO,SALARIO_INICIAL,DESCRICAOCARGO) VALUES(?,?,?)";

        save(sql,
                objCargo.getNomeCargo(),
                objCargo.getSalario_inicial(),
                objCargo.getDescricaoCargo());
    }

    public void alterar(Cargo objCargo) {

        String sql = "UPDATE tbl_cargo SET NOMECARGO=?,SALARIO_INICIAL=?,DESCRICAOCARGO=? WHERE CODCARGO=?";

        save(sql,
                objCargo.getNomeCargo(),
                objCargo.getSalario_inicial(),
                objCargo.getDescricaoCargo(),
                objCargo.getCodCargo());
    }

    public void excluir(Cargo objCargo) {

        String sql = "DELETE FROM tbl_cargo WHERE CODCARGO=?";

        save(sql, objCargo.getCodCargo());
    }

    public List<Cargo> buscarTodosCargo() {

        String sql = "SELECT * FROM tbl_cargo";

        return buscarTodos(sql, new CargoRowMapper());
    }

    public Cargo buscarCargoPorId(int id) {

        String sql = "SELECT * FROM tbl_cargo WHERE CODCARGO=?";

        return buscarPorId(sql, new CargoRowMapper(), id);
    }

    private static class CargoRowMapper implements RowMapper<Cargo> {

        @Override
        public Cargo mapRow(ResultSet rs) throws SQLException {

            Cargo objCargo = new Cargo();

            objCargo.setCodCargo(rs.getInt("CODCARGO"));
            objCargo.setNomeCargo(rs.getString("NOMECARGO"));
            objCargo.setSalario_inicial(rs.getDouble("SALARIO_INICIAL"));
            objCargo.setDescricaoCargo(rs.getString("DESCRICAOCARGO"));

            System.out.println("Mapeando o objeto: " + objCargo.toString());

            return objCargo;
        }
    }
}
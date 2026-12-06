/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.controlador;

/**
 *
 * @author erik1
 */

import br.edu.ifsuldeminas.mecanica.modelo.dao.ClienteDao;
import br.edu.ifsuldeminas.mecanica.modelo.dao.VeiculoDao;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.Cliente;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.Veiculo;
import br.edu.ifsuldeminas.mecanica.servico.WebConstantes;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet(WebConstantes.BASE_PATH+"/VeiculoControlador")
public class VeiculoControlador extends HttpServlet{
    String codVeiculo="", marca="", modelo="", tipoDoVeiculo="", cor="", chassi="", combustivel="", ano="", data_ultima_revisao="", cliente_codCliente="", opcao="";
    Veiculo objVeiculo= new Veiculo();
    VeiculoDao objVeiculoDao = new VeiculoDao();
    Cliente objCliente= new Cliente();
    ClienteDao objClienteDao = new ClienteDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }
            codVeiculo = request.getParameter("codVeiculo");
            marca = request.getParameter("marca");
            modelo = request.getParameter("modelo");
            tipoDoVeiculo = request.getParameter("tipoDoVeiculo");
            cor = request.getParameter("cor");
            chassi = request.getParameter("chassi");
            combustivel = request.getParameter("combustivel");
            ano = request.getParameter("ano");
            data_ultima_revisao = request.getParameter("data_ultima_revisao");
            cliente_codCliente = request.getParameter("cliente_codCliente");

            switch(opcao){
                case "cadastrar":
                    cadastrar(request,response);
                    break;
                case "enviarAlterar":
                    enviarAlterar(request,response);
                    break;
                case "executarAlterar":
                    executarAlterar(request,response);
                    break;
                case "enviarExcluir":
                    enviarExcluir(request,response);
                    break;
                case "executarExcluir":
                    executarExcluir(request,response);
                    break;
                case "cancelar":
                    cancelar(request,response);
                default:
                    throw new IllegalArgumentException("opcao inválida: "+opcao);
            }
        }catch(NumberFormatException ex){
            response.getWriter().println("Erro: um ou mais parêmetrso não são válidos");
        }catch (IllegalArgumentException ex){
            response.getWriter().println("Erro um ou mais parâmetros ausentes");
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objVeiculo.setMarca(marca);
        objVeiculo.setModelo(modelo);
        objVeiculo.setTipoDoVeiculo(tipoDoVeiculo);
        objVeiculo.setCor(cor);
        objVeiculo.setChassi(chassi);
        objVeiculo.setCombustivel(combustivel);
        objVeiculo.setAno(LocalDate.parse(ano));
        objVeiculo.setData_ultima_revisao(LocalDate.parse(data_ultima_revisao));
        objVeiculo.getCliente().setCodCliente(Integer.valueOf(cliente_codCliente));
        objVeiculoDao.salvar(objVeiculo);
        request.setAttribute("mensagem","Veiculo cadastrado com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Veiculo> listaVeiculo = objVeiculoDao.buscarTodosVeiculos();
        request.setAttribute("listaVeiculo", listaVeiculo);

        List<Cliente> listaCliente = objClienteDao.buscarTodosCliente();
        request.setAttribute("listaCliente", listaCliente);

        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroVeiculo.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codVeiculo", codVeiculo);
        request.setAttribute("marca", marca);
        request.setAttribute("modelo", modelo);
        request.setAttribute("tipoDoVeiculo", tipoDoVeiculo);
        request.setAttribute("cor", cor);
        request.setAttribute("chassi", chassi);
        request.setAttribute("combustivel", combustivel);
        request.setAttribute("ano", ano);
        request.setAttribute("data_ultima_revisao", data_ultima_revisao);
        request.setAttribute("cliente_codCliente", cliente_codCliente);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objVeiculo.setCodVeiculo(Integer.valueOf(codVeiculo));
        objVeiculo.setMarca(marca);
        objVeiculo.setModelo(modelo);
        objVeiculo.setTipoDoVeiculo(tipoDoVeiculo);
        objVeiculo.setCor(cor);
        objVeiculo.setChassi(chassi);
        objVeiculo.setCombustivel(combustivel);
        objVeiculo.setAno(LocalDate.parse(ano));
        objVeiculo.setData_ultima_revisao(LocalDate.parse(data_ultima_revisao));
        objVeiculo.getCliente().setCodCliente(Integer.valueOf(cliente_codCliente));
        objVeiculoDao.alterar(objVeiculo);
        encaminharPagina(request, response);
        
    }
    
    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codVeiculo", codVeiculo);
        request.setAttribute("marca", marca);
        request.setAttribute("modelo", modelo);
        request.setAttribute("tipoDoVeiculo", tipoDoVeiculo);
        request.setAttribute("cor", cor);
        request.setAttribute("chassi", chassi);
        request.setAttribute("combustivel", combustivel);
        request.setAttribute("ano", ano);
        request.setAttribute("data_ultima_revisao", data_ultima_revisao);
        request.setAttribute("cliente_codCliente", cliente_codCliente);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }
    
    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objVeiculo.setCodVeiculo(Integer.valueOf(codVeiculo));
        objVeiculoDao.excluir(objVeiculo);
        request.setAttribute("mensagem", "Veiculo excluído com sucesso");
        encaminharPagina(request, response);
    }
    
    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codVeiculo", "");
        request.setAttribute("marca", "");
        request.setAttribute("modelo", "");
        request.setAttribute("tipoDoVeiculo", "");
        request.setAttribute("cor", "");
        request.setAttribute("chassi", "");
        request.setAttribute("combustivel", "");
        request.setAttribute("ano", "");
        request.setAttribute("data_ultima_revisao", "");
        request.setAttribute("codigo_codCliente", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);

    }
    
    
}

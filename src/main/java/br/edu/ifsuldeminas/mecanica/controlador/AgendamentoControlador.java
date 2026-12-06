/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.controlador;

/**
 *
 * @author erik1
 */

import br.edu.ifsuldeminas.mecanica.modelo.dao.AgendamentoDao;
import br.edu.ifsuldeminas.mecanica.modelo.dao.VeiculoDao;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.Agendamento;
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

@WebServlet(WebConstantes.BASE_PATH+"/AgendamentoControlador")
public class AgendamentoControlador extends HttpServlet{
    String codAgendamento="", dataAgendamento="", horaAgendamento="", status="", observacoesAgendamento="", veiculo_codVeiculo="", opcao="";
    Agendamento objAgendamento= new Agendamento();
    AgendamentoDao objAgendamentoDao = new AgendamentoDao();
    Veiculo objVeiculo= new Veiculo();
    VeiculoDao objVeiculoDao = new VeiculoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }

            codAgendamento = request.getParameter("codAgendamento");
            dataAgendamento = request.getParameter("dataAgendamento");
            horaAgendamento = request.getParameter("horaAgendamento");
            status = request.getParameter("status");
            observacoesAgendamento = request.getParameter("observacoesAgendamento");
            veiculo_codVeiculo = request.getParameter("veiculo_codVeiculo");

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
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos");
        }catch (IllegalArgumentException ex){
            response.getWriter().println("Erro um ou mais parâmetros ausentes");
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objAgendamento.setDataAgendamento(LocalDate.parse(dataAgendamento));
        objAgendamento.setHoraAgendamento(horaAgendamento);
        objAgendamento.setStatus(status);
        objAgendamento.setObservacoesAgendamento(observacoesAgendamento);
        objAgendamento.getVeiculo().setCodVeiculo(Integer.valueOf(veiculo_codVeiculo));
        objAgendamentoDao.salvar(objAgendamento);
        request.setAttribute("mensagem","Agendamento cadastrado com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Agendamento> listaAgendamento = objAgendamentoDao.buscarTodosAgendamentos();
        request.setAttribute("listaAgendamento", listaAgendamento);

        List<Veiculo> listaVeiculo = objVeiculoDao.buscarTodosVeiculos();
        request.setAttribute("listaVeiculo", listaVeiculo);

        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroAgendamento.jsp");
        dispacher.forward(request, response);
    }
        protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codAgendamento", codAgendamento);
        request.setAttribute("dataAgendamento", dataAgendamento);
        request.setAttribute("horaAgendamento", horaAgendamento);
        request.setAttribute("status", status);
        request.setAttribute("observacoesAgendamento", observacoesAgendamento);
        request.setAttribute("veiculo_codVeiculo", veiculo_codVeiculo);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objAgendamento.setCodAgendamento(Integer.valueOf(codAgendamento));
        objAgendamento.setDataAgendamento(LocalDate.parse(dataAgendamento));
        objAgendamento.setHoraAgendamento(horaAgendamento);
        objAgendamento.setStatus(status);
        objAgendamento.setObservacoesAgendamento(observacoesAgendamento);
        objAgendamento.getVeiculo().setCodVeiculo(Integer.valueOf(veiculo_codVeiculo));
        objAgendamentoDao.alterar(objAgendamento);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codAgendamento", codAgendamento);
        request.setAttribute("dataAgendamento", dataAgendamento);
        request.setAttribute("horaAgendamento", horaAgendamento);
        request.setAttribute("status", status);
        request.setAttribute("observacoesAgendamento", observacoesAgendamento);
        request.setAttribute("veiculo_codVeiculo", veiculo_codVeiculo);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objAgendamento.setCodAgendamento(Integer.valueOf(codAgendamento));
        objAgendamentoDao.excluir(objAgendamento);
        request.setAttribute("mensagem", "Agendamento excluído com sucesso");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codAgendamento", "");
        request.setAttribute("dataAgendamento", "");
        request.setAttribute("horaAgendamento", "");
        request.setAttribute("status", "");
        request.setAttribute("observacoesAgendamento", "");
        request.setAttribute("veiculo_codVeiculo", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }

}

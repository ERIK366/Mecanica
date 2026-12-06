/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.controlador;

/**
 *
 * @author erik1
 */

import br.edu.ifsuldeminas.mecanica.modelo.dao.OrdemServicoDao;
import br.edu.ifsuldeminas.mecanica.modelo.dao.VeiculoDao;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.OrdemServico;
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
import java.time.format.DateTimeParseException;
import java.util.List;

@WebServlet(WebConstantes.BASE_PATH+"/OrdemServicoControlador")
public class OrdemServicoControlador extends HttpServlet{

    // DAOs podem ficar como campos: eles não guardam estado de requisição,
    // então não têm o problema de concorrência entre usuários.
    OrdemServicoDao objOrdemServicoDao = new OrdemServicoDao();
    VeiculoDao objVeiculoDao = new VeiculoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            String opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }

            String codOrdemServico = request.getParameter("codOrdemServico");
            String data_abertura = request.getParameter("data_abertura");
            String descricao_problema = request.getParameter("descricao_problema");
            String status = request.getParameter("status");
            String data_fechamento = request.getParameter("data_fechamento");
            String prioridade = request.getParameter("prioridade");
            String observacoes = request.getParameter("observacoes");
            String valorTotal = request.getParameter("valorTotal");
            String garantia_dias = request.getParameter("garantia_dias");
            String codVeiculo = request.getParameter("codVeiculo");

            switch(opcao){
                case "cadastrar":
                    cadastrar(request,response, data_abertura, descricao_problema, status, data_fechamento,
                            prioridade, observacoes, valorTotal, garantia_dias, codVeiculo);
                    break;
                case "enviarAlterar":
                    enviarAlterar(request,response, codOrdemServico, data_abertura, descricao_problema, status,
                            data_fechamento, prioridade, observacoes, valorTotal, garantia_dias, codVeiculo);
                    break;
                case "executarAlterar":
                    executarAlterar(request,response, codOrdemServico, data_abertura, descricao_problema, status,
                            data_fechamento, prioridade, observacoes, valorTotal, garantia_dias, codVeiculo);
                    break;
                case "enviarExcluir":
                    enviarExcluir(request,response, codOrdemServico, data_abertura, descricao_problema, status,
                            data_fechamento, prioridade, observacoes, valorTotal, garantia_dias, codVeiculo);
                    break;
                case "executarExcluir":
                    executarExcluir(request,response, codOrdemServico);
                    break;
                case "cancelar":
                    cancelar(request,response);
                    break;
                default:
                    throw new IllegalArgumentException("opcao inválida: "+opcao);
            }
        }catch(NumberFormatException ex){
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos (número)");
        }catch(DateTimeParseException ex){
            response.getWriter().println("Erro: uma ou mais datas estão em formato inválido");
        }catch (IllegalArgumentException ex){
            response.getWriter().println("Erro: um ou mais parâmetros ausentes");
        }catch (NullPointerException ex){
            response.getWriter().println("Erro: dados obrigatórios não informados");
        }
    }

    // Converte a string do formulário para LocalDate, tratando o campo deixado em branco
    protected LocalDate parseDataOpcional(String valor) {
        return (valor != null && !valor.isEmpty()) ? LocalDate.parse(valor) : null;
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response,
            String data_abertura, String descricao_problema, String status, String data_fechamento,
            String prioridade, String observacoes, String valorTotal, String garantia_dias,
            String codVeiculo) throws ServletException, IOException {

        OrdemServico objOrdemServico = new OrdemServico();
        // Garante que o veículo interno não seja null antes de usar
        if (objOrdemServico.getVeiculo() == null) {
            objOrdemServico.setVeiculo(new Veiculo());
        }

        objOrdemServico.setData_abertura(LocalDate.parse(data_abertura));
        objOrdemServico.setDescricao_problema(descricao_problema);
        objOrdemServico.setStatus(status);
        objOrdemServico.setData_fechamento(parseDataOpcional(data_fechamento));
        objOrdemServico.setPrioridade(prioridade);
        objOrdemServico.setObservacoes(observacoes);
        objOrdemServico.setValorTotal(Double.valueOf(valorTotal));
        objOrdemServico.setGarantia_dias(parseDataOpcional(garantia_dias));
        objOrdemServico.getVeiculo().setCodVeiculo(Integer.valueOf(codVeiculo));

        objOrdemServicoDao.salvar(objOrdemServico);
        request.setAttribute("mensagem","Ordem de Serviço cadastrada com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<OrdemServico> listaOrdemServico = objOrdemServicoDao.buscarTodasOrdensServico();
        request.setAttribute("listaOrdemServico", listaOrdemServico);

        List<Veiculo> listaVeiculo = objVeiculoDao.buscarTodosVeiculos();
        request.setAttribute("listaVeiculo", listaVeiculo);

        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroOrdemServico.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response,
            String codOrdemServico, String data_abertura, String descricao_problema, String status,
            String data_fechamento, String prioridade, String observacoes, String valorTotal,
            String garantia_dias, String codVeiculo) throws ServletException, IOException{

        request.setAttribute("codOrdemServico", codOrdemServico);
        request.setAttribute("data_abertura", data_abertura);
        request.setAttribute("descricao_problema", descricao_problema);
        request.setAttribute("status", status);
        request.setAttribute("data_fechamento", data_fechamento);
        request.setAttribute("prioridade", prioridade);
        request.setAttribute("observacoes", observacoes);
        request.setAttribute("valorTotal", valorTotal);
        request.setAttribute("garantia_dias", garantia_dias);
        request.setAttribute("codVeiculo", codVeiculo);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response,
            String codOrdemServico, String data_abertura, String descricao_problema, String status,
            String data_fechamento, String prioridade, String observacoes, String valorTotal,
            String garantia_dias, String codVeiculo) throws ServletException, IOException{

        OrdemServico objOrdemServico = new OrdemServico();
        if (objOrdemServico.getVeiculo() == null) {
            objOrdemServico.setVeiculo(new Veiculo());
        }

        objOrdemServico.setCodOrdemServico(Integer.valueOf(codOrdemServico));
        objOrdemServico.setData_abertura(LocalDate.parse(data_abertura));
        objOrdemServico.setDescricao_problema(descricao_problema);
        objOrdemServico.setStatus(status);
        objOrdemServico.setData_fechamento(parseDataOpcional(data_fechamento));
        objOrdemServico.setPrioridade(prioridade);
        objOrdemServico.setObservacoes(observacoes);
        objOrdemServico.setValorTotal(Double.valueOf(valorTotal));
        objOrdemServico.setGarantia_dias(parseDataOpcional(garantia_dias));
        objOrdemServico.getVeiculo().setCodVeiculo(Integer.valueOf(codVeiculo));

        objOrdemServicoDao.alterar(objOrdemServico);
        request.setAttribute("mensagem","Ordem de Serviço alterada com sucesso");
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response,
            String codOrdemServico, String data_abertura, String descricao_problema, String status,
            String data_fechamento, String prioridade, String observacoes, String valorTotal,
            String garantia_dias, String codVeiculo) throws ServletException, IOException{

        request.setAttribute("codOrdemServico", codOrdemServico);
        request.setAttribute("data_abertura", data_abertura);
        request.setAttribute("descricao_problema", descricao_problema);
        request.setAttribute("status", status);
        request.setAttribute("data_fechamento", data_fechamento);
        request.setAttribute("prioridade", prioridade);
        request.setAttribute("observacoes", observacoes);
        request.setAttribute("valorTotal", valorTotal);
        request.setAttribute("garantia_dias", garantia_dias);
        request.setAttribute("codVeiculo", codVeiculo);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response,
            String codOrdemServico) throws ServletException, IOException{

        OrdemServico objOrdemServico = new OrdemServico();
        objOrdemServico.setCodOrdemServico(Integer.valueOf(codOrdemServico));

        objOrdemServicoDao.excluir(objOrdemServico);
        request.setAttribute("mensagem", "Ordem de Serviço excluída com sucesso");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codOrdemServico", "");
        request.setAttribute("data_abertura", "");
        request.setAttribute("descricao_problema", "");
        request.setAttribute("status", "");
        request.setAttribute("data_fechamento", "");
        request.setAttribute("prioridade", "");
        request.setAttribute("observacoes", "");
        request.setAttribute("valorTotal", "");
        request.setAttribute("garantia_dias", "");
        request.setAttribute("codVeiculo", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }

}
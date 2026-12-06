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
import br.edu.ifsuldeminas.mecanica.modelo.dao.PagamentoDao;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.OrdemServico;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.Pagamento;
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

@WebServlet(WebConstantes.BASE_PATH+"/PagamentoControlador")
public class PagamentoControlador extends HttpServlet{
    String codPagamento="", valor="", forma_pagamento="", dataPagamento="", numero_parcelas="", desconto="", acrescimo="", comprovante="", statusPagamento="", codOrdemServico="", opcao="";
    Pagamento objPagamento= new Pagamento();
    PagamentoDao objPagamentoDao = new PagamentoDao();
    OrdemServico objOrdemServico= new OrdemServico();
    OrdemServicoDao objOrdemServicoDao = new OrdemServicoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }

            codPagamento = request.getParameter("codPagamento");
            valor = request.getParameter("valor");
            forma_pagamento = request.getParameter("forma_pagamento");
            dataPagamento = request.getParameter("dataPagamento");
            numero_parcelas = request.getParameter("numero_parcelas");
            desconto = request.getParameter("desconto");
            acrescimo = request.getParameter("acrescimo");
            comprovante = request.getParameter("comprovante");
            statusPagamento = request.getParameter("statusPagamento");
            codOrdemServico = request.getParameter("codOrdemServico");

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
                    break;
                default:
                    throw new IllegalArgumentException("opcao inválida: "+opcao);
            }
        }catch(NumberFormatException ex){
            response.getWriter().println("Erro: um ou mais parâmetros não são válidos");
        }catch (IllegalArgumentException ex){
            response.getWriter().println("Erro um ou mais parâmetros ausentes");
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objPagamento.setValor(Double.valueOf(valor));
        objPagamento.setForma_pagamento(forma_pagamento);
        objPagamento.setDataPagamento(parseDataOpcional(dataPagamento));
        objPagamento.setNumero_parcelas(parseIntegerOpcional(numero_parcelas));
        objPagamento.setDesconto(parseDoubleOpcional(desconto));
        objPagamento.setAcrescimo(parseDoubleOpcional(acrescimo));
        objPagamento.setComprovante(comprovante);
        objPagamento.setStatusPagamento(statusPagamento);
        objPagamento.getOrdemServico().setCodOrdemServico(Integer.valueOf(codOrdemServico));
        objPagamentoDao.salvar(objPagamento);

        request.setAttribute("mensagem","Pagamento cadastrado com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Pagamento> listaPagamento = objPagamentoDao.buscarTodosPagamentos();
        request.setAttribute("listaPagamento", listaPagamento);

        List<OrdemServico> listaOrdemServico = objOrdemServicoDao.buscarTodasOrdensServico();
        request.setAttribute("listaOrdemServico", listaOrdemServico);

        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroPagamento.jsp");
        dispacher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codPagamento", codPagamento);
        request.setAttribute("valor", valor);
        request.setAttribute("forma_pagamento", forma_pagamento);
        request.setAttribute("dataPagamento", dataPagamento);
        request.setAttribute("numero_parcelas", numero_parcelas);
        request.setAttribute("desconto", desconto);
        request.setAttribute("acrescimo", acrescimo);
        request.setAttribute("comprovante", comprovante);
        request.setAttribute("statusPagamento", statusPagamento);
        request.setAttribute("codOrdemServico", codOrdemServico);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }
        protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objPagamento.setCodPagamento(Integer.valueOf(codPagamento));
        objPagamento.setValor(Double.valueOf(valor));
        objPagamento.setForma_pagamento(forma_pagamento);
        objPagamento.setDataPagamento(parseDataOpcional(dataPagamento));
        objPagamento.setNumero_parcelas(parseIntegerOpcional(numero_parcelas));
        objPagamento.setDesconto(parseDoubleOpcional(desconto));
        objPagamento.setAcrescimo(parseDoubleOpcional(acrescimo));
        objPagamento.setComprovante(comprovante);
        objPagamento.setStatusPagamento(statusPagamento);
        objPagamento.getOrdemServico().setCodOrdemServico(Integer.valueOf(codOrdemServico));
        objPagamentoDao.alterar(objPagamento);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codPagamento", codPagamento);
        request.setAttribute("valor", valor);
        request.setAttribute("forma_pagamento", forma_pagamento);
        request.setAttribute("dataPagamento", dataPagamento);
        request.setAttribute("numero_parcelas", numero_parcelas);
        request.setAttribute("desconto", desconto);
        request.setAttribute("acrescimo", acrescimo);
        request.setAttribute("comprovante", comprovante);
        request.setAttribute("statusPagamento", statusPagamento);
        request.setAttribute("codOrdemServico", codOrdemServico);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objPagamento.setCodPagamento(Integer.valueOf(codPagamento));
        objPagamentoDao.excluir(objPagamento);
        request.setAttribute("mensagem", "Pagamento excluído com sucesso");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codPagamento", "");
        request.setAttribute("valor", "");
        request.setAttribute("forma_pagamento", "");
        request.setAttribute("dataPagamento", "");
        request.setAttribute("numero_parcelas", "");
        request.setAttribute("desconto", "");
        request.setAttribute("acrescimo", "");
        request.setAttribute("comprovante", "");
        request.setAttribute("statusPagamento", "");
        request.setAttribute("codOrdemServico", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }


    private LocalDate parseDataOpcional(String valor) {
        return valor == null || valor.trim().isEmpty() ? null : LocalDate.parse(valor);
    }

    private Integer parseIntegerOpcional(String valor) {
        return valor == null || valor.trim().isEmpty() ? null : Integer.valueOf(valor);
    }

    private Double parseDoubleOpcional(String valor) {
        return valor == null || valor.trim().isEmpty() ? null : Double.valueOf(valor);
    }

}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.controlador;

import br.edu.ifsuldeminas.mecanica.modelo.dao.PecaDao;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.Peca;
import br.edu.ifsuldeminas.mecanica.servico.WebConstantes;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstantes.BASE_PATH + "/PecaControlador")
public class PecaControlador extends HttpServlet {

    String codPeca = "", nomePeca = "", valorPeca = "", quantEstoque = "",
           fabricante = "", garantia = "", validade = "", opcao = "";

    Peca objPeca = new Peca();
    PecaDao objPecaDao = new PecaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            codPeca = request.getParameter("codPeca");
            nomePeca = request.getParameter("nomePeca");
            valorPeca = request.getParameter("valorPeca");
            quantEstoque = request.getParameter("quantEstoque");
            fabricante = request.getParameter("fabricante");
            garantia = request.getParameter("garantia");
            validade = request.getParameter("validade");

            switch (opcao) {
                case "cadastrar":
                    cadastrar(request, response);
                    break;
                case "enviarAlterar":
                    enviarAlterar(request, response);
                    break;
                case "executarAlterar":
                    executarAlterar(request, response);
                    break;
                case "enviarExcluir":
                    enviarExcluir(request, response);
                    break;
                case "executarExcluir":
                    executarExcluir(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção inválida: " + opcao);
            }

        } catch (Exception e) {
            response.getWriter().println("Erro: " + e.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        objPeca.setNomePeca(nomePeca);
        objPeca.setValorPeca(Double.valueOf(valorPeca));
        objPeca.setQuantEstoque(Integer.valueOf(quantEstoque));
        objPeca.setFabricante(fabricante);
        objPeca.setGarantia(garantia);
        objPeca.setValidade(validade);
        objPecaDao.salvar(objPeca);
        request.setAttribute("mensagem", "Peça cadastrada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        List<Peca> listaPeca = objPecaDao.buscarTodasPecas();
        request.setAttribute("listaPeca", listaPeca);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroPeca.jsp");
        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        request.setAttribute("codPeca", codPeca);
        request.setAttribute("nomePeca", nomePeca);
        request.setAttribute("valorPeca", valorPeca);
        request.setAttribute("quantEstoque", quantEstoque);
        request.setAttribute("fabricante", fabricante);
        request.setAttribute("garantia", garantia);
        request.setAttribute("validade", validade);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e salve.");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        objPeca.setCodPeca(Integer.valueOf(codPeca));
        objPeca.setNomePeca(nomePeca);
        objPeca.setValorPeca(Double.valueOf(valorPeca));
        objPeca.setQuantEstoque(Integer.valueOf(quantEstoque));
        objPeca.setFabricante(fabricante);
        objPeca.setGarantia(garantia);
        objPeca.setValidade(validade);
        objPecaDao.alterar(objPeca);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        request.setAttribute("codPeca", codPeca);
        request.setAttribute("nomePeca", nomePeca);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique em salvar para excluir.");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        objPeca.setCodPeca(Integer.valueOf(codPeca));
        objPecaDao.excluir(objPeca);
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        request.setAttribute("codPeca", "0");
        request.setAttribute("nomePeca", "");
        request.setAttribute("valorPeca", "");
        request.setAttribute("quantEstoque", "");
        request.setAttribute("fabricante", "");
        request.setAttribute("garantia", "");
        request.setAttribute("validade", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
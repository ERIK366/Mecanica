/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.controlador;

import br.edu.ifsuldeminas.mecanica.modelo.dao.OficinaDao;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.Oficina;
import br.edu.ifsuldeminas.mecanica.servico.WebConstantes;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 *
 * @author 11197304657
 */
@WebServlet(WebConstantes.BASE_PATH + "/OficinaControlador")
public class OficinaControlador extends HttpServlet {

    String codOficina = "", nomeOficina = "", enderecooficina = "",
            responsavel = "", cnpj = "", telefoneOficina = "",
            emailOficina = "", data_fundacao = "", opcao = "";

    Oficina objOficina = new Oficina();
    OficinaDao objOficinaDao = new OficinaDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            opcao = request.getParameter("opcao");

            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            codOficina = request.getParameter("codOficina");
            nomeOficina = request.getParameter("nomeOficina");
            enderecooficina = request.getParameter("enderecooficina");
            responsavel = request.getParameter("responsavel");
            cnpj = request.getParameter("cnpj");
            telefoneOficina = request.getParameter("telefoneOficina");
            emailOficina = request.getParameter("emailOficina");
            data_fundacao = request.getParameter("data_fundacao");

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

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        objOficina.setNomeOficina(nomeOficina);
        objOficina.setEnderecooficina(enderecooficina);
        objOficina.setResponsavel(responsavel);
        objOficina.setCnpj(cnpj);
        objOficina.setTelefoneOficina(telefoneOficina);
        objOficina.setEmailOficina(emailOficina);
        objOficina.setData_fundacao(data_fundacao);

        objOficinaDao.salvar(objOficina);

        request.setAttribute("mensagem", "Oficina cadastrada com sucesso!");

        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Oficina> listaOficina = objOficinaDao.buscarTodosOficina();

        request.setAttribute("listaOficina", listaOficina);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroOficina.jsp");

        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("codOficina", codOficina);
        request.setAttribute("nomeOficina", nomeOficina);
        request.setAttribute("enderecooficina", enderecooficina);
        request.setAttribute("responsavel", responsavel);
        request.setAttribute("cnpj", cnpj);
        request.setAttribute("telefoneOficina", telefoneOficina);
        request.setAttribute("emailOficina", emailOficina);
        request.setAttribute("data_fundacao", data_fundacao);

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e salve.");

        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        objOficina.setCodOficina(Integer.valueOf(codOficina));
        objOficina.setNomeOficina(nomeOficina);
        objOficina.setEnderecooficina(enderecooficina);
        objOficina.setResponsavel(responsavel);
        objOficina.setCnpj(cnpj);
        objOficina.setTelefoneOficina(telefoneOficina);
        objOficina.setEmailOficina(emailOficina);
        objOficina.setData_fundacao(data_fundacao);
        objOficinaDao.alterar(objOficina);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("codOficina", codOficina);
        request.setAttribute("nomeOficina", nomeOficina);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique em salvar para excluir.");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        objOficina.setCodOficina(Integer.valueOf(codOficina));
        objOficinaDao.excluir(objOficina);
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("codOficina", "0");
        request.setAttribute("nomeOficina", "");
        request.setAttribute("enderecooficina", "");
        request.setAttribute("responsavel", "");
        request.setAttribute("cnpj", "");
        request.setAttribute("telefoneOficina", "");
        request.setAttribute("emailOficina", "");
        request.setAttribute("data_fundacao", "");

        request.setAttribute("opcao", "cadastrar");

        encaminharPagina(request, response);
    }
}
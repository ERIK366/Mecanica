/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.controlador;

import br.edu.ifsuldeminas.mecanica.modelo.dao.ClienteDao;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.Cliente;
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
@WebServlet(WebConstantes.BASE_PATH + "/ClienteControlador")
public class ClienteControlador extends HttpServlet {

    String codCliente = "", nomeCliente = "", cpfCliente = "", telefoneCliente = "",
           data_cadastro = "", enderecoCliente = "", emailCliente = "",
           bairroCliente = "", cidadeCliente = "", uf = "", cep = "", opcao = "";

    Cliente objCliente = new Cliente();
    ClienteDao objClienteDao = new ClienteDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            codCliente = request.getParameter("codCliente");
            nomeCliente = request.getParameter("nomeCliente");
            cpfCliente = request.getParameter("cpfCliente");
            telefoneCliente = request.getParameter("telefoneCliente");
            data_cadastro = request.getParameter("data_cadastro");
            enderecoCliente = request.getParameter("enderecoCliente");
            emailCliente = request.getParameter("emailCliente");
            bairroCliente = request.getParameter("bairroCliente");
            cidadeCliente = request.getParameter("cidadeCliente");
            uf = request.getParameter("uf");
            cep = request.getParameter("cep");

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

        objCliente.setNomeCliente(nomeCliente);
        objCliente.setCpfCliente(cpfCliente);
        objCliente.setTelefoneCliente(telefoneCliente);
        objCliente.setData_cadastro(data_cadastro);
        objCliente.setEnderecoCliente(enderecoCliente);
        objCliente.setEmailCliente(emailCliente);
        objCliente.setBairroCliente(bairroCliente);
        objCliente.setCidadeCliente(cidadeCliente);
        objCliente.setUf(uf);
        objCliente.setCep(cep);
        objClienteDao.salvar(objCliente);
        request.setAttribute("mensagem", "Cliente cadastrado com sucesso!");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Cliente> listaCliente = objClienteDao.buscarTodosCliente();
        request.setAttribute("listaCliente", listaCliente);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroCliente.jsp");
        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        request.setAttribute("codCliente", codCliente);
        request.setAttribute("nomeCliente", nomeCliente);
        request.setAttribute("cpfCliente", cpfCliente);
        request.setAttribute("telefoneCliente", telefoneCliente);
        request.setAttribute("data_cadastro", data_cadastro);
        request.setAttribute("enderecoCliente", enderecoCliente);
        request.setAttribute("emailCliente", emailCliente);
        request.setAttribute("bairroCliente", bairroCliente);
        request.setAttribute("cidadeCliente", cidadeCliente);
        request.setAttribute("uf", uf);
        request.setAttribute("cep", cep);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e salve.");

        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        objCliente.setCodCliente(Integer.valueOf(codCliente));
        objCliente.setNomeCliente(nomeCliente);
        objCliente.setCpfCliente(cpfCliente);
        objCliente.setTelefoneCliente(telefoneCliente);
        objCliente.setData_cadastro(data_cadastro);
        objCliente.setEnderecoCliente(enderecoCliente);
        objCliente.setEmailCliente(emailCliente);
        objCliente.setBairroCliente(bairroCliente);
        objCliente.setCidadeCliente(cidadeCliente);
        objCliente.setUf(uf);
        objCliente.setCep(cep);
        objClienteDao.alterar(objCliente);
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        request.setAttribute("codCliente", codCliente);
        request.setAttribute("nomeCliente", nomeCliente);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique em salvar para excluir.");

        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        objCliente.setCodCliente(Integer.valueOf(codCliente));
        objClienteDao.excluir(objCliente);
        encaminharPagina(request, response);
    }


    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        request.setAttribute("codCliente", "0");
        request.setAttribute("nomeCliente", "");
        request.setAttribute("cpfCliente", "");
        request.setAttribute("telefoneCliente", "");
        request.setAttribute("data_cadastro", "");
        request.setAttribute("enderecoCliente", "");
        request.setAttribute("emailCliente", "");
        request.setAttribute("bairroCliente", "");
        request.setAttribute("cidadeCliente", "");
        request.setAttribute("uf", "");
        request.setAttribute("cep", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);
    }
}
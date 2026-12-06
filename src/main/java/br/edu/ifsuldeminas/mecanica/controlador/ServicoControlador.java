/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.controlador;

import br.edu.ifsuldeminas.mecanica.modelo.dao.ServicoDao;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.Servico;
import br.edu.ifsuldeminas.mecanica.servico.WebConstantes;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(WebConstantes.BASE_PATH + "/ServicoControlador")
public class ServicoControlador extends HttpServlet {


String codServico = "", descricaoServico = "", valorServico = "",
       categoriaServico = "", tempo_estimado = "", opcao = "";

Servico objServico = new Servico();
ServicoDao objServicoDao = new ServicoDao();

@Override
protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {

    try {
        opcao = request.getParameter("opcao");
        if (opcao == null || opcao.isEmpty()) {
            opcao = "cadastrar";
        }

        codServico = request.getParameter("codServico");
        descricaoServico = request.getParameter("descricaoServico");
        valorServico = request.getParameter("valorServico");
        categoriaServico = request.getParameter("categoriaServico");
        tempo_estimado = request.getParameter("tempo_estimado");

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

protected void cadastrar(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {

    objServico.setDescricaoServico(descricaoServico);
    objServico.setValorServico(Double.valueOf(valorServico));
    objServico.setCategoriaServico(categoriaServico);
    objServico.setTempo_estimado(tempo_estimado);
    objServicoDao.salvar(objServico);
    request.setAttribute("mensagem", "Serviço cadastrado com sucesso!");
    encaminharPagina(request, response);
}

protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response)  throws ServletException, IOException {

    List<Servico> listaServico = objServicoDao.buscarTodosServico();
    request.setAttribute("listaServico", listaServico);
    RequestDispatcher dispatcher =
    request.getRequestDispatcher("/CadastroServico.jsp");
    dispatcher.forward(request, response);
}

protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    request.setAttribute("codServico", codServico);
    request.setAttribute("descricaoServico", descricaoServico);
    request.setAttribute("valorServico", valorServico);
    request.setAttribute("categoriaServico", categoriaServico);
    request.setAttribute("tempo_estimado", tempo_estimado);
    request.setAttribute("opcao", "executarAlterar");
    request.setAttribute("mensagem", "Edite os dados e salve.");
    encaminharPagina(request, response);
}

protected void executarAlterar(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {

    objServico.setCodServico(Integer.valueOf(codServico));
    objServico.setDescricaoServico(descricaoServico);
    objServico.setValorServico(Double.valueOf(valorServico));
    objServico.setCategoriaServico(categoriaServico);
    objServico.setTempo_estimado(tempo_estimado);
    objServicoDao.alterar(objServico);
    encaminharPagina(request, response);
}

protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {

    request.setAttribute("codServico", codServico);
    request.setAttribute("descricaoServico", descricaoServico);
    request.setAttribute("opcao", "executarExcluir");
    request.setAttribute("mensagem", "Clique em salvar para excluir.");
    encaminharPagina(request, response);
}

protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    objServico.setCodServico(Integer.valueOf(codServico));
    objServicoDao.excluir(objServico);
    encaminharPagina(request, response);
}

protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    request.setAttribute("codServico", "0");
    request.setAttribute("descricaoServico", "");
    request.setAttribute("valorServico", "");
    request.setAttribute("categoriaServico", "");
    request.setAttribute("tempo_estimado", "");
    request.setAttribute("opcao", "cadastrar");
    encaminharPagina(request, response);
}


}

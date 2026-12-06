/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.controlador;

import br.edu.ifsuldeminas.mecanica.modelo.dao.CargoDao;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.Cargo;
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
@WebServlet(WebConstantes.BASE_PATH + "/CargoControlador")
public class CargoControlador extends HttpServlet {

    String codCargo = "", nomeCargo = "", salario_inicial = "",
            descricaoCargo = "", opcao = "";

    Cargo objCargo = new Cargo();
    CargoDao objCargoDao = new CargoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            opcao = request.getParameter("opcao");

            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            codCargo = request.getParameter("codCargo");
            nomeCargo = request.getParameter("nomeCargo");
            salario_inicial = request.getParameter("salario_inicial");
            descricaoCargo = request.getParameter("descricaoCargo");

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

        objCargo.setNomeCargo(nomeCargo);
        objCargo.setSalario_inicial(Double.valueOf(salario_inicial));
        objCargo.setDescricaoCargo(descricaoCargo);

        objCargoDao.salvar(objCargo);

        request.setAttribute("mensagem", "Cargo cadastrado com sucesso!");

        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Cargo> listaCargo = objCargoDao.buscarTodosCargo();

        request.setAttribute("listaCargo", listaCargo);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroCargo.jsp");

        dispatcher.forward(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("codCargo", codCargo);
        request.setAttribute("nomeCargo", nomeCargo);
        request.setAttribute("salario_inicial", salario_inicial);
        request.setAttribute("descricaoCargo", descricaoCargo);

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e salve.");

        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        objCargo.setCodCargo(Integer.valueOf(codCargo));
        objCargo.setNomeCargo(nomeCargo);
        objCargo.setSalario_inicial(Double.valueOf(salario_inicial));
        objCargo.setDescricaoCargo(descricaoCargo);

        objCargoDao.alterar(objCargo);

        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("codCargo", codCargo);
        request.setAttribute("nomeCargo", nomeCargo);

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique em salvar para excluir.");

        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        objCargo.setCodCargo(Integer.valueOf(codCargo));

        objCargoDao.excluir(objCargo);

        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("codCargo", "0");
        request.setAttribute("nomeCargo", "");
        request.setAttribute("salario_inicial", "");
        request.setAttribute("descricaoCargo", "");

        request.setAttribute("opcao", "cadastrar");

        encaminharPagina(request, response);
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifsuldeminas.mecanica.controlador;

/**
 *
 * @author erik1
 */

import br.edu.ifsuldeminas.mecanica.modelo.dao.CargoDao;
import br.edu.ifsuldeminas.mecanica.modelo.dao.FuncionarioDao;
import br.edu.ifsuldeminas.mecanica.modelo.dao.OficinaDao;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.Cargo;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.Funcionario;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.Oficina;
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

@WebServlet(WebConstantes.BASE_PATH+"/FuncionarioControlador")
public class FuncionarioControlador extends HttpServlet{
    String codFuncionario="", nomeFuncionario="", cpfFuncionario="", data_Contratacao="", telefone="", emailFuncionario="", bairroFuncionario="", cidade="", enderecoFuncionario="", data_Demissao="", salario_Atual="", oficina_codOficina="", cargo_codCargo="", opcao="";
    Funcionario objFuncionario= new Funcionario();
    FuncionarioDao objFuncionarioDao = new FuncionarioDao();
    Oficina objOficina= new Oficina();
    OficinaDao objOficinaDao = new OficinaDao();
    Cargo objCargo= new Cargo();
    CargoDao objCargoDao = new CargoDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            opcao = request.getParameter("opcao");
            if(opcao==null||opcao.isEmpty()){
                opcao="cadastrar";
            }

            codFuncionario = request.getParameter("codFuncionario");
            nomeFuncionario = request.getParameter("nomeFuncionario");
            cpfFuncionario = request.getParameter("cpfFuncionario");
            data_Contratacao = request.getParameter("data_Contratacao");
            telefone = request.getParameter("telefone");
            emailFuncionario = request.getParameter("emailFuncionario");
            bairroFuncionario = request.getParameter("bairroFuncionario");
            cidade = request.getParameter("cidade");
            enderecoFuncionario = request.getParameter("enderecoFuncionario");
            data_Demissao = request.getParameter("data_Demissao");
            salario_Atual = request.getParameter("salario_Atual");
            oficina_codOficina = request.getParameter("oficina_codOficina");
            cargo_codCargo = request.getParameter("cargo_codCargo");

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
        objFuncionario.setNomeFuncionario(nomeFuncionario);
        objFuncionario.setCpfFuncionario(cpfFuncionario);
        objFuncionario.setData_Contratacao(LocalDate.parse(data_Contratacao));
        objFuncionario.setTelefone(telefone);
        objFuncionario.setEmailFuncionario(emailFuncionario);
        objFuncionario.setBairroFuncionario(bairroFuncionario);
        objFuncionario.setCidade(cidade);
        objFuncionario.setEnderecoFuncionario(enderecoFuncionario);
        objFuncionario.setData_Demissao(parseDataOpcional(data_Demissao));
        objFuncionario.setSalario_Atual(parseDoubleOpcional(salario_Atual));
        objFuncionario.getOficina().setCodOficina(Integer.valueOf(oficina_codOficina));
        objFuncionario.getCargo().setCodCargo(Integer.valueOf(cargo_codCargo));
        objFuncionarioDao.salvar(objFuncionario);
        request.setAttribute("mensagem","Funcionário cadastrado com sucesso");
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        List<Funcionario> listaFuncionario = objFuncionarioDao.buscarTodosFuncionarios();
        request.setAttribute("listaFuncionario", listaFuncionario);

        List<Oficina> listaOficina = objOficinaDao.buscarTodosOficina();
        request.setAttribute("listaOficina", listaOficina);

        List<Cargo> listaCargo = objCargoDao.buscarTodosCargo();
        request.setAttribute("listaCargo", listaCargo);

        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroFuncionario.jsp");
        dispacher.forward(request, response);
    }
        protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codFuncionario", codFuncionario);
        request.setAttribute("nomeFuncionario", nomeFuncionario);
        request.setAttribute("cpfFuncionario", cpfFuncionario);
        request.setAttribute("data_Contratacao", data_Contratacao);
        request.setAttribute("telefone", telefone);
        request.setAttribute("emailFuncionario", emailFuncionario);
        request.setAttribute("bairroFuncionario", bairroFuncionario);
        request.setAttribute("cidade", cidade);
        request.setAttribute("enderecoFuncionario", enderecoFuncionario);
        request.setAttribute("data_Demissao", data_Demissao);
        request.setAttribute("salario_Atual", salario_Atual);
        request.setAttribute("oficina_codOficina", oficina_codOficina);
        request.setAttribute("cargo_codCargo", cargo_codCargo);
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("mensagem", "Edite os dados e clique o botão salvar");
        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objFuncionario.setCodFuncionario(Integer.valueOf(codFuncionario));
        objFuncionario.setNomeFuncionario(nomeFuncionario);
        objFuncionario.setCpfFuncionario(cpfFuncionario);
        objFuncionario.setData_Contratacao(LocalDate.parse(data_Contratacao));
        objFuncionario.setTelefone(telefone);
        objFuncionario.setEmailFuncionario(emailFuncionario);
        objFuncionario.setBairroFuncionario(bairroFuncionario);
        objFuncionario.setCidade(cidade);
        objFuncionario.setEnderecoFuncionario(enderecoFuncionario);
        objFuncionario.setData_Demissao(parseDataOpcional(data_Demissao));
        objFuncionario.setSalario_Atual(parseDoubleOpcional(salario_Atual));
        objFuncionario.getOficina().setCodOficina(Integer.valueOf(oficina_codOficina));
        objFuncionario.getCargo().setCodCargo(Integer.valueOf(cargo_codCargo));
        objFuncionarioDao.alterar(objFuncionario);
        encaminharPagina(request, response);

    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.setAttribute("codFuncionario", codFuncionario);
        request.setAttribute("nomeFuncionario", nomeFuncionario);
        request.setAttribute("cpfFuncionario", cpfFuncionario);
        request.setAttribute("data_Contratacao", data_Contratacao);
        request.setAttribute("telefone", telefone);
        request.setAttribute("emailFuncionario", emailFuncionario);
        request.setAttribute("bairroFuncionario", bairroFuncionario);
        request.setAttribute("cidade", cidade);
        request.setAttribute("enderecoFuncionario", enderecoFuncionario);
        request.setAttribute("data_Demissao", data_Demissao);
        request.setAttribute("salario_Atual", salario_Atual);
        request.setAttribute("oficina_codOficina", oficina_codOficina);
        request.setAttribute("cargo_codCargo", cargo_codCargo);
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        objFuncionario.setCodFuncionario(Integer.valueOf(codFuncionario));
        objFuncionarioDao.excluir(objFuncionario);
        request.setAttribute("mensagem", "Funcionário excluído com sucesso");
        encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("codFuncionario", "");
        request.setAttribute("nomeFuncionario", "");
        request.setAttribute("cpfFuncionario", "");
        request.setAttribute("data_Contratacao", "");
        request.setAttribute("telefone", "");
        request.setAttribute("emailFuncionario", "");
        request.setAttribute("bairroFuncionario", "");
        request.setAttribute("cidade", "");
        request.setAttribute("enderecoFuncionario", "");
        request.setAttribute("data_Demissao", "");
        request.setAttribute("salario_Atual", "");
        request.setAttribute("oficina_codOficina", "");
        request.setAttribute("cargo_codCargo", "");
        request.setAttribute("opcao", "cadastrar");
        encaminharPagina(request, response);

    }


    private LocalDate parseDataOpcional(String valor) {
        return valor == null || valor.trim().isEmpty() ? null : LocalDate.parse(valor);
    }

    private Double parseDoubleOpcional(String valor) {
        return valor == null || valor.trim().isEmpty() ? null : Double.valueOf(valor);
    }

}

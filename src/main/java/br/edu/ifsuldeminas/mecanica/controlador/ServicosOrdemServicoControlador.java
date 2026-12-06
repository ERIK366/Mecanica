package br.edu.ifsuldeminas.mecanica.controlador;

import br.edu.ifsuldeminas.mecanica.modelo.dao.OrdemServicoDao;
import br.edu.ifsuldeminas.mecanica.modelo.dao.ServicoDao;
import br.edu.ifsuldeminas.mecanica.modelo.dao.ServicosOrdemServicoDao;
import br.edu.ifsuldeminas.mecanica.modelo.dao.VeiculoDao;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.OrdemServico;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.Servico;
import br.edu.ifsuldeminas.mecanica.modelo.entidade.ServicosOrdemServico;
import br.edu.ifsuldeminas.mecanica.servico.WebConstantes;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@WebServlet(WebConstantes.BASE_PATH + "/ServicosOrdemServicoControlador")
public class ServicosOrdemServicoControlador extends HttpServlet {

    String codOrdemServico = "", data = "", codVeiculo = "", opcao = "",
           codServico = "", index = "", quant = "";

    OrdemServico objOrdemServico = new OrdemServico();
    OrdemServicoDao objOrdemServicoDao = new OrdemServicoDao();
    VeiculoDao objVeiculoDao = new VeiculoDao();
    ServicoDao objServicoDao = new ServicoDao();
    ServicosOrdemServicoDao objItemDao = new ServicosOrdemServicoDao();

    private boolean estaEditando() {
        return codOrdemServico != null && !codOrdemServico.isEmpty() && !codOrdemServico.equals("0");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }
            codOrdemServico = request.getParameter("codOrdemServico");
            data = request.getParameter("data");
            codVeiculo = request.getParameter("codVeiculo");
            codServico = request.getParameter("codServico");
            index = request.getParameter("index");
            quant = request.getParameter("quant");

            if (codOrdemServico == null) codOrdemServico = "";
            if (codVeiculo == null) codVeiculo = "";
            if (data == null) data = "";
            if (quant == null || quant.isEmpty()) quant = "1";

            switch (opcao) {
                case "iniciarVenda":
                    iniciarVenda(request, response);
                    break;
                case "cadastrar":
                    finalizarOrdemServico(request, response);
                    break;
                case "adicionarServico":
                    adicionarServico(request, response);
                    break;
                case "removerServico":
                    removerServico(request, response);
                    break;
                case "cancelar":
                    cancelar(request, response);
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
                default:
                    encaminharPagina(request, response);
            }
        } catch (Exception ex) {
            request.setAttribute("mensagem", "Erro: " + ex.getMessage());
            encaminharPagina(request, response);
        }
    }

    // ETAPA 1: Valida o veículo e a data e libera a Etapa 2
    protected void iniciarVenda(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (codVeiculo == null || codVeiculo.isEmpty() || codVeiculo.equals("0")) {
            request.setAttribute("mensagem", "Selecione um veículo válido para iniciar a venda.");
            encaminharPagina(request, response);
            return;
        }

        if (data == null || data.isEmpty()) {
            request.setAttribute("mensagem", "Informe a data da venda.");
            encaminharPagina(request, response);
            return;
        }

        HttpSession session = request.getSession();
        session.setAttribute("vendaIniciada", "true");
        request.setAttribute("mensagem", "Veículo e data confirmados. Adicione os serviços desejados.");
        encaminharPagina(request, response);
    }

    protected void finalizarOrdemServico(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        List<ServicosOrdemServico> carrinho = (List<ServicosOrdemServico>) session.getAttribute("carrinhoServicos");

        if (carrinho == null || carrinho.isEmpty()) {
            request.setAttribute("mensagem", "Selecione ao menos um serviço para finalizar a venda");
            encaminharPagina(request, response);
            return;
        }

        double total = 0.0;
        for (ServicosOrdemServico item : carrinho) {
            total += item.getSubtotal();
        }

        objOrdemServico.setData_abertura(LocalDate.parse(data));
        objOrdemServico.setDescricao_problema("Serviços solicitados no caixa");
        objOrdemServico.setStatus("Aberta");
        objOrdemServico.setData_fechamento(null);
        objOrdemServico.setPrioridade("Normal");
        objOrdemServico.setObservacoes("");
        objOrdemServico.setValorTotal(total);
        objOrdemServico.setGarantia_dias(null);
        objOrdemServico.getVeiculo().setCodVeiculo(Integer.valueOf(codVeiculo));

        objOrdemServicoDao.salvar(objOrdemServico);
        int codGerado = objOrdemServicoDao.getUltimoId();

        for (ServicosOrdemServico item : carrinho) {
            item.getOrdemServico().setCodOrdemServico(codGerado);
            item.setData(LocalDate.parse(data));
            objItemDao.salvar(item);
        }

        session.setAttribute("carrinhoServicos", new ArrayList<ServicosOrdemServico>());
        session.removeAttribute("vendaIniciada");
        request.setAttribute("mensagem", "Ordem de Serviço finalizada com sucesso!");
        codOrdemServico = "";
        codVeiculo = "";
        data = "";
        encaminharPagina(request, response);
    }

    protected void adicionarServico(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        List<ServicosOrdemServico> carrinho = (List<ServicosOrdemServico>) session.getAttribute("carrinhoServicos");
        if (carrinho == null) carrinho = new ArrayList<>();

        if (codServico != null && !codServico.isEmpty()) {
            Servico s = objServicoDao.buscarServicoPorId(Integer.parseInt(codServico));
            if (s != null) {
                int quantidadeAdicionada;
                try {
                    quantidadeAdicionada = Integer.parseInt(quant);
                    if (quantidadeAdicionada <= 0) quantidadeAdicionada = 1;
                } catch (NumberFormatException e) {
                    quantidadeAdicionada = 1;
                }

                boolean encontrou = false;
                for (ServicosOrdemServico item : carrinho) {
                    if (item.getServico().getCodServico().equals(s.getCodServico())) {
                        item.setQuantidade(item.getQuantidade() + quantidadeAdicionada);
                        encontrou = true;
                        break;
                    }
                }

                if (!encontrou) {
                    ServicosOrdemServico novoItem = new ServicosOrdemServico();
                    novoItem.setServico(s);
                    novoItem.setQuantidade(quantidadeAdicionada);
                    novoItem.setValor(s.getValorServico());
                    novoItem.setData(data != null && !data.isEmpty() ? LocalDate.parse(data) : LocalDate.now());
                    carrinho.add(novoItem);
                }

                request.setAttribute("mensagem", "Serviço adicionado com sucesso");
            }
        }

        session.setAttribute("carrinhoServicos", carrinho);

        if (estaEditando()) {
            request.setAttribute("opcao", "executarAlterar");
        }
        encaminharPagina(request, response);
    }

    protected void removerServico(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        List<ServicosOrdemServico> carrinho = (List<ServicosOrdemServico>) session.getAttribute("carrinhoServicos");

        if (carrinho != null && index != null && !index.isEmpty()) {
            int idx = Integer.parseInt(index);
            if (idx >= 0 && idx < carrinho.size()) {
                carrinho.remove(idx);
                request.setAttribute("mensagem", "Serviço removido com sucesso");
            }
        }

        session.setAttribute("carrinhoServicos", carrinho);

        if (estaEditando()) {
            request.setAttribute("opcao", "executarAlterar");
        }
        encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("listaOrdemServico", objOrdemServicoDao.buscarTodasOrdensServico());
        request.setAttribute("listaVeiculo", objVeiculoDao.buscarTodosVeiculos());
        request.setAttribute("listaServico", objServicoDao.buscarTodosServico());

        HttpSession session = request.getSession();
        if (session.getAttribute("carrinhoServicos") == null) {
            session.setAttribute("carrinhoServicos", new ArrayList<ServicosOrdemServico>());
        }

        request.setAttribute("codOrdemServico", codOrdemServico);
        request.setAttribute("data", data);
        request.setAttribute("codVeiculo", codVeiculo);

        if (request.getAttribute("opcao") == null) {
            request.setAttribute("opcao", "cadastrar");
        }

        RequestDispatcher dispacher = request.getRequestDispatcher("/CadastroServicosOrdemServico.jsp");
        dispacher.forward(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        codOrdemServico = ""; data = ""; codVeiculo = "";
        HttpSession session = request.getSession();
        session.setAttribute("carrinhoServicos", new ArrayList<ServicosOrdemServico>());
        session.removeAttribute("vendaIniciada");
        request.setAttribute("mensagem", "Venda cancelada com sucesso!");
        encaminharPagina(request, response);
    }

    protected void enviarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        List<ServicosOrdemServico> itensExistentes = objItemDao.buscarPorOrdemServico(Integer.valueOf(codOrdemServico));
        HttpSession session = request.getSession();
        session.setAttribute("carrinhoServicos", itensExistentes);
        session.setAttribute("vendaIniciada", "true");

        encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        List<ServicosOrdemServico> carrinho = (List<ServicosOrdemServico>) session.getAttribute("carrinhoServicos");
        int cod = Integer.valueOf(codOrdemServico);
        double total = 0.0;
        if (carrinho != null) {
            for (ServicosOrdemServico item : carrinho) {
                total += item.getSubtotal();
            }
        }

        OrdemServico osExistente = objOrdemServicoDao.buscarOrdemServicoPorId(cod);
        if (osExistente == null) {
            osExistente = new OrdemServico();
        }
        osExistente.setCodOrdemServico(cod);
        osExistente.setData_abertura(LocalDate.parse(data));
        osExistente.setValorTotal(total);
        osExistente.getVeiculo().setCodVeiculo(Integer.valueOf(codVeiculo));
        objOrdemServicoDao.alterar(osExistente);

        objItemDao.excluirPorOrdemServico(cod);
        if (carrinho != null) {
            for (ServicosOrdemServico item : carrinho) {
                item.getOrdemServico().setCodOrdemServico(cod);
                objItemDao.salvar(item);
            }
        }

        session.setAttribute("carrinhoServicos", new ArrayList<ServicosOrdemServico>());
        session.removeAttribute("vendaIniciada");
        request.setAttribute("mensagem", "Ordem de Serviço alterada com sucesso");
        codOrdemServico = ""; data = ""; codVeiculo = "";
        encaminharPagina(request, response);
    }

    protected void enviarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("mensagem", "Confirme a exclusão da OS #" + codOrdemServico + " clicando em Confirmar Exclusão");

        List<ServicosOrdemServico> itensExistentes = objItemDao.buscarPorOrdemServico(Integer.valueOf(codOrdemServico));
        HttpSession session = request.getSession();
        session.setAttribute("carrinhoServicos", itensExistentes);
        session.setAttribute("vendaIniciada", "true");

        encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int cod = Integer.parseInt(codOrdemServico);
        objItemDao.excluirPorOrdemServico(cod);
        objOrdemServico.setCodOrdemServico(cod);
        objOrdemServicoDao.excluir(objOrdemServico);
        
        HttpSession session = request.getSession();
        session.setAttribute("carrinhoServicos", new ArrayList<ServicosOrdemServico>());
        session.removeAttribute("vendaIniciada");
        
        request.setAttribute("mensagem", "Ordem de Serviço excluída com sucesso");
        codOrdemServico = ""; data = ""; codVeiculo = "";
        encaminharPagina(request, response);
    }
}
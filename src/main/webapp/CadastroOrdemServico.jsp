<%--
    Document   : CadastroOrdemServico
    Created on : 01 de jul de 2026
    Author     : erik1
--%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo2.css"/>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo3.css"/>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Ordem de Serviço</title>
    </head>
    <%@include file="menu.jsp" %>
    <body>
        <h1>Ordem de Serviço</h1>
        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/OrdemServicoControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codOrdemServico" value="${codOrdemServico}"/>
            <p><label>Data de abertura:</label><input type="date" name="data_abertura" value="${data_abertura}"></p>
            <p><label>Descrição do problema:</label><input type="text" name="descricao_problema" value="${descricao_problema}" size="60"></p>
            <p><label>Status:</label><input type="text" name="status" value="${status}"></p>
            <p><label>Data de fechamento:</label><input type="date" name="data_fechamento" value="${data_fechamento}"></p>
            <p><label>Prioridade:</label><input type="text" name="prioridade" value="${prioridade}"></p>
            <p><label>Observações:</label><input type="text" name="observacoes" value="${observacoes}" size="60"></p>
            <p><label>Valor Total:</label><input type="number" step="0.01" name="valorTotal" value="${valorTotal}"></p>
            <p><label>Garantia:</label><input type="date" name="garantia_dias" value="${garantia_dias}"></p>
            <p><label>Veículo:</label>
                <select name="codVeiculo">
                    <c:forEach var="veiculo" items="${listaVeiculo}">
                        <c:choose>
                            <c:when test="${veiculo.codVeiculo eq codVeiculo}">
                                <option selected value="${veiculo.codVeiculo}">${veiculo.marca} ${veiculo.modelo}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${veiculo.codVeiculo}">${veiculo.marca} ${veiculo.modelo}</option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>
            <input type="submit" value="Salvar" style="float:left; margin-right: 3px;"/>
        </form>
        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/OrdemServicoControlador">
            <input type="hidden" name="opcao" value="cancelar">
            <input type="submit" value="Cancelar">
        </form>
        <h2>${mensagem}</h2>
        <table border="1">
            <c:if test="${not empty listaOrdemServico}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>DATA ABERTURA</th>
                    <th>DESCRIÇÃO</th>
                    <th>STATUS</th>
                    <th>DATA FECHAMENTO</th>
                    <th>PRIORIDADE</th>
                    <th>OBSERVAÇÕES</th>
                    <th>VALOR TOTAL</th>
                    <th>GARANTIA</th>
                    <th>VEÍCULO</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>
            <c:forEach var="ordemServico" items="${listaOrdemServico}">
                <tr>
                    <td>${ordemServico.codOrdemServico}</td>
                    <td>${ordemServico.dataAberturaFormatada}</td>
                    <td>${ordemServico.descricao_problema}</td>
                    <td>${ordemServico.status}</td>
                    <td>${ordemServico.dataFechamentoFormatada}</td>
                    <td>${ordemServico.prioridade}</td>
                    <td>${ordemServico.observacoes}</td>
                    <td>${ordemServico.valorTotal}</td>
                    <td>${ordemServico.garantiaFormatada}</td>
                    <td>${ordemServico.veiculo.marca}</td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/OrdemServicoControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="codOrdemServico" value="${ordemServico.codOrdemServico}"/>
                            <input type="hidden" name="data_abertura" value="${ordemServico.data_abertura}"/>
                            <input type="hidden" name="descricao_problema" value="${ordemServico.descricao_problema}"/>
                            <input type="hidden" name="status" value="${ordemServico.status}"/>
                            <input type="hidden" name="data_fechamento" value="${ordemServico.data_fechamento}"/>
                            <input type="hidden" name="prioridade" value="${ordemServico.prioridade}"/>
                            <input type="hidden" name="observacoes" value="${ordemServico.observacoes}"/>
                            <input type="hidden" name="valorTotal" value="${ordemServico.valorTotal}"/>
                            <input type="hidden" name="garantia_dias" value="${ordemServico.garantia_dias}"/>
                            <input type="hidden" name="codVeiculo" value="${ordemServico.veiculo.codVeiculo}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/OrdemServicoControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="codOrdemServico" value="${ordemServico.codOrdemServico}"/>
                            <input type="hidden" name="data_abertura" value="${ordemServico.data_abertura}"/>
                            <input type="hidden" name="descricao_problema" value="${ordemServico.descricao_problema}"/>
                            <input type="hidden" name="status" value="${ordemServico.status}"/>
                            <input type="hidden" name="data_fechamento" value="${ordemServico.data_fechamento}"/>
                            <input type="hidden" name="prioridade" value="${ordemServico.prioridade}"/>
                            <input type="hidden" name="observacoes" value="${ordemServico.observacoes}"/>
                            <input type="hidden" name="valorTotal" value="${ordemServico.valorTotal}"/>
                            <input type="hidden" name="garantia_dias" value="${ordemServico.garantia_dias}"/>
                            <input type="hidden" name="codVeiculo" value="${ordemServico.veiculo.codVeiculo}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
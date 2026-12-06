<%-- 
    Document   : CadastroAgendamento7
    Created on : 2 de jul. de 2026, 12:24:01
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
        <title>Cadastro de Agendamento</title>
    </head>

    <%@include file="menu.jsp" %>

    <body>
        <h1>Agendamento</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/AgendamentoControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codAgendamento" value="${codAgendamento}"/>

            <p><label>Data:</label><input type="date" name="dataAgendamento" value="${dataAgendamento}"></p>
            <p><label>Hora:</label><input type="time" name="horaAgendamento" value="${horaAgendamento}"></p>
            <p><label>Status:</label><input type="text" name="status" value="${status}"></p>
            <p><label>Observações:</label><input type="text" name="observacoesAgendamento" value="${observacoesAgendamento}" size="50"></p>

            <p><label>Veículo</label>
                <select name="veiculo_codVeiculo">
                    <c:forEach var="Veiculo" items="${listaVeiculo}">
                        <c:choose>
                            <c:when test="${Veiculo.codVeiculo eq veiculo_codVeiculo}">
                                <option selected value="${Veiculo.codVeiculo}">${Veiculo.modelo}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${Veiculo.codVeiculo}">${Veiculo.modelo}</option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>

            <input type="submit" value="Salvar" style="float:left; margin-right:3px"/>
        </form>

        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/AgendamentoControlador">
            <input type="hidden" name="opcao" value="cancelar">
            <input type="submit" value="Cancelar">
        </form>

        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaAgendamento}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>DATA</th>
                    <th>HORA</th>
                    <th>STATUS</th>
                    <th>OBSERVAÇÕES</th>
                    <th>VEÍCULO</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>

            <c:forEach var="Agendamento" items="${listaAgendamento}">
                <tr>
                    <td>${Agendamento.codAgendamento}</td>
                    <td>${Agendamento.dataAgendamentoFormatada}</td>
                    <td>${Agendamento.horaAgendamento}</td>
                    <td>${Agendamento.status}</td>
                    <td>${Agendamento.observacoesAgendamento}</td>
                    <td>${Agendamento.veiculo.modelo}</td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/AgendamentoControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>

                            <input type="hidden" name="codAgendamento" value="${Agendamento.codAgendamento}"/>
                            <input type="hidden" name="dataAgendamento" value="${Agendamento.dataAgendamento}"/>
                            <input type="hidden" name="horaAgendamento" value="${Agendamento.horaAgendamento}"/>
                            <input type="hidden" name="status" value="${Agendamento.status}"/>
                            <input type="hidden" name="observacoesAgendamento" value="${Agendamento.observacoesAgendamento}"/>
                            <input type="hidden" name="veiculo_codVeiculo" value="${Agendamento.veiculo.codVeiculo}"/>

                            <button type="submit">Alterar</button>
                        </form>
                    </td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/AgendamentoControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>

                            <input type="hidden" name="codAgendamento" value="${Agendamento.codAgendamento}"/>
                            <input type="hidden" name="dataAgendamento" value="${Agendamento.dataAgendamento}"/>
                            <input type="hidden" name="horaAgendamento" value="${Agendamento.horaAgendamento}"/>
                            <input type="hidden" name="status" value="${Agendamento.status}"/>
                            <input type="hidden" name="observacoesAgendamento" value="${Agendamento.observacoesAgendamento}"/>
                            <input type="hidden" name="veiculo_codVeiculo" value="${Agendamento.veiculo.codVeiculo}"/>

                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>

    </body>
</html>
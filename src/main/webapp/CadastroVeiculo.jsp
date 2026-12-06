<%-- 
    Document   : CadastroVeiculo
    Created on : 01 de jul de 2026
    Author     : Erik


--%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo2.css"/>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo3.css"/>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
    <title>Cadastro de Veiculo</title>
</head>

<%@include file="menu.jsp" %>

<body>
    <h1>Veiculo</h1>

    <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/VeiculoControlador">
        <input type="hidden" name="opcao" value="${opcao}"/>
        <input type="hidden" name="codVeiculo" value="${codVeiculo}"/>

        <p><label>Marca:</label><input type="text" name="marca" value="${marca}" size="40"></p>
        <p><label>Modelo:</label><input type="text" name="modelo" value="${modelo}" size="40"></p>
        <p><label>Tipo do Veículo:</label><input type="text" name="tipoDoVeiculo" value="${tipoDoVeiculo}" size="40"></p>
        <p><label>Cor:</label><input type="text" name="cor" value="${cor}" size="40"></p>
        <p><label>Chassi:</label><input type="text" name="chassi" value="${chassi}" size="40"></p>
        <p><label>Combustível:</label><input type="text" name="combustivel" value="${combustivel}" size="40"></p>
        <p><label>Ano:</label><input type="date" name="ano" value="${ano}"></p>
        <p><label>Data da Última Revisão:</label><input type="date" name="data_ultima_revisao" value="${data_ultima_revisao}"></p>

        <p><label>Cliente:</label>
            <select name="cliente_codCliente">
                <c:forEach var="cliente" items="${listaCliente}">
                    <c:choose>
                        <c:when test="${cliente.codCliente eq cliente_codCliente}">
                            <option selected value="${cliente.codCliente}">${cliente.nomeCliente}</option>
                        </c:when>
                        <c:otherwise>
                            <option value="${cliente.codCliente}">${cliente.nomeCliente}</option>
                        </c:otherwise>
                    </c:choose>
                </c:forEach>
            </select>
        </p>

        <input type="submit" value="Salvar" style="float:left; margin-right: 3px;"/>
    </form>

    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/VeiculoControlador">
        <input type="hidden" name="opcao" value="cancelar">
        <input type="submit" value="Cancelar">
    </form>

    <h2>${mensagem}</h2>

    <table border="1">
        <c:if test="${not empty listaVeiculo}">
            <tr>
                <th>CÓDIGO</th>
                <th>MARCA</th>
                <th>MODELO</th>
                <th>TIPO</th>
                <th>COR</th>
                <th>CHASSI</th>
                <th>COMBUSTÍVEL</th>
                <th>ANO</th>
                <th>ÚLTIMA REVISÃO</th>
                <th>CLIENTE</th>
                <th>ALTERAR</th>
                <th>EXCLUIR</th>
            </tr>
        </c:if>

        <c:forEach var="veiculo" items="${listaVeiculo}">
            <tr>
                <td>${veiculo.codVeiculo}</td>
                <td>${veiculo.marca}</td>
                <td>${veiculo.modelo}</td>
                <td>${veiculo.tipoDoVeiculo}</td>
                <td>${veiculo.cor}</td>
                <td>${veiculo.chassi}</td>
                <td>${veiculo.combustivel}</td>
                <td>${veiculo.anoFormatado}</td>
                <td>${veiculo.revisaoFormatado}</td>
                <td>${veiculo.cliente.nomeCliente}</td>
                        <td>
                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/VeiculoControlador">
                        <input type="hidden" name="opcao" value="enviarAlterar"/>

                        <input type="hidden" name="codVeiculo" value="${veiculo.codVeiculo}"/>
                        <input type="hidden" name="marca" value="${veiculo.marca}"/>
                        <input type="hidden" name="modelo" value="${veiculo.modelo}"/>
                        <input type="hidden" name="tipoDoVeiculo" value="${veiculo.tipoDoVeiculo}"/>
                        <input type="hidden" name="cor" value="${veiculo.cor}"/>
                        <input type="hidden" name="chassi" value="${veiculo.chassi}"/>
                        <input type="hidden" name="combustivel" value="${veiculo.combustivel}"/>
                        <input type="hidden" name="ano" value="${veiculo.ano}"/>
                        <input type="hidden" name="data_ultima_revisao" value="${veiculo.data_ultima_revisao}"/>
                        <input type="hidden" name="cliente_codCliente" value="${veiculo.cliente.codCliente}"/>
                        <button type="submit">Alterar</button>
                    </form>
                </td>

                <td>
                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/VeiculoControlador">
                        <input type="hidden" name="opcao" value="enviarExcluir"/>
                        <input type="hidden" name="codVeiculo" value="${veiculo.codVeiculo}"/>
                        <input type="hidden" name="marca" value="${veiculo.marca}"/>
                        <input type="hidden" name="modelo" value="${veiculo.modelo}"/>
                        <input type="hidden" name="tipoDoVeiculo" value="${veiculo.tipoDoVeiculo}"/>
                        <input type="hidden" name="cor" value="${veiculo.cor}"/>
                        <input type="hidden" name="chassi" value="${veiculo.chassi}"/>
                        <input type="hidden" name="combustivel" value="${veiculo.combustivel}"/>
                        <input type="hidden" name="ano" value="${veiculo.ano}"/>
                        <input type="hidden" name="data_ultima_revisao" value="${veiculo.data_ultima_revisao}"/>
                        <input type="hidden" name="cliente_codCliente" value="${veiculo.cliente.codCliente}"/>

                        <button type="submit">Excluir</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

</body>
</html>
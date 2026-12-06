<%--
    Document   : CadastroPagamento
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
        <title>Cadastro de Pagamento</title>
    </head>

    <%@include file="menu.jsp" %>

    <body>
        <h1>Pagamento</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/PagamentoControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codPagamento" value="${codPagamento}"/>

            <p><label>Valor:</label><input type="number" step="0.01" name="valor" value="${valor}"></p>
            <p><label>Forma de Pagamento:</label><input type="text" name="forma_pagamento" value="${forma_pagamento}"></p>
            <p><label>Data do Pagamento:</label><input type="date" name="dataPagamento" value="${dataPagamento}"></p>
            <p><label>Número de Parcelas:</label><input type="number" name="numero_parcelas" value="${numero_parcelas}"></p>
            <p><label>Desconto:</label><input type="number" step="0.01" name="desconto" value="${desconto}"></p>
            <p><label>Acréscimo:</label><input type="number" step="0.01" name="acrescimo" value="${acrescimo}"></p>
            <p><label>Comprovante:</label><input type="text" name="comprovante" value="${comprovante}" size="60"></p>
            <p><label>Status:</label><input type="text" name="statusPagamento" value="${statusPagamento}"></p>

            <p><label>Ordem de Serviço:</label>
                <select name="codOrdemServico">
                    <c:forEach var="ordemServico" items="${listaOrdemServico}">
                        <c:choose>
                            <c:when test="${ordemServico.codOrdemServico eq codOrdemServico}">
                                <option selected value="${ordemServico.codOrdemServico}">
                                    ${ordemServico.codOrdemServico}
                                </option>
                            </c:when>
                            <c:otherwise>
                                <option value="${ordemServico.codOrdemServico}">
                                    ${ordemServico.codOrdemServico}
                                </option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>

            <input type="submit" value="Salvar" style="float:left; margin-right:3px"/>
        </form>

        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/PagamentoControlador">
            <input type="hidden" name="opcao" value="cancelar">
            <input type="submit" value="Cancelar">
        </form>

        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaPagamento}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>VALOR</th>
                    <th>FORMA PAGAMENTO</th>
                    <th>DATA PAGAMENTO</th>
                    <th>PARCELAS</th>
                    <th>DESCONTO</th>
                    <th>ACRÉSCIMO</th>
                    <th>COMPROVANTE</th>
                    <th>STATUS</th>
                    <th>ORDEM SERVIÇO</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>

            <c:forEach var="pagamento" items="${listaPagamento}">
                <tr>
                    <td>${pagamento.codPagamento}</td>
                    <td>${pagamento.valor}</td>
                    <td>${pagamento.forma_pagamento}</td>
                    <td>${pagamento.dataPagamentoFormatada}</td>
                    <td>${pagamento.numero_parcelas}</td>
                    <td>${pagamento.desconto}</td>
                    <td>${pagamento.acrescimo}</td>
                    <td>${pagamento.comprovante}</td>
                    <td>${pagamento.statusPagamento}</td>
                    <td>${pagamento.ordemServico.codOrdemServico}</td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/PagamentoControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>

                            <input type="hidden" name="codPagamento" value="${pagamento.codPagamento}"/>
                            <input type="hidden" name="valor" value="${pagamento.valor}"/>
                            <input type="hidden" name="forma_pagamento" value="${pagamento.forma_pagamento}"/>
                            <input type="hidden" name="dataPagamento" value="${pagamento.dataPagamento}"/>
                            <input type="hidden" name="numero_parcelas" value="${pagamento.numero_parcelas}"/>
                            <input type="hidden" name="desconto" value="${pagamento.desconto}"/>
                            <input type="hidden" name="acrescimo" value="${pagamento.acrescimo}"/>
                            <input type="hidden" name="comprovante" value="${pagamento.comprovante}"/>
                            <input type="hidden" name="statusPagamento" value="${pagamento.statusPagamento}"/>
                            <input type="hidden" name="codOrdemServico" value="${pagamento.ordemServico.codOrdemServico}"/>

                            <button type="submit">Alterar</button>
                        </form>
                    </td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/PagamentoControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>

                            <input type="hidden" name="codPagamento" value="${pagamento.codPagamento}"/>
                            <input type="hidden" name="valor" value="${pagamento.valor}"/>
                            <input type="hidden" name="forma_pagamento" value="${pagamento.forma_pagamento}"/>
                            <input type="hidden" name="dataPagamento" value="${pagamento.dataPagamento}"/>
                            <input type="hidden" name="numero_parcelas" value="${pagamento.numero_parcelas}"/>
                            <input type="hidden" name="desconto" value="${pagamento.desconto}"/>
                            <input type="hidden" name="acrescimo" value="${pagamento.acrescimo}"/>
                            <input type="hidden" name="comprovante" value="${pagamento.comprovante}"/>
                            <input type="hidden" name="statusPagamento" value="${pagamento.statusPagamento}"/>
                            <input type="hidden" name="codOrdemServico" value="${pagamento.ordemServico.codOrdemServico}"/>

                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>

    </body>
</html>

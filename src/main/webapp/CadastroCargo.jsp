<%-- 
    Document   : CadastroCargo
    Created on : 23 de abr de 2026
    Author     : 16247851669
--%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo2.css"/>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo3.css"/>
<!DOCTYPE html>
<html>

<head>
    <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
    <title>Cadastro de Cargo</title>
</head>

<%@include file="menu.jsp" %>

<body>

    <h1>Cargo</h1>

    <form name="cadastro" method="get"
          action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">

        <input type="hidden" name="opcao" value="${opcao}"/>
        <input type="hidden" name="codCargo" value="${codCargo}"/>

        <p>
            <label>Nome do Cargo:</label>
            <input type="text" name="nomeCargo" value="${nomeCargo}" size="40">
        </p>

        <p>
            <label>Salário Inicial:</label>
            <input type="text" name="salario_inicial" value="${salario_inicial}">
        </p>

        <p>
            <label>Descrição do Cargo:</label>
            <input type="text" name="descricaoCargo" value="${descricaoCargo}" size="50">
        </p>
        
        <input type="submit" value="Salvar"
               style="float:left; margin-right: 3px;"/>
        
        </form>
        
       
    
    

    <form method="get"
          action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">

        <input type="hidden" name="opcao" value="cancelar">

        <input type="submit" value="Cancelar">

    </form>

    <h2>${mensagem}</h2>

    <table border="1">

        <c:if test="${not empty listaCargo}">
            <tr>
                <th>CÓDIGO</th>
                <th>NOME DO CARGO</th>
                <th>SALÁRIO INICIAL</th>
                <th>DESCRIÇÃO</th>
                <th>ALTERAR</th>
                <th>EXCLUIR</th>
            </tr>
        </c:if>

        <c:forEach var="cargo" items="${listaCargo}">

            <tr>

                <td>${cargo.codCargo}</td>
                <td>${cargo.nomeCargo}</td>
                <td>${cargo.salario_inicial}</td>
                <td>${cargo.descricaoCargo}</td>

                <td>

                    <form method="get"
                          action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">

                        <input type="hidden" name="opcao"
                               value="enviarAlterar"/>

                        <input type="hidden" name="codCargo"
                               value="${cargo.codCargo}"/>

                        <input type="hidden" name="nomeCargo"
                               value="${cargo.nomeCargo}"/>

                        <input type="hidden" name="salario_inicial"
                               value="${cargo.salario_inicial}"/>

                        <input type="hidden" name="descricaoCargo"
                               value="${cargo.descricaoCargo}"/>

                        <button type="submit">Alterar</button>

                    </form>

                </td>

                <td>

                    <form method="get"
                          action="${pageContext.request.contextPath}${URL_BASE}/CargoControlador">

                        <input type="hidden" name="opcao"
                               value="enviarExcluir"/>

                        <input type="hidden" name="codCargo"
                               value="${cargo.codCargo}"/>

                        <input type="hidden" name="nomeCargo"
                               value="${cargo.nomeCargo}"/>

                        <button type="submit">Excluir</button>

                    </form>

                </td>

            </tr>

        </c:forEach>

    </table>


    <!-- Rodapé -->
    <footer>
        <div class="container">
            <div class="footer-content">
                <div class="footer-info">
                    <h3>Mecânica Automotiva</h3>
                    <p>Endereço: Rua dos Motores, 123 - Centro</p>
                    <p>Telefone: (11) 9999-9999</p>
                </div>
                <div class="footer-links">
                    <p>&copy; 2026 Sistema de Gerenciamento de Oficina. Todos os direitos reservados.</p>
                </div>
            </div>
        </div>
    </footer>
</body>
</html>
<%-- 
    Document   : CadastroOficina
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
    <title>Cadastro de Oficina</title>
</head>

<%@include file="menu.jsp" %>

<body>

    <h1>Oficina</h1>

    <form name="cadastro" method="get"
          action="${pageContext.request.contextPath}${URL_BASE}/OficinaControlador">

        <input type="hidden" name="opcao" value="${opcao}"/>
        <input type="hidden" name="codOficina" value="${codOficina}"/>

        <p>
            <label>Nome da Oficina:</label>
            <input type="text" name="nomeOficina" value="${nomeOficina}" size="40">
        </p>

        <p>
            <label>Endereço:</label>
            <input type="text" name="enderecooficina" value="${enderecooficina}" size="50">
        </p>

        <p>
            <label>Responsável:</label>
            <input type="text" name="responsavel" value="${responsavel}" size="40">
        </p>

        <p>
            <label>CNPJ:</label>
            <input type="text" name="cnpj" value="${cnpj}">
        </p>

        <p>
            <label>Telefone:</label>
            <input type="text" name="telefoneOficina" value="${telefoneOficina}">
        </p>

        <p>
            <label>Email:</label>
            <input type="text" name="emailOficina" value="${emailOficina}" size="40">
        </p>

        <p>
            <label>Data de Fundação:</label>
            <input type="text" name="data_fundacao" value="${data_fundacao}">
        </p>

       <input type="submit" value="Salvar"
               style="float:left; margin-right: 3px;"/>

    </form>
        
            
        
    <form method="get"
          action="${pageContext.request.contextPath}${URL_BASE}/OficinaControlador">

        <input type="hidden" name="opcao" value="cancelar">

        <input type="submit" value="Cancelar">

    </form>

    <h2>${mensagem}</h2>

    <table border="1">

        <c:if test="${not empty listaOficina}">
            <tr>
                <th>CÓDIGO</th>
                <th>NOME DA OFICINA</th>
                <th>ENDEREÇO</th>
                <th>RESPONSÁVEL</th>
                <th>CNPJ</th>
                <th>TELEFONE</th>
                <th>EMAIL</th>
                <th>DATA FUNDAÇÃO</th>
                <th>ALTERAR</th>
                <th>EXCLUIR</th>
            </tr>
        </c:if>

        <c:forEach var="oficina" items="${listaOficina}">

            <tr>

                <td>${oficina.codOficina}</td>
                <td>${oficina.nomeOficina}</td>
                <td>${oficina.enderecooficina}</td>
                <td>${oficina.responsavel}</td>
                <td>${oficina.cnpj}</td>
                <td>${oficina.telefoneOficina}</td>
                <td>${oficina.emailOficina}</td>
                <td>${oficina.data_fundacao}</td>

                <td>

                    <form method="get"
                          action="${pageContext.request.contextPath}${URL_BASE}/OficinaControlador">

                        <input type="hidden" name="opcao"
                               value="enviarAlterar"/>

                        <input type="hidden" name="codOficina"
                               value="${oficina.codOficina}"/>

                        <input type="hidden" name="nomeOficina"
                               value="${oficina.nomeOficina}"/>

                        <input type="hidden" name="enderecooficina"
                               value="${oficina.enderecooficina}"/>

                        <input type="hidden" name="responsavel"
                               value="${oficina.responsavel}"/>

                        <input type="hidden" name="cnpj"
                               value="${oficina.cnpj}"/>

                        <input type="hidden" name="telefoneOficina"
                               value="${oficina.telefoneOficina}"/>

                        <input type="hidden" name="emailOficina"
                               value="${oficina.emailOficina}"/>

                        <input type="hidden" name="data_fundacao"
                               value="${oficina.data_fundacao}"/>

                        <button type="submit">Alterar</button>

                    </form>

                </td>

                <td>

                    <form method="get"
                          action="${pageContext.request.contextPath}${URL_BASE}/OficinaControlador">

                        <input type="hidden" name="opcao"
                               value="enviarExcluir"/>

                        <input type="hidden" name="codOficina"
                               value="${oficina.codOficina}"/>

                        <input type="hidden" name="nomeOficina"
                               value="${oficina.nomeOficina}"/>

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
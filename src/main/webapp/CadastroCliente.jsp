<%-- 
    Document   : CadastroCliente
    Created on : 23 de abr de 2026, 14:38:48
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
    <title>Cadastro de Cliente</title>
</head>

<%@include file="menu.jsp" %>

<body>
    <h1>Cliente</h1>

    <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
        <input type="hidden" name="opcao" value="${opcao}"/>
        <input type="hidden" name="codCliente" value="${codCliente}"/>
        <p><label>Nome:</label><input type="text" name="nomeCliente" value="${nomeCliente}" size="40"></p>
        <p><label>CPF:</label><input type="text" name="cpfCliente" value="${cpfCliente}"></p>
        <p><label>Telefone:</label><input type="text" name="telefoneCliente" value="${telefoneCliente}"></p>
        <p><label>Data de cadastro:</label><input type="text" name="data_cadastro" value="${data_cadastro}"></p>
        <p><label>Endereço:</label><input type="text" name="enderecoCliente" value="${enderecoCliente}" size="50"></p>
        <p><label>Email:</label><input type="text" name="emailCliente" value="${emailCliente}" size="40"></p>
        <p><label>Bairro:</label><input type="text" name="bairroCliente" value="${bairroCliente}"></p>
        <p><label>Cidade:</label><input type="text" name="cidadeCliente" value="${cidadeCliente}"></p>
        <p><label>UF:</label><input type="text" name="uf" value="${uf}" size="5"></p>
        <p><label>CEP:</label><input type="text" name="cep" value="${cep}"></p>
         <input type="submit" value="Salvar"
                  style="float:left; margin-right: 3px;"/>
    </form>
    
          
           
    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
        <input type="hidden" name="opcao" value="cancelar">
        <input type="submit" value="Cancelar">
    </form> 
    <h2>${mensagem}</h2>
    <table border="1">
        <c:if test="${not empty listaCliente}">
            <tr>
                <th>CÓDIGO</th>
                <th>NOME</th>
                <th>CPF</th>
                <th>TELEFONE</th>
                <th>DATA DE CADASTRO:</th>
                <th>ENDEREÇO</th>
                <th>EMAIL</th>
                <th>BAIRRO</th>
                <th>CIDADE</th>
                <th>UF</th>
                <th>CEP</th>
                <th>ALTERAR</th>
                <th>EXCLUIR</th>
            </tr>
        </c:if>
        <c:forEach var="cliente" items="${listaCliente}">
            <tr>
                <td>${cliente.codCliente}</td>
                <td>${cliente.nomeCliente}</td>
                <td>${cliente.cpfCliente}</td>
                <td>${cliente.telefoneCliente}</td>
                <td>${cliente.data_cadastro}</td>
                <td>${cliente.enderecoCliente}</td>
                <td>${cliente.emailCliente}</td>
                <td>${cliente.bairroCliente}</td>
                <td>${cliente.cidadeCliente}</td>
                <td>${cliente.uf}</td>
                <td>${cliente.cep}</td>

                <td>
                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                        <input type="hidden" name="opcao" value="enviarAlterar"/>

                        <input type="hidden" name="codCliente" value="${cliente.codCliente}"/>
                        <input type="hidden" name="nomeCliente" value="${cliente.nomeCliente}"/>
                        <input type="hidden" name="cpfCliente" value="${cliente.cpfCliente}"/>
                        <input type="hidden" name="telefoneCliente" value="${cliente.telefoneCliente}"/>
                        <input type="hidden" name="data_cadastro" value="${cliente.data_cadastro}"/>
                        <input type="hidden" name="enderecoCliente" value="${cliente.enderecoCliente}"/>
                        <input type="hidden" name="emailCliente" value="${cliente.emailCliente}"/>
                        <input type="hidden" name="bairroCliente" value="${cliente.bairroCliente}"/>
                        <input type="hidden" name="cidadeCliente" value="${cliente.cidadeCliente}"/>
                        <input type="hidden" name="uf" value="${cliente.uf}"/>
                        <input type="hidden" name="cep" value="${cliente.cep}"/>

                        <button type="submit">Alterar</button>
                    </form>
                </td>

                <td>
                    <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador">
                        <input type="hidden" name="opcao" value="enviarExcluir"/>
                        <input type="hidden" name="codCliente" value="${cliente.codCliente}"/>
                        <input type="hidden" name="nomeCliente" value="${cliente.nomeCliente}"/>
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

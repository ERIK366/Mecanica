<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo2.css"/>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo3.css"/>

<!DOCTYPE html>

<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
    <title>Cadastro de Serviço</title>
</head>

<%@include file="menu.jsp" %>

<body>
    <h1>Serviço</h1>


<form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador">
    <input type="hidden" name="opcao" value="${opcao}"/>
    <input type="hidden" name="codServico" value="${codServico}"/>

    <p><label>Descrição:</label>
    <input type="text" name="descricaoServico" value="${descricaoServico}" size="40"></p>

    <p><label>Valor:</label>
    <input type="text" name="valorServico" value="${valorServico}"></p>

    <p><label>Categoria:</label>
    <input type="text" name="categoriaServico" value="${categoriaServico}"></p>

    <p><label>Tempo estimado:</label>
    <input type="text" name="tempo_estimado" value="${tempo_estimado}"></p>

    <input type="submit" value="Salvar"
               style="float:left; margin-right: 3px;"/>
</form>
    

        
        
<form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador">
    <input type="hidden" name="opcao" value="cancelar">
    <input type="submit" value="Cancelar">
</form> 

<h2>${mensagem}</h2>

<table border="1">
    <c:if test="${not empty listaServico}">
        <tr>
            <th>CÓDIGO</th>
            <th>DESCRIÇÃO</th>
            <th>VALOR</th>
            <th>CATEGORIA</th>
            <th>TEMPO ESTIMADO</th>
            <th>ALTERAR</th>
            <th>EXCLUIR</th>
        </tr>
    </c:if>

    <c:forEach var="servico" items="${listaServico}">
        <tr>
            <td>${servico.codServico}</td>
            <td>${servico.descricaoServico}</td>
            <td>${servico.valorServico}</td>
            <td>${servico.categoriaServico}</td>
            <td>${servico.tempo_estimado}</td>

            <td>
                <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador">
                    <input type="hidden" name="opcao" value="enviarAlterar"/>

                    <input type="hidden" name="codServico" value="${servico.codServico}"/>
                    <input type="hidden" name="descricaoServico" value="${servico.descricaoServico}"/>
                    <input type="hidden" name="valorServico" value="${servico.valorServico}"/>
                    <input type="hidden" name="categoriaServico" value="${servico.categoriaServico}"/>
                    <input type="hidden" name="tempo_estimado" value="${servico.tempo_estimado}"/>

                    <button type="submit">Alterar</button>
                </form>
            </td>

            <td>
                <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador">
                    <input type="hidden" name="opcao" value="enviarExcluir"/>
                    <input type="hidden" name="codServico" value="${servico.codServico}"/>
                    <input type="hidden" name="descricaoServico" value="${servico.descricaoServico}"/>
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

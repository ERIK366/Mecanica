<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo2.css"/>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo3.css"/>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Peça</title>
    </head>

    <%@include file="menu.jsp" %>

    <body>
        <h1>Peça</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/PecaControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codPeca" value="${codPeca}"/>

            <p><label>Nome:</label><input type="text" name="nomePeca" value="${nomePeca}" size="40"></p>
            <p><label>Valor:</label><input type="text" name="valorPeca" value="${valorPeca}"></p>
            <p><label>Quantidade em estoque:</label><input type="text" name="quantEstoque" value="${quantEstoque}"></p>
            <p><label>Fabricante:</label><input type="text" name="fabricante" value="${fabricante}"></p>
            <p><label>Garantia:</label><input type="text" name="garantia" value="${garantia}"></p>
            <p><label>Validade:</label><input type="text" name="validade" value="${validade}"></p>

            <input type="submit" value="Salvar"
               style="float:left; margin-right: 3px;"/>
        
        </form>
           
        
        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/PecaControlador">
            <input type="hidden" name="opcao" value="cancelar">
            <input type="submit" value="Cancelar">
        </form>

        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaPeca}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>NOME</th>
                    <th>VALOR</th>
                    <th>QUANTIDADE</th>
                    <th>FABRICANTE</th>
                    <th>GARANTIA</th>
                    <th>VALIDADE</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>

            <c:forEach var="peca" items="${listaPeca}">
                <tr>
                    <td>${peca.codPeca}</td>
                    <td>${peca.nomePeca}</td>
                    <td>${peca.valorPeca}</td>
                    <td>${peca.quantEstoque}</td>
                    <td>${peca.fabricante}</td>
                    <td>${peca.garantia}</td>
                    <td>${peca.validade}</td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/PecaControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>
                            <input type="hidden" name="codPeca" value="${peca.codPeca}"/>
                            <input type="hidden" name="nomePeca" value="${peca.nomePeca}"/>
                            <input type="hidden" name="valorPeca" value="${peca.valorPeca}"/>
                            <input type="hidden" name="quantEstoque" value="${peca.quantEstoque}"/>
                            <input type="hidden" name="fabricante" value="${peca.fabricante}"/>
                            <input type="hidden" name="garantia" value="${peca.garantia}"/>
                            <input type="hidden" name="validade" value="${peca.validade}"/>
                            <button type="submit">Alterar</button>
                        </form>
                    </td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/PecaControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>
                            <input type="hidden" name="codPeca" value="${peca.codPeca}"/>
                            <input type="hidden" name="nomePeca" value="${peca.nomePeca}"/>
                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>

    <!-- Rodapé -->
 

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
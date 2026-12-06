<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo2.css"/>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo3.css"/>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>Cadastro de Funcionário</title>
    </head>

    <%@include file="menu.jsp" %>

    <body>
        <h1>Funcionário</h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
            <input type="hidden" name="opcao" value="${opcao}"/>
            <input type="hidden" name="codFuncionario" value="${codFuncionario}"/>

            <p><label>Nome:</label><input type="text" name="nomeFuncionario" value="${nomeFuncionario}" size="40"></p>
            <p><label>CPF:</label><input type="text" name="cpfFuncionario" value="${cpfFuncionario}"></p>
            <p><label>Data Contratação:</label><input type="date" name="data_Contratacao" value="${data_Contratacao}"></p>
            <p><label>Telefone:</label><input type="text" name="telefone" value="${telefone}"></p>
            <p><label>Email:</label><input type="text" name="emailFuncionario" value="${emailFuncionario}" size="40"></p>
            <p><label>Bairro:</label><input type="text" name="bairroFuncionario" value="${bairroFuncionario}"></p>
            <p><label>Cidade:</label><input type="text" name="cidade" value="${cidade}"></p>
            <p><label>Endereço:</label><input type="text" name="enderecoFuncionario" value="${enderecoFuncionario}" size="50"></p>
            <p><label>Data Demissão:</label><input type="date" name="data_Demissao" value="${data_Demissao}"></p>
            <p><label>Salário:</label><input type="number" step="0.01" name="salario_Atual" value="${salario_Atual}"></p>

            <p><label>Oficina</label>
                <select name="oficina_codOficina">
                    <c:forEach var="Oficina" items="${listaOficina}">
                        <c:choose>
                            <c:when test="${Oficina.codOficina eq oficina_codOficina}">
                                <option selected value="${Oficina.codOficina}">${Oficina.nomeOficina}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${Oficina.codOficina}">${Oficina.nomeOficina}</option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>

            <p><label>Cargo</label>
                <select name="cargo_codCargo">
                    <c:forEach var="Cargo" items="${listaCargo}">
                        <c:choose>
                            <c:when test="${Cargo.codCargo eq cargo_codCargo}">
                                <option selected value="${Cargo.codCargo}">${Cargo.nomeCargo}</option>
                            </c:when>
                            <c:otherwise>
                                <option value="${Cargo.codCargo}">${Cargo.nomeCargo}</option>
                            </c:otherwise>
                        </c:choose>
                    </c:forEach>
                </select>
            </p>

            <input type="submit" value="Salvar" style="float:left; margin-right:3px"/>
        </form>

        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
            <input type="hidden" name="opcao" value="cancelar">
            <input type="submit" value="Cancelar">
        </form>

        <h2>${mensagem}</h2>

        <table border="1">
            <c:if test="${not empty listaFuncionario}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>NOME</th>
                    <th>CPF</th>
                    <th>DATA CONTRATAÇÃO</th>
                    <th>TELEFONE</th>
                    <th>EMAIL</th>
                    <th>BAIRRO</th>
                    <th>CIDADE</th>
                    <th>ENDEREÇO</th>
                    <th>DATA DEMISSÃO</th>
                    <th>SALÁRIO</th>
                    <th>OFICINA</th>
                    <th>CARGO</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>

            <c:forEach var="Funcionario" items="${listaFuncionario}">
                <tr>
                    <td>${Funcionario.codFuncionario}</td>
                    <td>${Funcionario.nomeFuncionario}</td>
                    <td>${Funcionario.cpfFuncionario}</td>
                    <td>${Funcionario.dataContratacaoFormatada}</td>
                    <td>${Funcionario.telefone}</td>
                    <td>${Funcionario.emailFuncionario}</td>
                    <td>${Funcionario.bairroFuncionario}</td>
                    <td>${Funcionario.cidade}</td>
                    <td>${Funcionario.enderecoFuncionario}</td>
                    <td>${Funcionario.dataDemissaoFormatada}</td>
                    <td>${Funcionario.salario_Atual}</td>
                    <td>${Funcionario.oficina.nomeOficina}</td>
                    <td>${Funcionario.cargo.nomeCargo}</td>
                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                            <input type="hidden" name="opcao" value="enviarAlterar"/>

                            <input type="hidden" name="codFuncionario" value="${Funcionario.codFuncionario}"/>
                            <input type="hidden" name="nomeFuncionario" value="${Funcionario.nomeFuncionario}"/>
                            <input type="hidden" name="cpfFuncionario" value="${Funcionario.cpfFuncionario}"/>
                            <input type="hidden" name="data_Contratacao" value="${Funcionario.data_Contratacao}"/>
                            <input type="hidden" name="telefone" value="${Funcionario.telefone}"/>
                            <input type="hidden" name="emailFuncionario" value="${Funcionario.emailFuncionario}"/>
                            <input type="hidden" name="bairroFuncionario" value="${Funcionario.bairroFuncionario}"/>
                            <input type="hidden" name="cidade" value="${Funcionario.cidade}"/>
                            <input type="hidden" name="enderecoFuncionario" value="${Funcionario.enderecoFuncionario}"/>
                            <input type="hidden" name="data_Demissao" value="${Funcionario.data_Demissao}"/>
                            <input type="hidden" name="salario_Atual" value="${Funcionario.salario_Atual}"/>
                            <input type="hidden" name="oficina_codOficina" value="${Funcionario.oficina.codOficina}"/>
                            <input type="hidden" name="cargo_codCargo" value="${Funcionario.cargo.codCargo}"/>

                            <button type="submit">Alterar</button>
                        </form>
                    </td>

                    <td>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador">
                            <input type="hidden" name="opcao" value="enviarExcluir"/>

                            <input type="hidden" name="codFuncionario" value="${Funcionario.codFuncionario}"/>
                            <input type="hidden" name="nomeFuncionario" value="${Funcionario.nomeFuncionario}"/>

                            <button type="submit">Excluir</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>

    </body>
</html>
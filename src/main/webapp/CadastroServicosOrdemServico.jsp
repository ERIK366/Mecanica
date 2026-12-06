<%--
    Document   : CadastroServicosOrdemServico
    Author     : erik1
--%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=Latin1">
        <title>SERVIÇOS DA ORDEM DE SERVIÇO</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo1.css"/>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.2.css"/>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo3.css"/>
        <style>
            .box-caixa-container {
                max-width: 850px;
                margin: 20px auto 30px;
                background: #1a1a1a;
                border: 1px solid #2d2d2d;
                border-radius: 10px;
                box-shadow: 0 8px 25px rgba(0, 0, 0, 0.8);
                overflow: hidden;
            }

            .stripe-red {
                height: 12px;
                width: 100%;
                background: repeating-linear-gradient(
                    -45deg,
                    #cc0000,
                    #cc0000 12px,
                    #121212 12px,
                    #121212 24px
                );
            }

            .box-caixa-body {
                padding: 25px;
            }

            .form-row-custom {
                display: flex;
                align-items: center;
                gap: 15px;
                margin-bottom: 15px;
            }

            .form-row-custom label {
                width: 80px;
                font-weight: bold;
                color: #e0e0e0;
                font-size: 14px;
            }

            .form-row-custom select,
            .form-row-custom input[type="date"] {
                flex: 1;
                height: 38px;
                background-color: #262626 !important;
                border: 1px solid #3d3d3d !important;
                color: #ffffff !important;
                border-radius: 6px;
                padding: 0 10px;
            }

            .form-row-custom select:disabled,
            .form-row-custom input[type="date"]:disabled {
                background-color: #161616 !important;
                color: #777777 !important;
                border-color: #2a2a2a !important;
                cursor: not-allowed;
            }

            /* Painel de Serviços bloqueado quando não iniciado */
            .painel-caixa-duplo {
                background-color: #121212;
                border: 1px solid #2a2a2a;
                border-radius: 8px;
                padding: 15px;
                margin: 20px 0;
                display: flex;
                gap: 15px;
                align-items: flex-end;
            }

            .painel-bloqueado {
                opacity: 0.4;
                pointer-events: none;
            }

            .col-box-servico {
                flex: 1;
                display: flex;
                flex-direction: column;
            }

            .col-box-servico label {
                text-align: center;
                color: #cccccc;
                font-size: 13px;
                margin-bottom: 6px;
            }

            .col-box-mid {
                display: flex;
                flex-direction: column;
                align-items: center;
                gap: 10px;
            }

            .col-box-mid label {
                font-size: 12px;
                color: #cccccc;
            }

            .col-box-mid input[type="number"] {
                width: 60px;
                height: 38px;
                text-align: center;
                background-color: #262626;
                border: 1px solid #3d3d3d;
                border-radius: 6px;
                color: #ffffff;
            }

            select.select-box-list {
                width: 100% !important;
                height: 180px !important;
                background-color: #222222 !important;
                border: 1px solid #383838 !important;
                border-radius: 6px !important;
                padding: 6px !important;
                color: #ffffff !important;
                appearance: listbox !important;
                -webkit-appearance: listbox !important;
                background-image: none !important;
            }

            select.select-box-list option {
                padding: 8px;
                border-bottom: 1px solid #2d2d2d;
            }

            .btn-red-style {
                background: linear-gradient(180deg, #d32f2f 0%, #8b0000 100%) !important;
                color: #ffffff !important;
                border: none !important;
                padding: 8px 16px !important;
                border-radius: 6px !important;
                font-size: 12px !important;
                font-weight: bold !important;
                text-transform: uppercase !important;
                cursor: pointer !important;
                transition: background 0.2s, box-shadow 0.2s !important;
                width: auto !important;
                height: auto !important;
            }

            .btn-red-style:hover {
                background: #ff0000 !important;
                box-shadow: 0 0 10px rgba(255, 0, 0, 0.5) !important;
            }

            .actions-row {
                display: flex;
                gap: 10px;
                margin-top: 15px;
            }

            .main-title-red {
                max-width: 850px;
                margin: 20px auto 15px;
                color: #ffffff;
                font-size: 26px;
                font-weight: bold;
                text-transform: uppercase;
                letter-spacing: 1px;
                border-left: 6px solid #e50914;
                padding-left: 12px;
                display: flex;
                align-items: center;
            }

            .custom-dark-table {
                width: 100%;
                max-width: 850px;
                margin: 20px auto 40px;
                border-collapse: collapse;
                background: #121212;
                border-radius: 6px;
                overflow: hidden;
                border: 1px solid #282828;
            }

            .custom-dark-table th {
                background: linear-gradient(180deg, #400000 0%, #200000 100%);
                color: #ffffff;
                font-size: 13px;
                font-weight: 800;
                text-transform: uppercase;
                padding: 12px;
                text-align: center;
                border-right: 1px solid #380000;
                border-bottom: 2px solid #500000;
            }

            .custom-dark-table th:last-child {
                border-right: none;
            }

            .custom-dark-table td {
                padding: 12px;
                color: #e0e0e0;
                font-size: 14px;
                text-align: center;
                border-bottom: 1px solid #222222;
                border-right: 1px solid #1c1c1c;
            }

            .custom-dark-table td:last-child {
                border-right: none;
            }

            .custom-dark-table tr:hover td {
                background-color: #1a1a1a;
            }

            .btn-action-table {
                display: inline-block;
                background: linear-gradient(180deg, #900000 0%, #500000 100%);
                color: #ffffff !important;
                text-decoration: none;
                padding: 6px 14px;
                border-radius: 12px;
                font-size: 12px;
                font-weight: bold;
                transition: background 0.2s;
            }

            .btn-action-table:hover {
                background: #d32f2f;
                box-shadow: 0 0 8px rgba(211, 47, 47, 0.6);
            }
        </style>
    </head>
    <body>
        <%@include file="menu.jsp" %>

        <div class="main-title-red">
            ORDEM DE SERVIÇO N°: ${codOrdemServico eq "" ? "-" : codOrdemServico}
        </div>

        <div class="box-caixa-container">
            <div class="stripe-red"></div>

            <div class="box-caixa-body">
                <form action="ServicosOrdemServicoControlador" method="get">
                    <input type="hidden" name="codOrdemServico" value="${codOrdemServico}">
                    <input type="hidden" id="idx" name="index" value="">

                    <!-- ETAPA 1: SELEÇÃO DE VEÍCULO E DATA -->
                    <div class="form-row-custom">
                        <label>Veículo:</label>
                        <select name="codVeiculo" ${sessionScope.vendaIniciada eq 'true' ? 'disabled' : ''}>
                            <c:forEach var="Veiculo" items="${listaVeiculo}">
                                <option value="${Veiculo.codVeiculo}"
                                    <c:if test="${Veiculo.codVeiculo eq codVeiculo}">selected</c:if>>
                                    ${Veiculo.marca} - ${Veiculo.modelo}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="form-row-custom">
                        <label>Data:</label>
                        <input type="date" name="data" value="${data}" ${sessionScope.vendaIniciada eq 'true' ? 'disabled' : ''}>
                    </div>

                    <!-- Mantém os valores mesmo quando desabilitados -->
                    <c:if test="${sessionScope.vendaIniciada eq 'true'}">
                        <input type="hidden" name="codVeiculo" value="${codVeiculo}">
                        <input type="hidden" name="data" value="${data}">
                    </c:if>

                    <!-- Botão para Iniciar a Venda e Travar os dados iniciais -->
                    <c:if test="${sessionScope.vendaIniciada ne 'true'}">
                        <div class="actions-row">
                            <button type="submit" name="opcao" value="iniciarVenda" class="btn-red-style">Iniciar Venda</button>
                        </div>
                    </c:if>

                    <!-- ETAPA 2: ADIÇÃO DE SERVIÇOS (Só ativa se a venda estiver iniciada) -->
                    <div class="painel-caixa-duplo ${sessionScope.vendaIniciada ne 'true' ? 'painel-bloqueado' : ''}">
                        <div class="col-box-servico">
                            <label>Lista de Serviços:</label>
                            <select name="codServico" size="8" class="select-box-list" ${sessionScope.vendaIniciada ne 'true' ? 'disabled' : ''}>
                                <c:forEach var="Servico" items="${listaServico}">
                                    <option value="${Servico.codServico}">
                                        ${Servico.descricaoServico} - R$ ${Servico.valorServico}
                                    </option>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="col-box-mid">
                            <label>Quant.</label>
                            <input type="number" name="quant" value="1" min="1" ${sessionScope.vendaIniciada ne 'true' ? 'disabled' : ''}>
                            <button type="submit" name="opcao" value="adicionarServico" class="btn-red-style" ${sessionScope.vendaIniciada ne 'true' ? 'disabled' : ''}>Adicionar</button>
                        </div>

                        <div class="col-box-servico">
                            <label>Serviços Adicionados:</label>
                            <select name="servicosAdicionados" size="8" class="select-box-list" ${sessionScope.vendaIniciada ne 'true' ? 'disabled' : ''}>
                                <c:forEach var="Item" items="${sessionScope.carrinhoServicos}">
                                    <option value="${Item.servico.codServico}">
                                        ${Item.servico.descricaoServico} | Qtd: ${Item.quantidade} | R$ ${Item.subtotal}
                                    </option>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="col-box-mid">
                            <button type="submit" name="opcao" value="removerServico" class="btn-red-style"
                                    onclick="document.getElementById('idx').value='0'" ${sessionScope.vendaIniciada ne 'true' ? 'disabled' : ''}>Remover</button>
                        </div>
                    </div>

                    <!-- Ações Finais (Sua exibição só ocorre na Etapa 2) -->
                    <c:if test="${sessionScope.vendaIniciada eq 'true'}">
                        <div class="actions-row">
                            <c:choose>
                                <c:when test="${opcao eq 'executarAlterar'}">
                                    <button type="submit" name="opcao" value="executarAlterar" class="btn-red-style">Salvar Alteração</button>
                                </c:when>
                                <c:when test="${opcao eq 'executarExcluir'}">
                                    <button type="submit" name="opcao" value="executarExcluir" class="btn-red-style">Confirmar Exclusão</button>
                                </c:when>
                                <c:otherwise>
                                    <button type="submit" name="opcao" value="cadastrar" class="btn-red-style">Finalizar Venda</button>
                                </c:otherwise>
                            </c:choose>

                            <button type="submit" name="opcao" value="cancelar" class="btn-red-style">Cancelar Venda</button>
                        </div>
                    </c:if>
                </form>
            </div>
        </div>

        <h2>${mensagem}</h2>

        <table class="custom-dark-table">
            <thead>
                <tr>
                    <th>CÓDIGO</th>
                    <th>DATA ABERTURA</th>
                    <th>VEÍCULO</th>
                    <th>STATUS</th>
                    <th>TOTAL</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="OS" items="${listaOrdemServico}">
                    <tr>
                        <td>${OS.codOrdemServico}</td>
                        <td>
                            <c:choose>
                                <c:when test="${not empty OS.data_abertura}">
                                    <fmt:parseDate value="${OS.data_abertura}" pattern="yyyy-MM-dd" var="parsedDate" type="date"/>
                                    <fmt:formatDate value="${parsedDate}" pattern="dd/MM/yyyy"/>
                                </c:when>
                                <c:otherwise>-</c:otherwise>
                            </c:choose>
                        </td>
                        <td>${OS.veiculo.marca} - ${OS.veiculo.modelo}</td>
                        <td>${OS.status}</td>
                        <td>R$ ${OS.valorTotal}</td>
                        <td>
                            <a class="btn-action-table" href="ServicosOrdemServicoControlador?opcao=enviarAlterar&codOrdemServico=${OS.codOrdemServico}&data=${OS.data_abertura}&codVeiculo=${OS.veiculo.codVeiculo}">Alterar</a>
                        </td>
                        <td>
                            <a class="btn-action-table" href="ServicosOrdemServicoControlador?opcao=enviarExcluir&codOrdemServico=${OS.codOrdemServico}&data=${OS.data_abertura}&codVeiculo=${OS.veiculo.codVeiculo}">Excluir</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </body>
</html>
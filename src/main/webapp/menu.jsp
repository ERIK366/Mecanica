<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo.css"/>
<nav>
    <ul>
        <li><a href="${pageContext.request.contextPath}/Home.jsp">HOME</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/CargoControlador?opcao=cancelar">CARGO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ClienteControlador?opcao=cancelar">CLIENTE</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/OficinaControlador?opcao=cancelar">OFICINA</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/PecaControlador?opcao=cancelar">PECA</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ServicoControlador?opcao=cancelar">SERVIÇO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/VeiculoControlador?opcao=cancelar">VEICULO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/PagamentoControlador?opcao=cancelar">PAGAMENTO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/OrdemServicoControlador?opcao=cancelar">ORDEM DE SERVIÇO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/FuncionarioControlador?opcao=cancelar">FUNCIONARIO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/AgendamentoControlador?opcao=cancelar">AGENDAMENTO</a></li>
        <li><a href="${pageContext.request.contextPath}${URL_BASE}/ServicosOrdemServicoControlador?opcao=cancelar">SERVIÇOS POR VEICULO</a></li>
        <c:if test="${empty sessionScope.usuarioLogado}">
            <li><a href="${pageContext.request.contextPath}/login.jsp">LOGIN</a></li>
        </c:if>
        <c:if test="${not empty sessionScope.usuarioLogado}">
            <li><a href="${pageContext.request.contextPath}${URL_BASE}/LoginControlador">LOGOUT (<c:out value="${sessionScope.usuarioLogado.nomeUsuario}"/>)</a></li>
         </c:if>

    </ul>
       
</nav>
               

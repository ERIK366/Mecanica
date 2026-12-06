<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@page contentType="text/html" pageEncoding="Latin1"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo3.css"/>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Home</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/estilo3.css">
</head>
<body>
    <!-- Inclusão do Menu -->
    <%@include file="menu.jsp" %>

    <main>
        <!-- Seção Hero / Banner Principal -->
        <section class="hero">
            <div class="container">
                <div class="image-placeholder main-banner logo-banner">
                    <img src="${pageContext.request.contextPath}/img/logo.png"
                         alt="AutoMax Oficina Mecânica"
                         loading="eager">
                </div>
                <h1>Bem-vindo à Nossa Oficina Mecânica</h1>
                <p>Cuidamos do seu veículo com a dedicação e qualidade que ele merece.</p>
            </div>
        </section>

        <!-- Informações sobre o Projeto -->
        <section class="about-project">
            <div class="container">
                <h2>Sobre o Nosso Projeto</h2>
                <p>Este sistema foi desenvolvido para facilitar o gerenciamento de serviços mecânicos, peças e clientes. Nossa oficina foca na transparência e na agilidade, garantindo que cada reparo seja feito com precisão técnica.</p>

                <div class="about-flex">
                    <div class="image-placeholder about-img">
                        <img src="${pageContext.request.contextPath}/img/equipe.png"
                             alt="Equipe de mecânicos da AutoMax"
                             loading="lazy">
                    </div>
                    <div class="team-descriptions">
                        <div class="team-member">
                            <h3>Luiz</h3>
                            <span class="team-role">Desenvolvedor &amp; Mecânico</span>
                            <p>De dia debuga sistema, de noite debuga motor. Luiz troca uma chave de fenda por um teclado com a mesma facilidade que resolve um bug de suspensão ? literal e figurativamente.</p>
                        </div>
                        <div class="team-member">
                            <h3>Erik</h3>
                            <span class="team-role">Desenvolvedor &amp; Mecânico</span>
                            <p>Erik acredita que todo carro merece um bom "commit": revisão detalhada, sem gambiarra e testado antes de sair da oficina. Curte tanto compilar código quanto compilar diagnóstico de motor.</p>
                        </div>
                    </div>
                </div>
            </div>
        </section>

        <!-- Seção de Serviços -->
        <section class="services">
            <div class="container">
                <h2>Nossos Serviços</h2>
                <div class="services-grid">
                    <div class="service-card">
                        <div class="image-placeholder svc-img">
                            <img src="${pageContext.request.contextPath}/img/motor.jpg"
                                 alt="Manutenção de motor" loading="lazy">
                        </div>
                        <h3>Manutenção de Motor</h3>
                        <p>Retífica, troca de óleo, correia dentada e diagnóstico completo.</p>
                    </div>
                    <div class="service-card">
                        <div class="image-placeholder svc-img">
                            <img src="${pageContext.request.contextPath}/img/suspensao.jpg"
                                 alt="Serviço de suspensão e freios" loading="lazy">
                        </div>
                        <h3>Suspensão e Freios</h3>
                        <p>Amortecedores, pastilhas de freio e alinhamento completo.</p>
                    </div>
                    <div class="service-card">
                        <div class="image-placeholder svc-img">
                            <img src="${pageContext.request.contextPath}/img/eletrica-automotiva.jpg"
                                 alt="Diagnóstico de injeção eletrônica" loading="lazy">
                        </div>
                        <h3>Injeção Eletrônica</h3>
                        <p>Diagnóstico computadorizado e reparos no sistema elétrico.</p>
                    </div>
                    <div class="service-card">
                        <div class="image-placeholder svc-img">
                            <img src="${pageContext.request.contextPath}/img/arcondiocionado.jpg"
                                 alt="Manutenção de ar condicionado automotivo" loading="lazy">
                        </div>
                        <h3>Ar Condicionado</h3>
                        <p>Higienização e recarga de gás para seu conforto.</p>
                    </div>
                </div>
            </div>
        </section>
    </main>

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


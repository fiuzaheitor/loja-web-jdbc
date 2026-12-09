<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="pt_BR"/>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Loja Web</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <div>
            <h1>Loja Web</h1>
            <span>Programação para Web I</span>
        </div>
        <nav class="menu">
            <a class="ativo" href="index.jsp">Início</a>
            <a href="produtos">Produtos</a>
            <a href="carrinho">Carrinho</a>
            <c:choose>
                <c:when test="${empty sessionScope.usuarioLogado}">
                    <a href="login">Login</a>
                </c:when>
                <c:otherwise>
                    <p class="nome-usuario">Olá, <c:out value="${sessionScope.usuarioLogado.nome}"/></p>
                    <a class="btn-perigo" href="${pageContext.request.contextPath}/logout">Sair</a>
                </c:otherwise>
            </c:choose>
        </nav>
    </div>
</header>

<main>
    <section class="hero">
        <div class="container">
            <h2>Sua loja de equipamentos de informática</h2>
            <div class="hero-acoes">
                <a class="btn btn-primario" href="produtos">Ver produtos</a>
                <a class="btn btn-secundario" href="carrinho">Meu carrinho</a>
            </div>
        </div>
    </section>
</main>

<footer>
    <div class="container">
        <p>Programação para Web I</p>
        <p>Aplicação iniciada em: <fmt:formatDate value="${applicationScope.inicioAplicacao}" pattern="dd/MM/yyyy HH:mm:ss" timeZone="America/Araguaina"/></p>
        <p>Sessões ativas: ${applicationScope.sessoesAtivas}</p>
    </div>
</footer>
</body>
</html>

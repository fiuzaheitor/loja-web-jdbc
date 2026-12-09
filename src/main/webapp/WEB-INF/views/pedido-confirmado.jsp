<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="pt_BR"/>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pedido confirmado - Loja Web</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <h1>Loja Web</h1>
        <nav class="menu">
            <a href="${pageContext.request.contextPath}/">Início</a>
            <a href="produtos">Produtos</a>
            <a href="carrinho">Carrinho <span class="contador">0</span></a>
            <p class="nome-usuario">Olá, <c:out value="${sessionScope.usuarioLogado.nome}"/></p>
            <a class="btn-perigo" href="${pageContext.request.contextPath}/logout">Sair</a>
        </nav>
    </div>
</header>

<main class="container secao">
    <div class="titulo-pagina">
        <div>
            <h2>Pedido confirmado</h2>
            <p>Obrigado pela compra, <c:out value="${sessionScope.usuarioLogado.nome}"/>.</p>
        </div>
    </div>

    <section class="card">
        <h3>Pedido nº ${pedidoId}</h3>
        <p><strong>Total:</strong> <fmt:formatNumber value="${valorTotal}" type="currency"/></p>
        <p>O pedido foi gravado e o carrinho foi esvaziado.</p>
        <a href="produtos">Continuar comprando</a>
    </section>
</main>

<footer><div class="container">Programação para Web I</div></footer>
</body>
</html>

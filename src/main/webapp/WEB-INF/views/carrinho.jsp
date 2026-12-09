<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<fmt:setLocale value="pt_BR"/>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Carrinho - Loja Web</title>
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header class="topo">
    <div class="container topo-conteudo">
        <h1>Loja Web</h1>
        <nav class="menu">
            <a href="index.jsp">Início</a>
            <a href="produtos">Produtos</a>
            <a class="ativo" href="carrinho">Carrinho <span class="contador">${quantidadeTotal}</span></a>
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

<main class="container secao">
    <div class="titulo-pagina">
        <div>
            <h2>Meu carrinho</h2>
            <p>Confira as quantidades e o total da compra.</p>
        </div>
    </div>

    <c:choose>
        <c:when test="${empty itens}">
            <div class="aviso">
                Seu carrinho está vazio. <a href="produtos">Ver produtos</a>
            </div>
        </c:when>
        <c:otherwise>
            <div class="carrinho-layout">
                <section class="carrinho-produtos">
                    <c:forEach var="item" items="${itens}">
                        <article class="item-carrinho">
                            <div class="item-icone"><c:out value="${item.produto.icone}"/></div>
                            <div class="item-info">
                                <h3><c:out value="${item.produto.nome}"/></h3>
                                <span><fmt:formatNumber value="${item.produto.preco}" type="currency"/></span>
                            </div>
                            <div class="quantidade"><span>Quantidade</span><strong>${item.quantidade}</strong></div>
                            <div class="subtotal"><span>Subtotal</span><strong><fmt:formatNumber value="${item.subtotal}" type="currency"/></strong></div>
                            <button class="btn-remover" type="button" data-id="${item.produto.id}">Remover</button>
                        </article>
                    </c:forEach>
                </section>

                <aside class="resumo">
                    <h3>Resumo do pedido</h3>
                    <div class="resumo-linha"><span>Itens</span><strong>${quantidadeTotal}</strong></div>
                    <div class="resumo-linha total"><span>Total</span><strong><fmt:formatNumber value="${valorTotal}" type="currency"/></strong></div>
                    <form action="checkout" method="get">
                        <button class="btn btn-primario btn-bloco" type="submit">Finalizar compra</button>
                    </form>
                    <a class="btn btn-secundario btn-bloco" href="produtos">Continuar comprando</a>
                    <button id="btn-limpar" class="btn btn-perigo btn-bloco" type="button">Limpar carrinho</button>
                </aside>
            </div>

            <p id="erro-carrinho" class="mensagem erro" role="alert" hidden>Não foi possível alterar o carrinho. Tente novamente.</p>
            <script>
                async function excluir(url) {
                    try {
                        const resposta = await fetch(url, { method: 'DELETE' });
                        if (!resposta.ok) {
                            throw new Error();
                        }
                        location.reload();
                    } catch {
                        document.getElementById('erro-carrinho').hidden = false;
                    }
                }

                document.querySelectorAll('.btn-remover').forEach(botao => {
                    botao.addEventListener('click', () => excluir('carrinho/itens?id=' + botao.dataset.id));
                });
                document.getElementById('btn-limpar').addEventListener('click', () => excluir('carrinho'));
            </script>
        </c:otherwise>
    </c:choose>
</main>

<footer><div class="container">Programação para Web I</div></footer>
</body>
</html>

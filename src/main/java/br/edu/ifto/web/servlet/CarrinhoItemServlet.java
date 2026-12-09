package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.ProdutoDAO;
import br.edu.ifto.web.model.Carrinho;
import br.edu.ifto.web.model.Produto;
import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/carrinho/itens")
public class CarrinhoItemServlet extends HttpServlet {
    private final ProdutoDAO produtos = new ProdutoDAO();

    private int produtoId(HttpServletRequest request) {
        try {
            return Integer.parseInt(request.getParameter("id"));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = produtoId(request);
        if (id <= 0) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Produto inválido.");
            return;
        }
        Produto produto = produtos.buscarAtivo(id);
        if (produto == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Produto não encontrado.");
            return;
        }
        HttpSession sessao = request.getSession();
        Carrinho carrinho = SessaoCarrinho.carrinho(sessao);
        synchronized (sessao) {
            carrinho.adicionar(produto);
        }
        response.sendRedirect(request.getContextPath() + "/carrinho");
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = produtoId(request);
        if (id <= 0) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Produto inválido.");
            return;
        }
        HttpSession sessao = request.getSession();
        Carrinho carrinho = SessaoCarrinho.carrinho(sessao);
        synchronized (sessao) {
            carrinho.remover(id);
        }
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}

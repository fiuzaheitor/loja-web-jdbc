package br.edu.ifto.web.servlet;

import br.edu.ifto.web.model.Carrinho;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/carrinho")
public class CarrinhoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession sessao = request.getSession();
        Carrinho carrinho = SessaoCarrinho.carrinho(sessao);
        synchronized (sessao) {
            request.setAttribute("itens", carrinho.getItens());
            request.setAttribute("quantidadeTotal", carrinho.getQuantidadeTotal());
            request.setAttribute("valorTotal", carrinho.getTotal());
        }
        request.getRequestDispatcher("/WEB-INF/views/carrinho.jsp").forward(request, response);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) {
        HttpSession sessao = request.getSession();
        Carrinho carrinho = SessaoCarrinho.carrinho(sessao);
        synchronized (sessao) {
            carrinho.limpar();
        }
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}

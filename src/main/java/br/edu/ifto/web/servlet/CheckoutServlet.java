package br.edu.ifto.web.servlet;

import br.edu.ifto.web.model.Carrinho;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession sessao = request.getSession();
        Carrinho carrinho = SessaoCarrinho.carrinho(sessao);
        synchronized (sessao) {
            if (carrinho.isVazio()) {
                response.sendRedirect(request.getContextPath() + "/carrinho");
                return;
            }
            mostrar(request, carrinho);
        }
        request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
    }

    static void mostrar(HttpServletRequest request, Carrinho carrinho) {
        request.setAttribute("itens", carrinho.getItens());
        request.setAttribute("valorTotal", carrinho.getTotal());
    }
}

package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.ProdutoDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/produtos")
public class ProdutoServlet extends HttpServlet {
    private final ProdutoDAO produtos = new ProdutoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("produtos", produtos.listarAtivos());
        request.setAttribute("quantidadeTotal", SessaoCarrinho.carrinho(request.getSession()).getQuantidadeTotal());
        request.getRequestDispatcher("/WEB-INF/views/produtos.jsp").forward(request, response);
    }
}

package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.CarrinhoDAO;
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
    private final CarrinhoDAO carrinhos = new CarrinhoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String chave = SessaoCarrinho.chave(request.getSession());
        request.setAttribute("produtos", produtos.listarTodos());
        request.setAttribute("quantidadeTotal", carrinhos.quantidadeTotal(chave));
        request.getRequestDispatcher("/WEB-INF/views/produtos.jsp").forward(request, response);
    }
}

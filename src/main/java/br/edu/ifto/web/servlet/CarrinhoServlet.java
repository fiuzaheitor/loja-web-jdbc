package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.CarrinhoDAO;
import br.edu.ifto.web.model.ItemCarrinho;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/carrinho")
public class CarrinhoServlet extends HttpServlet {
    private final CarrinhoDAO carrinhos = new CarrinhoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<ItemCarrinho> itens = carrinhos.listar(SessaoCarrinho.chave(request.getSession()));
        long quantidade = 0;
        BigDecimal total = BigDecimal.ZERO;
        for (ItemCarrinho item : itens) {
            quantidade += item.getQuantidade();
            total = total.add(item.getSubtotal());
        }
        request.setAttribute("itens", itens);
        request.setAttribute("quantidadeTotal", quantidade);
        request.setAttribute("valorTotal", total);
        request.getRequestDispatcher("/WEB-INF/views/carrinho.jsp").forward(request, response);
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) {
        HttpSession sessao = request.getSession();
        synchronized (sessao) {
            carrinhos.limpar(SessaoCarrinho.chave(sessao));
        }
        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}

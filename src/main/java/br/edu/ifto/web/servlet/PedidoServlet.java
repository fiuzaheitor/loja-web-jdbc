package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.PedidoDAO;
import br.edu.ifto.web.model.Carrinho;
import br.edu.ifto.web.model.Usuario;
import java.io.IOException;
import java.math.BigDecimal;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/pedidos")
public class PedidoServlet extends HttpServlet {
    private final PedidoDAO pedidos = new PedidoDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession sessao = request.getSession();
        Usuario usuario = (Usuario) sessao.getAttribute("usuarioLogado");
        Carrinho carrinho = SessaoCarrinho.carrinho(sessao);
        synchronized (sessao) {
            if (carrinho.isVazio()) {
                response.sendRedirect(request.getContextPath() + "/carrinho");
                return;
            }
            BigDecimal total = carrinho.getTotal();
            try {
                int pedidoId = pedidos.salvar(usuario.getId(), carrinho.getItens(), total);
                carrinho.limpar();
                request.setAttribute("pedidoId", pedidoId);
                request.setAttribute("valorTotal", total);
            } catch (IllegalStateException e) {
                log("Falha ao gravar o pedido", e);
                request.setAttribute("erroPedido", true);
                CheckoutServlet.mostrar(request, carrinho);
            }
        }
        String pagina = request.getAttribute("erroPedido") == null ? "pedido-confirmado.jsp" : "checkout.jsp";
        request.getRequestDispatcher("/WEB-INF/views/" + pagina).forward(request, response);
    }
}

package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.CarrinhoDAO;
import br.edu.ifto.web.dao.UsuarioDAO;
import br.edu.ifto.web.model.Usuario;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private final UsuarioDAO usuarios = new UsuarioDAO();
    private final CarrinhoDAO carrinhos = new CarrinhoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (request.getSession().getAttribute("usuarioLogado") != null) {
            response.sendRedirect(request.getContextPath() + "/");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        Usuario usuario = usuarios.autenticar(request.getParameter("email"), request.getParameter("senha"));
        if (usuario == null) {
            request.setAttribute("erroLogin", true);
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            return;
        }

        HttpSession sessao = request.getSession();
        synchronized (sessao) {
            if (sessao.getAttribute("usuarioLogado") == null) {
                String conta = "usuario-" + usuario.getId();
                carrinhos.juntar(SessaoCarrinho.chave(sessao), conta);
                request.changeSessionId();
                sessao.setAttribute("carrinho", conta);
                sessao.setAttribute("usuarioLogado", usuario);
            }
        }
        response.sendRedirect(request.getContextPath() + "/");
    }
}

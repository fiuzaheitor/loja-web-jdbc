package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.CarrinhoDAO;
import java.util.UUID;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

@WebListener
public class SessaoCarrinho implements HttpSessionListener {
    @Override
    public void sessionCreated(HttpSessionEvent evento) {
        evento.getSession().setAttribute("carrinho", UUID.randomUUID().toString());
    }

    static String chave(HttpSession sessao) {
        return (String) sessao.getAttribute("carrinho");
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent evento) {
        HttpSession sessao = evento.getSession();
        if (sessao.getAttribute("usuarioLogado") == null) {
            new CarrinhoDAO().limpar(chave(sessao));
        }
    }
}

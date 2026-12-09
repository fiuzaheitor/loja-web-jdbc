package br.edu.ifto.web.servlet;

import br.edu.ifto.web.model.Carrinho;
import javax.servlet.http.HttpSession;

final class SessaoCarrinho {
    private SessaoCarrinho() {
    }

    static Carrinho carrinho(HttpSession sessao) {
        synchronized (sessao) {
            Carrinho carrinho = (Carrinho) sessao.getAttribute("carrinho");
            if (carrinho == null) {
                carrinho = new Carrinho();
                sessao.setAttribute("carrinho", carrinho);
            }
            return carrinho;
        }
    }
}

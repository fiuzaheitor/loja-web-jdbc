package br.edu.ifto.web.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Carrinho implements Serializable {
    private final Map<Integer, ItemCarrinho> itens = new LinkedHashMap<>();

    public void adicionar(Produto produto) {
        ItemCarrinho item = itens.get(produto.getId());
        if (item == null) {
            itens.put(produto.getId(), new ItemCarrinho(produto, 1));
        } else {
            item.somar(1);
        }
    }

    public void remover(int produtoId) {
        itens.remove(produtoId);
    }

    public void limpar() {
        itens.clear();
    }

    public List<ItemCarrinho> getItens() {
        return new ArrayList<>(itens.values());
    }

    public boolean isVazio() {
        return itens.isEmpty();
    }

    public int getQuantidadeTotal() {
        int quantidade = 0;
        for (ItemCarrinho item : itens.values()) {
            quantidade += item.getQuantidade();
        }
        return quantidade;
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (ItemCarrinho item : itens.values()) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }
}

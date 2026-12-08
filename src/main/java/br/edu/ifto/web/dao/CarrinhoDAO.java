package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.ItemCarrinho;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CarrinhoDAO {
    public List<ItemCarrinho> listar(String carrinho) {
        String sql = "SELECT p.id, p.nome, p.descricao, p.preco, p.icone, i.quantidade "
                + "FROM carrinho_itens i JOIN produtos p ON p.id = i.produto_id "
                + "WHERE i.carrinho = ? ORDER BY p.id";
        try (Connection con = ConnectionFactory.abrir();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, carrinho);
            try (ResultSet rs = stmt.executeQuery()) {
                List<ItemCarrinho> itens = new ArrayList<>();
                while (rs.next()) {
                    itens.add(new ItemCarrinho(ProdutoDAO.lerProduto(rs), rs.getInt("quantidade")));
                }
                return itens;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao consultar o carrinho", e);
        }
    }

    public long quantidadeTotal(String carrinho) {
        String sql = "SELECT COALESCE(SUM(quantidade), 0) FROM carrinho_itens WHERE carrinho = ?";
        try (Connection con = ConnectionFactory.abrir();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, carrinho);
            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();
                return rs.getLong(1);
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao contar os itens", e);
        }
    }

    public boolean adicionar(String carrinho, int produtoId) {
        String sql = "INSERT INTO carrinho_itens (carrinho, produto_id, quantidade) "
                + "SELECT ?, id, 1 FROM produtos WHERE id = ? "
                + "ON CONFLICT (carrinho, produto_id) DO UPDATE "
                + "SET quantidade = carrinho_itens.quantidade + 1";
        return alterarItem(sql, carrinho, produtoId) == 1;
    }

    public void remover(String carrinho, int produtoId) {
        alterarItem("DELETE FROM carrinho_itens WHERE carrinho = ? AND produto_id = ?", carrinho, produtoId);
    }

    private int alterarItem(String sql, String carrinho, int produtoId) {
        try (Connection con = ConnectionFactory.abrir();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, carrinho);
            stmt.setInt(2, produtoId);
            return stmt.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao alterar o item do carrinho", e);
        }
    }

    public void limpar(String carrinho) {
        try (Connection con = ConnectionFactory.abrir();
             PreparedStatement stmt = con.prepareStatement("DELETE FROM carrinho_itens WHERE carrinho = ?")) {
            stmt.setString(1, carrinho);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao limpar o carrinho", e);
        }
    }

    public void juntar(String visitante, String conta) {
        String sql = "WITH itens AS (DELETE FROM carrinho_itens WHERE carrinho = ? "
                + "RETURNING produto_id, quantidade) "
                + "INSERT INTO carrinho_itens (carrinho, produto_id, quantidade) "
                + "SELECT ?, produto_id, quantidade FROM itens ORDER BY produto_id "
                + "ON CONFLICT (carrinho, produto_id) DO UPDATE "
                + "SET quantidade = carrinho_itens.quantidade + EXCLUDED.quantidade";
        try (Connection con = ConnectionFactory.abrir();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, visitante);
            stmt.setString(2, conta);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao reunir os carrinhos", e);
        }
    }
}

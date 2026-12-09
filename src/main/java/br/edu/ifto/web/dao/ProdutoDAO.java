package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    public List<Produto> listarAtivos() {
        String sql = "SELECT id, nome, descricao, preco, icone FROM produto WHERE ativo ORDER BY id";
        try (Connection con = ConnectionFactory.abrir();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            List<Produto> produtos = new ArrayList<>();
            while (rs.next()) {
                produtos.add(lerProduto(rs));
            }
            return produtos;
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar os produtos", e);
        }
    }

    public Produto buscarAtivo(int id) {
        String sql = "SELECT id, nome, descricao, preco, icone FROM produto WHERE id = ? AND ativo";
        try (Connection con = ConnectionFactory.abrir();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? lerProduto(rs) : null;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao consultar o produto", e);
        }
    }

    private static Produto lerProduto(ResultSet rs) throws SQLException {
        return new Produto(rs.getInt("id"), rs.getString("nome"), rs.getString("descricao"),
                rs.getBigDecimal("preco"), rs.getString("icone"));
    }
}

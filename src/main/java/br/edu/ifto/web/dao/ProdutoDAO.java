package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    public List<Produto> listarTodos() {
        String sql = "SELECT id, nome, descricao, preco, icone FROM produtos ORDER BY id";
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

    static Produto lerProduto(ResultSet rs) throws SQLException {
        return new Produto(rs.getInt("id"), rs.getString("nome"), rs.getString("descricao"),
                rs.getBigDecimal("preco"), rs.getString("icone"));
    }
}

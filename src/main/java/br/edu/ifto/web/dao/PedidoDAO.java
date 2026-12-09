package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.ItemCarrinho;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PedidoDAO {
    public int salvar(int usuarioId, List<ItemCarrinho> itens, BigDecimal total) {
        String sqlPedido = "INSERT INTO pedido (usuario_id, total) VALUES (?, ?) RETURNING id";
        String sqlItem = "INSERT INTO pedido_item (pedido_id, produto_id, quantidade, preco_unitario) "
                + "VALUES (?, ?, ?, ?)";
        try (Connection con = ConnectionFactory.abrir()) {
            con.setAutoCommit(false);
            try (PreparedStatement pedido = con.prepareStatement(sqlPedido);
                 PreparedStatement item = con.prepareStatement(sqlItem)) {
                pedido.setInt(1, usuarioId);
                pedido.setBigDecimal(2, total);
                int pedidoId;
                try (ResultSet rs = pedido.executeQuery()) {
                    rs.next();
                    pedidoId = rs.getInt(1);
                }
                for (ItemCarrinho itemCarrinho : itens) {
                    item.setInt(1, pedidoId);
                    item.setInt(2, itemCarrinho.getProduto().getId());
                    item.setInt(3, itemCarrinho.getQuantidade());
                    item.setBigDecimal(4, itemCarrinho.getProduto().getPreco());
                    item.addBatch();
                }
                item.executeBatch();
                con.commit();
                return pedidoId;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao gravar o pedido", e);
        }
    }
}

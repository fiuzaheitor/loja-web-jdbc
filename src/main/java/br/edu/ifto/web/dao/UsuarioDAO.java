package br.edu.ifto.web.dao;

import br.edu.ifto.web.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {
    public Usuario autenticar(String email, String senha) {
        String sql = "SELECT id, nome, email FROM usuarios "
                + "WHERE email = lower(trim(?)) AND senha_hash = crypt(?, senha_hash)";
        try (Connection con = ConnectionFactory.abrir();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, email);
            stmt.setString(2, senha);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Usuario(rs.getInt("id"), rs.getString("nome"), rs.getString("email"));
                }
                return null;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao consultar o usuário", e);
        }
    }
}

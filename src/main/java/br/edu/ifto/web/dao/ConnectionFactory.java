package br.edu.ifto.web.dao;

import java.sql.Connection;
import java.sql.SQLException;
import org.postgresql.ds.PGSimpleDataSource;

public class ConnectionFactory {
    private static final PGSimpleDataSource banco = new PGSimpleDataSource();

    static {
        String host = env("DB_HOST", "localhost");
        String porta = env("DB_PORT", "5432");
        banco.setURL("jdbc:postgresql://" + host + ":" + porta + "/" + env("DB_NAME", "loja"));
        banco.setUser(env("DB_USER", "loja"));
        banco.setPassword(env("DB_PASSWORD", "loja_local"));
    }

    private static String env(String nome, String padrao) {
        String valor = System.getenv(nome);
        return valor == null || valor.isBlank() ? padrao : valor;
    }

    public static Connection abrir() throws SQLException {
        return banco.getConnection();
    }
}

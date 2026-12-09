package br.edu.ifto.web.listener;

import br.edu.ifto.web.dao.ConnectionFactory;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

public class InicializacaoListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent evento) {
        ServletContext contexto = evento.getServletContext();
        contexto.setAttribute("inicioAplicacao", new Date());
        contexto.setAttribute("sessoesAtivas", new AtomicInteger());

        try (Connection con = ConnectionFactory.abrir()) {
            if (con.isValid(5)) {
                contexto.log("Conexão com o PostgreSQL verificada.");
            } else {
                contexto.log("O PostgreSQL não respondeu ao teste de conexão.");
            }
        } catch (SQLException e) {
            contexto.log("Falha ao conectar no PostgreSQL durante a inicialização.", e);
        }
    }
}

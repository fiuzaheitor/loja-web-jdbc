package br.edu.ifto.web.listener;

import java.util.concurrent.atomic.AtomicInteger;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

public class SessaoListener implements HttpSessionListener {
    @Override
    public void sessionCreated(HttpSessionEvent evento) {
        contador(evento).incrementAndGet();
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent evento) {
        contador(evento).updateAndGet(valor -> Math.max(0, valor - 1));
    }

    private static AtomicInteger contador(HttpSessionEvent evento) {
        return (AtomicInteger) evento.getSession().getServletContext().getAttribute("sessoesAtivas");
    }
}

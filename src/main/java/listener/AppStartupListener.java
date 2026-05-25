package listener;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import util.MigrationRunner;

import java.util.logging.Logger;

/**
 * Listener chamado pelo Tomcat ao subir o contexto da aplicacao.
 *
 * Dispara as migrations Flyway antes que qualquer Servlet receba requisicao,
 * garantindo que o schema esteja criado e populado.
 */
@WebListener
public class AppStartupListener implements ServletContextListener {

    private static final Logger LOG = Logger.getLogger(AppStartupListener.class.getName());

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        LOG.info("[AppStartup] Aplicacao iniciando - executando migrations...");
        MigrationRunner.executar();
        LOG.info("[AppStartup] Aplicacao pronta para receber requisicoes.");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        LOG.info("[AppStartup] Aplicacao encerrando.");
    }
}

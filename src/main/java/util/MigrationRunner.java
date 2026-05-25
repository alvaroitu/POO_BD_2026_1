package util;

import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.output.MigrateResult;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Executor de migrations via Flyway-core (standalone, sem Spring).
 *
 * Le os arquivos em src/main/resources/db/migration (V1__..., V2__...)
 * e aplica em ordem, controlando estado via tabela flyway_schema_history.
 */
public final class MigrationRunner {

    private static final Logger LOG = Logger.getLogger(MigrationRunner.class.getName());

    private MigrationRunner() {}

    public static void executar() {
        try {
            Flyway flyway = Flyway.configure()
                    .dataSource(ConexaoDB.getUrl(), ConexaoDB.getUsuario(), ConexaoDB.getSenha())
                    .locations("classpath:db/migration")
                    .baselineOnMigrate(true)
                    .load();

            MigrateResult resultado = flyway.migrate();
            LOG.info("Flyway aplicou " + resultado.migrationsExecuted
                    + " migration(s). Versao atual: " + resultado.targetSchemaVersion);
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Falha ao executar migrations Flyway", e);
            throw new RuntimeException("Falha ao executar migrations: " + e.getMessage(), e);
        }
    }
}

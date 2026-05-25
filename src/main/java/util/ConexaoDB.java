package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe utilitaria para obter conexoes JDBC com o MySQL.
 *
 * Mantida didatica: usa DriverManager direto, sem pool (HikariCP/Tomcat JNDI).
 * Em producao real, usariamos um connection pool.
 */
public final class ConexaoDB {

    private static final String URL =
            "jdbc:mysql://127.0.0.1:3306/crudforstudents"
            + "?useSSL=false"
            + "&serverTimezone=UTC"
            + "&allowPublicKeyRetrieval=true"
            + "&useUnicode=true"
            + "&characterEncoding=UTF-8";

    private static final String USUARIO = "root";
    private static final String SENHA   = "root";

    private ConexaoDB() {
        // construtor privado - classe utilitaria nao deve ser instanciada
    }

    /**
     * Retorna uma nova conexao com o banco. O chamador eh responsavel
     * por fechar a conexao (preferencialmente em bloco try-with-resources).
     */
    public static Connection obter() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    /** URL JDBC usada pelo Flyway nas migrations. */
    public static String getUrl()     { return URL; }
    public static String getUsuario() { return USUARIO; }
    public static String getSenha()   { return SENHA; }
}

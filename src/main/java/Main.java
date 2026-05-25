import org.apache.catalina.Context;
import org.apache.catalina.WebResourceRoot;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.webresources.DirResourceSet;
import org.apache.catalina.webresources.StandardRoot;

import java.awt.Desktop;
import java.io.File;
import java.net.URI;

/**
 * Ponto de entrada da aplicacao usando TOMCAT EMBUTIDO.
 *
 * Vantagem para a aula: o aluno nao precisa instalar Tomcat externo
 * nem ter IntelliJ Ultimate. Basta clicar em Run nesta classe.
 *
 * O que esse codigo faz:
 *   1. Cria uma instancia do Tomcat embed na porta 8080
 *   2. Aponta para a pasta src/main/webapp (HTML/CSS/JS)
 *   3. Aponta para target/classes (Servlets compilados, lidos via @WebServlet)
 *   4. Sobe o servidor e abre o navegador automaticamente
 *
 * Para parar: clique no botao vermelho de Stop no IntelliJ (ou Ctrl+C no terminal).
 */
public class Main {

    private static final int PORTA = 8080;
    // Contexto da aplicacao -> URLs ficam http://localhost:8080/sistema-crud-students/...
    private static final String CONTEXTO = "/sistema-crud-students";

    public static void main(String[] args) throws Exception {

        // -----------------------------------------------------------------
        // 1) Resolver caminhos relativos ao diretorio do projeto.
        //    Quando rodando pela IDE ou pelo Maven, o CWD eh a raiz do projeto.
        // -----------------------------------------------------------------
        File raiz = new File(".").getCanonicalFile();
        File webappDir = new File(raiz, "src/main/webapp");
        File classesDir = new File(raiz, "target/classes");

        if (!webappDir.isDirectory()) {
            throw new IllegalStateException(
                "Pasta nao encontrada: " + webappDir.getAbsolutePath() +
                "\nRode a partir da raiz do projeto.");
        }
        if (!classesDir.isDirectory()) {
            throw new IllegalStateException(
                "Pasta nao encontrada: " + classesDir.getAbsolutePath() +
                "\nCompile o projeto primeiro (Build > Build Project).");
        }

        // -----------------------------------------------------------------
        // 2) Configurar e iniciar o Tomcat embutido
        // -----------------------------------------------------------------
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(PORTA);
        tomcat.setBaseDir(new File(raiz, "target/tomcat-base").getAbsolutePath());
        tomcat.getConnector(); // obriga inicializacao do conector HTTP

        // Adiciona o contexto da aplicacao apontando para o webapp/
        Context ctx = tomcat.addWebapp(CONTEXTO, webappDir.getAbsolutePath());

        // Aponta o Tomcat para os .class compilados em target/classes
        // (assim ele encontra os Servlets anotados com @WebServlet
        //  e o AppStartupListener anotado com @WebListener)
        WebResourceRoot resources = new StandardRoot(ctx);
        resources.addPreResources(new DirResourceSet(
                resources,
                "/WEB-INF/classes",
                classesDir.getAbsolutePath(),
                "/"));
        ctx.setResources(resources);

        tomcat.start();

        String url = "http://localhost:" + PORTA + CONTEXTO + "/";
        System.out.println();
        System.out.println("===========================================================");
        System.out.println(" Sistema CRUD Students rodando em:");
        System.out.println("   " + url);
        System.out.println(" Pressione o botao Stop (quadrado vermelho) para encerrar.");
        System.out.println("===========================================================");
        System.out.println();

        // Abre o navegador automaticamente (best-effort, ignora se nao puder)
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(url));
            }
        } catch (Exception ignored) { /* sem navegador disponivel */ }

        // Bloqueia a thread principal mantendo o Tomcat no ar
        tomcat.getServer().await();
    }
}

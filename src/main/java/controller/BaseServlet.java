package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Servlet base com utilidades comuns - HERANCA aplicada na camada controller.
 *
 * Centraliza:
 *  - Forward para JSPs internos em /WEB-INF/views/
 *  - Redirect com mensagem flash via parametro na URL
 *  - Conversao segura de string para int
 *
 * Cada Servlet concreto (ClienteServlet, ProdutoServlet, ...) herda dessa
 * classe e foca apenas na logica de cada acao.
 */
public abstract class BaseServlet extends HttpServlet {

    /**
     * Faz forward para um JSP em /WEB-INF/views/.
     * Ex: forward(req, resp, "/clientes/lista.jsp")
     *  -> renderiza /WEB-INF/views/clientes/lista.jsp
     */
    protected void forward(HttpServletRequest req, HttpServletResponse resp, String view)
            throws ServletException, IOException {
        RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views" + view);
        rd.forward(req, resp);
    }

    /**
     * Redireciona para uma URL relativa ao context path, anexando uma
     * mensagem flash que sera exibida pela proxima pagina (via query string).
     */
    protected void redirectComMensagem(HttpServletResponse resp, String urlRelativa,
                                       String tipo, String mensagem) throws IOException {
        String separador = urlRelativa.contains("?") ? "&" : "?";
        String msgUrl = java.net.URLEncoder.encode(mensagem, java.nio.charset.StandardCharsets.UTF_8);
        resp.sendRedirect(urlRelativa + separador + "msg=" + msgUrl + "&tipo=" + tipo);
    }

    /** Converte string para int; -1 se invalida. */
    protected int parseIntSeguro(String s) {
        if (s == null) return -1;
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

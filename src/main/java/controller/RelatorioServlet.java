package controller;

import dao.RelatorioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;

/**
 * Servlet de relatorios. Cada relatorio tem seu proprio "r" no parametro.
 *
 *   /relatorios            -> menu
 *   /relatorios?r=1        -> R1 (JOIN)
 *   /relatorios?r=2&...    -> R2 (LIKE, com parametros opcionais)
 *   ...
 *   /relatorios?r=7&...    -> R7 (HAVING SUM)
 */
@WebServlet(name = "RelatorioServlet", urlPatterns = {"/relatorios"})
public class RelatorioServlet extends BaseServlet {

    private final RelatorioDAO dao = new RelatorioDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String r = req.getParameter("r");
        if (r == null || r.isBlank()) {
            forward(req, resp, "/relatorios/menu.jsp");
            return;
        }

        try {
            switch (r) {
                case "1" -> {
                    req.setAttribute("linhas", dao.pedidosDetalhados());
                    forward(req, resp, "/relatorios/r1.jsp");
                }
                case "2" -> {
                    String nome   = req.getParameter("nome");
                    String cidade = req.getParameter("cidade");
                    boolean fezBusca = nome != null || cidade != null;
                    if (fezBusca) {
                        req.setAttribute("linhas", dao.buscarClientes(nome, cidade));
                        req.setAttribute("nome",   nome   == null ? "" : nome);
                        req.setAttribute("cidade", cidade == null ? "" : cidade);
                    }
                    forward(req, resp, "/relatorios/r2.jsp");
                }
                case "3" -> {
                    String categoria = req.getParameter("categoria");
                    BigDecimal min = parseDecimal(req.getParameter("precoMin"));
                    BigDecimal max = parseDecimal(req.getParameter("precoMax"));
                    boolean fezBusca = categoria != null || min != null || max != null;
                    if (fezBusca) {
                        req.setAttribute("linhas", dao.buscarProdutos(categoria, min, max));
                        req.setAttribute("categoria", categoria == null ? "" : categoria);
                        req.setAttribute("precoMin",  min == null ? "0"    : min.toPlainString());
                        req.setAttribute("precoMax",  max == null ? "5000" : max.toPlainString());
                    }
                    forward(req, resp, "/relatorios/r3.jsp");
                }
                case "4" -> {
                    String ini = req.getParameter("inicio");
                    String fim = req.getParameter("fim");
                    if (ini != null && fim != null && !ini.isBlank() && !fim.isBlank()) {
                        Date dIni = Date.valueOf(LocalDate.parse(ini));
                        Date dFim = Date.valueOf(LocalDate.parse(fim));
                        req.setAttribute("linhas", dao.pedidosNoPeriodo(dIni, dFim));
                        req.setAttribute("inicio", ini);
                        req.setAttribute("fim",    fim);
                    } else {
                        req.setAttribute("inicio", "2026-01-01");
                        req.setAttribute("fim",    "2026-02-28");
                    }
                    forward(req, resp, "/relatorios/r4.jsp");
                }
                case "5" -> {
                    req.setAttribute("linhas", dao.gastoPorCliente());
                    forward(req, resp, "/relatorios/r5.jsp");
                }
                case "6" -> {
                    String minStr = req.getParameter("minimo");
                    int minimo = (minStr == null || minStr.isBlank()) ? 7 : parseIntSeguro(minStr);
                    if (minimo < 0) minimo = 0;
                    req.setAttribute("linhas", dao.clientesFrequentes(minimo));
                    req.setAttribute("minimo", minimo);
                    forward(req, resp, "/relatorios/r6.jsp");
                }
                case "7" -> {
                    String minStr = req.getParameter("minimo");
                    BigDecimal minimo = (minStr == null || minStr.isBlank())
                            ? new BigDecimal("5000") : parseDecimal(minStr);
                    if (minimo == null) minimo = BigDecimal.ZERO;
                    req.setAttribute("linhas", dao.faturamentoPorCategoria(minimo));
                    req.setAttribute("minimo", minimo.toPlainString());
                    forward(req, resp, "/relatorios/r7.jsp");
                }
                default -> {
                    req.setAttribute("erro", "Relatorio nao encontrado: " + r);
                    forward(req, resp, "/relatorios/menu.jsp");
                }
            }
        } catch (Exception e) {
            req.setAttribute("erro", "Erro ao executar relatorio: " + e.getMessage());
            forward(req, resp, "/relatorios/menu.jsp");
        }
    }

    private BigDecimal parseDecimal(String s) {
        if (s == null || s.isBlank()) return null;
        try { return new BigDecimal(s.replace(",", ".")); }
        catch (NumberFormatException e) { return null; }
    }
}

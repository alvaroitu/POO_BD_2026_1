package controller;

import dao.ProdutoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Produto;

import java.io.IOException;
import java.math.BigDecimal;

@WebServlet(name = "ProdutoServlet", urlPatterns = {"/produtos"})
public class ProdutoServlet extends BaseServlet {

    private final ProdutoDAO dao = new ProdutoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String acao = req.getParameter("acao");

        if ("novo".equals(acao)) {
            req.setAttribute("produto", new Produto());
            forward(req, resp, "/produtos/form.jsp");

        } else if ("editar".equals(acao)) {
            int id = parseIntSeguro(req.getParameter("id"));
            Produto p = dao.buscarPorId(id);
            if (p == null) {
                redirectComMensagem(resp, "produtos", "erro", "Produto nao encontrado");
                return;
            }
            req.setAttribute("produto", p);
            forward(req, resp, "/produtos/form.jsp");

        } else {
            req.setAttribute("produtos", dao.listarTodos());
            forward(req, resp, "/produtos/lista.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String acao = req.getParameter("acao");

        if ("excluir".equals(acao)) {
            int id = parseIntSeguro(req.getParameter("id"));
            if (id <= 0) {
                redirectComMensagem(resp, "produtos", "erro", "ID invalido");
                return;
            }
            if (dao.possuiPedidos(id)) {
                redirectComMensagem(resp, "produtos", "erro",
                        "Nao eh possivel excluir: existem pedidos vinculados");
                return;
            }
            dao.excluir(id);
            redirectComMensagem(resp, "produtos", "sucesso", "Produto excluido com sucesso");
            return;
        }

        int id = parseIntSeguro(req.getParameter("id"));
        String nome      = req.getParameter("nome");
        String categoria = req.getParameter("categoria");
        BigDecimal preco = null;
        String precoStr  = req.getParameter("preco");
        if (precoStr != null && !precoStr.isBlank()) {
            try { preco = new BigDecimal(precoStr.replace(",", ".")); }
            catch (NumberFormatException e) { /* deixa null - vai falhar a validacao */ }
        }

        Produto p = new Produto();
        if (id > 0) p.setId(id);
        p.setNome(nome);
        p.setPreco(preco);
        p.setCategoria(categoria);

        if (!p.validar()) {
            redirectComMensagem(resp, "produtos", "erro", "Dados invalidos");
            return;
        }

        if (id > 0) {
            dao.atualizar(p);
            redirectComMensagem(resp, "produtos", "sucesso", "Produto atualizado");
        } else {
            dao.inserir(p);
            redirectComMensagem(resp, "produtos", "sucesso", "Produto criado");
        }
    }
}

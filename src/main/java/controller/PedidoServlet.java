package controller;

import dao.ClienteDAO;
import dao.PedidoDAO;
import dao.ProdutoDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Pedido;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;

@WebServlet(name = "PedidoServlet", urlPatterns = {"/pedidos"})
public class PedidoServlet extends BaseServlet {

    private final PedidoDAO  dao        = new PedidoDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();
    private final ProdutoDAO produtoDAO = new ProdutoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String acao = req.getParameter("acao");

        if ("novo".equals(acao)) {
            req.setAttribute("pedido", new Pedido());
            req.setAttribute("clientes", clienteDAO.listarTodos());
            req.setAttribute("produtos", produtoDAO.listarTodos());
            forward(req, resp, "/pedidos/form.jsp");

        } else if ("editar".equals(acao)) {
            int id = parseIntSeguro(req.getParameter("id"));
            Pedido p = dao.buscarPorId(id);
            if (p == null) {
                redirectComMensagem(resp, "pedidos", "erro", "Pedido nao encontrado");
                return;
            }
            req.setAttribute("pedido", p);
            req.setAttribute("clientes", clienteDAO.listarTodos());
            req.setAttribute("produtos", produtoDAO.listarTodos());
            forward(req, resp, "/pedidos/form.jsp");

        } else {
            req.setAttribute("pedidos", dao.listarTodos());
            req.setAttribute("clientes", clienteDAO.listarTodos());
            req.setAttribute("produtos", produtoDAO.listarTodos());
            forward(req, resp, "/pedidos/lista.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String acao = req.getParameter("acao");

        if ("excluir".equals(acao)) {
            int id = parseIntSeguro(req.getParameter("id"));
            if (id <= 0) {
                redirectComMensagem(resp, "pedidos", "erro", "ID invalido");
                return;
            }
            dao.excluir(id);
            redirectComMensagem(resp, "pedidos", "sucesso", "Pedido excluido com sucesso");
            return;
        }

        int id           = parseIntSeguro(req.getParameter("id"));
        int clienteId    = parseIntSeguro(req.getParameter("clienteId"));
        int produtoId    = parseIntSeguro(req.getParameter("produtoId"));
        int quantidade   = parseIntSeguro(req.getParameter("quantidade"));

        LocalDate data = null;
        try { data = LocalDate.parse(req.getParameter("data")); }
        catch (Exception e) { /* deixa null - vai falhar a validacao */ }

        BigDecimal valorTotal = null;
        String vtStr = req.getParameter("valorTotal");
        if (vtStr != null && !vtStr.isBlank()) {
            try { valorTotal = new BigDecimal(vtStr.replace(",", ".")); }
            catch (NumberFormatException e) { /* idem */ }
        }

        Pedido p = new Pedido();
        if (id > 0) p.setId(id);
        p.setData(data);
        p.setClienteId(clienteId > 0 ? clienteId : null);
        p.setProdutoId(produtoId > 0 ? produtoId : null);
        p.setQuantidade(quantidade > 0 ? quantidade : null);
        p.setValorTotal(valorTotal);

        if (!p.validar()) {
            redirectComMensagem(resp, "pedidos", "erro", "Dados invalidos");
            return;
        }
        if (!clienteDAO.existePorId(p.getClienteId())) {
            redirectComMensagem(resp, "pedidos", "erro", "Cliente nao existe");
            return;
        }
        if (!produtoDAO.existePorId(p.getProdutoId())) {
            redirectComMensagem(resp, "pedidos", "erro", "Produto nao existe");
            return;
        }

        if (id > 0) {
            dao.atualizar(p);
            redirectComMensagem(resp, "pedidos", "sucesso", "Pedido atualizado");
        } else {
            dao.inserir(p);
            redirectComMensagem(resp, "pedidos", "sucesso", "Pedido criado");
        }
    }
}

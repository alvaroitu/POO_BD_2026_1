package controller;

import dao.ClienteDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Cliente;

import java.io.IOException;

/**
 * Servlet de Clientes - renderiza HTML via forward para JSPs.
 *
 * URLs atendidas:
 *  GET  /clientes                       -> lista
 *  GET  /clientes?acao=novo             -> formulario vazio
 *  GET  /clientes?acao=editar&id=X      -> formulario preenchido
 *  POST /clientes                       -> salvar (cria se id vazio, atualiza se nao)
 *  POST /clientes?acao=excluir&id=X     -> exclui
 */
@WebServlet(name = "ClienteServlet", urlPatterns = {"/clientes"})
public class ClienteServlet extends BaseServlet {

    private final ClienteDAO dao = new ClienteDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String acao = req.getParameter("acao");

        if ("novo".equals(acao)) {
            req.setAttribute("cliente", new Cliente());
            forward(req, resp, "/clientes/form.jsp");

        } else if ("editar".equals(acao)) {
            int id = parseIntSeguro(req.getParameter("id"));
            Cliente c = dao.buscarPorId(id);
            if (c == null) {
                redirectComMensagem(resp, "clientes", "erro", "Cliente nao encontrado");
                return;
            }
            req.setAttribute("cliente", c);
            forward(req, resp, "/clientes/form.jsp");

        } else {
            req.setAttribute("clientes", dao.listarTodos());
            forward(req, resp, "/clientes/lista.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String acao = req.getParameter("acao");

        if ("excluir".equals(acao)) {
            int id = parseIntSeguro(req.getParameter("id"));
            if (id <= 0) {
                redirectComMensagem(resp, "clientes", "erro", "ID invalido");
                return;
            }
            if (dao.possuiPedidos(id)) {
                redirectComMensagem(resp, "clientes", "erro",
                        "Nao eh possivel excluir: existem pedidos vinculados");
                return;
            }
            dao.excluir(id);
            redirectComMensagem(resp, "clientes", "sucesso", "Cliente excluido com sucesso");
            return;
        }

        // Caso padrao: salvar (criar ou atualizar)
        int id = parseIntSeguro(req.getParameter("id"));
        String nome   = req.getParameter("nome");
        String cidade = req.getParameter("cidade");
        Integer idade = null;
        String idadeStr = req.getParameter("idade");
        if (idadeStr != null && !idadeStr.isBlank()) {
            idade = parseIntSeguro(idadeStr);
            if (idade < 0) idade = null;
        }

        Cliente c = new Cliente();
        if (id > 0) c.setId(id);
        c.setNome(nome);
        c.setCidade(cidade);
        c.setIdade(idade);

        if (!c.validar()) {
            redirectComMensagem(resp, "clientes", "erro", "Dados invalidos");
            return;
        }

        if (id > 0) {
            dao.atualizar(c);
            redirectComMensagem(resp, "clientes", "sucesso", "Cliente atualizado");
        } else {
            dao.inserir(c);
            redirectComMensagem(resp, "clientes", "sucesso", "Cliente criado");
        }
    }
}

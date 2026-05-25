<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, model.Pedido, model.Cliente, model.Produto" %>
<%
    Pedido        p        = (Pedido)        request.getAttribute("pedido");
    List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes");
    List<Produto> produtos = (List<Produto>) request.getAttribute("produtos");
    if (p == null) p = new Pedido();
    boolean editar = p.getId() > 0;
    request.setAttribute("tituloPagina", editar ? "Editar Pedido" : "Novo Pedido");
%>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<div class="cabecalho-pagina">
    <h2><%= editar ? "Editar Pedido #" + p.getId() : "Novo Pedido" %></h2>
    <a class="btn-secundario" href="<%= ctx %>/pedidos">Voltar</a>
</div>

<form action="<%= ctx %>/pedidos" method="post" class="formulario">
    <% if (editar) { %>
        <input type="hidden" name="id" value="<%= p.getId() %>">
    <% } %>

    <div class="linha-form">
        <label>Data
            <input type="date" name="data" required
                   value="<%= p.getData() == null ? "" : p.getData() %>">
        </label>
        <label>Cliente
            <select name="clienteId" required>
                <option value="">Selecione...</option>
                <% if (clientes != null) for (Cliente c : clientes) {
                    boolean sel = p.getClienteId() != null && p.getClienteId() == c.getId(); %>
                    <option value="<%= c.getId() %>" <%= sel ? "selected" : "" %>>
                        #<%= c.getId() %> — <%= c.getNome() %>
                    </option>
                <% } %>
            </select>
        </label>
        <label>Produto
            <select name="produtoId" required>
                <option value="">Selecione...</option>
                <% if (produtos != null) for (Produto pr : produtos) {
                    boolean sel = p.getProdutoId() != null && p.getProdutoId() == pr.getId(); %>
                    <option value="<%= pr.getId() %>" <%= sel ? "selected" : "" %>>
                        #<%= pr.getId() %> — <%= pr.getNome() %>
                    </option>
                <% } %>
            </select>
        </label>
    </div>

    <div class="linha-form">
        <label>Quantidade
            <input type="number" name="quantidade" min="1" required
                   value="<%= p.getQuantidade() == null ? "" : p.getQuantidade() %>">
        </label>
        <label>Valor Total
            <input type="number" name="valorTotal" step="0.01" min="0" required
                   value="<%= p.getValorTotal() == null ? "" : p.getValorTotal().toPlainString() %>">
        </label>
    </div>

    <div class="botoes-form">
        <button type="submit" class="btn-primario">Salvar</button>
        <a href="<%= ctx %>/pedidos" class="btn-secundario">Cancelar</a>
    </div>
</form>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.Produto" %>
<%
    Produto p = (Produto) request.getAttribute("produto");
    if (p == null) p = new Produto();
    boolean editar = p.getId() > 0;
    request.setAttribute("tituloPagina", editar ? "Editar Produto" : "Novo Produto");
%>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<div class="cabecalho-pagina">
    <h2><%= editar ? "Editar Produto #" + p.getId() : "Novo Produto" %></h2>
    <a class="btn-secundario" href="<%= ctx %>/produtos">Voltar</a>
</div>

<form action="<%= ctx %>/produtos" method="post" class="formulario">
    <% if (editar) { %>
        <input type="hidden" name="id" value="<%= p.getId() %>">
    <% } %>

    <div class="linha-form">
        <label>Nome
            <input type="text" name="nome" required maxlength="100"
                   value="<%= p.getNome() == null ? "" : p.getNome() %>">
        </label>
        <label>Preço
            <input type="number" name="preco" step="0.01" min="0" required
                   value="<%= p.getPreco() == null ? "" : p.getPreco().toPlainString() %>">
        </label>
        <label>Categoria
            <input type="text" name="categoria" maxlength="50"
                   value="<%= p.getCategoria() == null ? "" : p.getCategoria() %>">
        </label>
    </div>

    <div class="botoes-form">
        <button type="submit" class="btn-primario">Salvar</button>
        <a href="<%= ctx %>/produtos" class="btn-secundario">Cancelar</a>
    </div>
</form>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

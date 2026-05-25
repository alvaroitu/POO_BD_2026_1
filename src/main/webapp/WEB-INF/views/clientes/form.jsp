<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.Cliente" %>
<%
    Cliente c = (Cliente) request.getAttribute("cliente");
    if (c == null) c = new Cliente();
    boolean editar = c.getId() > 0;
    request.setAttribute("tituloPagina", editar ? "Editar Cliente" : "Novo Cliente");
%>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<div class="cabecalho-pagina">
    <h2><%= editar ? "Editar Cliente #" + c.getId() : "Novo Cliente" %></h2>
    <a class="btn-secundario" href="<%= ctx %>/clientes">Voltar</a>
</div>

<form action="<%= ctx %>/clientes" method="post" class="formulario">
    <% if (editar) { %>
        <input type="hidden" name="id" value="<%= c.getId() %>">
    <% } %>

    <div class="linha-form">
        <label>Nome
            <input type="text" name="nome" required maxlength="100"
                   value="<%= c.getNome() == null ? "" : c.getNome() %>">
        </label>
        <label>Cidade
            <input type="text" name="cidade" maxlength="50"
                   value="<%= c.getCidade() == null ? "" : c.getCidade() %>">
        </label>
        <label>Idade
            <input type="number" name="idade" min="0" max="130"
                   value="<%= c.getIdade() == null ? "" : c.getIdade() %>">
        </label>
    </div>

    <div class="botoes-form">
        <button type="submit" class="btn-primario">Salvar</button>
        <a href="<%= ctx %>/clientes" class="btn-secundario">Cancelar</a>
    </div>
</form>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

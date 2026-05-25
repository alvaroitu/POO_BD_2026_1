<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, model.Cliente" %>
<% request.setAttribute("tituloPagina", "Clientes"); %>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<%
    List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes");
%>

<div class="cabecalho-pagina">
    <h2>Clientes</h2>
    <a class="btn-primario" href="<%= ctx %>/clientes?acao=novo">+ Novo Cliente</a>
</div>

<table class="tabela">
    <thead>
        <tr><th>ID</th><th>Nome</th><th>Cidade</th><th>Idade</th><th>Ações</th></tr>
    </thead>
    <tbody>
        <% if (clientes == null || clientes.isEmpty()) { %>
            <tr><td colspan="5" class="vazio">Nenhum cliente cadastrado.</td></tr>
        <% } else {
            for (Cliente c : clientes) { %>
            <tr>
                <td><%= c.getId() %></td>
                <td><%= c.getNome() %></td>
                <td><%= c.getCidade() == null ? "" : c.getCidade() %></td>
                <td><%= c.getIdade() == null ? "-" : c.getIdade() %></td>
                <td>
                    <a class="btn-acao editar" href="<%= ctx %>/clientes?acao=editar&id=<%= c.getId() %>">Editar</a>
                    <form action="<%= ctx %>/clientes" method="post" class="form-inline-acao"
                          onsubmit="return confirm('Excluir cliente #<%= c.getId() %>?');">
                        <input type="hidden" name="acao" value="excluir">
                        <input type="hidden" name="id"   value="<%= c.getId() %>">
                        <button type="submit" class="btn-acao excluir">Excluir</button>
                    </form>
                </td>
            </tr>
        <%  }
        } %>
    </tbody>
</table>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

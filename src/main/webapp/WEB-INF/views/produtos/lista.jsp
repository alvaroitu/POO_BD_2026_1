<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, model.Produto, java.text.NumberFormat, java.util.Locale" %>
<% request.setAttribute("tituloPagina", "Produtos"); %>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<%
    List<Produto> produtos = (List<Produto>) request.getAttribute("produtos");
    NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
%>

<div class="cabecalho-pagina">
    <h2>Produtos</h2>
    <a class="btn-primario" href="<%= ctx %>/produtos?acao=novo">+ Novo Produto</a>
</div>

<table class="tabela">
    <thead>
        <tr><th>ID</th><th>Nome</th><th>Preço</th><th>Categoria</th><th>Ações</th></tr>
    </thead>
    <tbody>
        <% if (produtos == null || produtos.isEmpty()) { %>
            <tr><td colspan="5" class="vazio">Nenhum produto cadastrado.</td></tr>
        <% } else {
            for (Produto p : produtos) { %>
            <tr>
                <td><%= p.getId() %></td>
                <td><%= p.getNome() %></td>
                <td><%= p.getPreco() == null ? "-" : moeda.format(p.getPreco()) %></td>
                <td><%= p.getCategoria() == null ? "" : p.getCategoria() %></td>
                <td>
                    <a class="btn-acao editar" href="<%= ctx %>/produtos?acao=editar&id=<%= p.getId() %>">Editar</a>
                    <form action="<%= ctx %>/produtos" method="post" class="form-inline-acao"
                          onsubmit="return confirm('Excluir produto #<%= p.getId() %>?');">
                        <input type="hidden" name="acao" value="excluir">
                        <input type="hidden" name="id"   value="<%= p.getId() %>">
                        <button type="submit" class="btn-acao excluir">Excluir</button>
                    </form>
                </td>
            </tr>
        <%  }
        } %>
    </tbody>
</table>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

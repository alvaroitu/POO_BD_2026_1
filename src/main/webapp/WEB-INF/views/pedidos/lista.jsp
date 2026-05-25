<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, java.util.Map, java.util.HashMap, model.Pedido, model.Cliente, model.Produto, java.text.NumberFormat, java.util.Locale" %>
<% request.setAttribute("tituloPagina", "Pedidos"); %>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<%
    List<Pedido>  pedidos  = (List<Pedido>)  request.getAttribute("pedidos");
    List<Cliente> clientes = (List<Cliente>) request.getAttribute("clientes");
    List<Produto> produtos = (List<Produto>) request.getAttribute("produtos");

    // Mapas auxiliares para mostrar nome em vez de ID
    Map<Integer, String> mapaCli = new HashMap<>();
    if (clientes != null) for (Cliente c : clientes) mapaCli.put(c.getId(), c.getNome());

    Map<Integer, String> mapaPro = new HashMap<>();
    if (produtos != null) for (Produto pr : produtos) mapaPro.put(pr.getId(), pr.getNome());

    NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
%>

<div class="cabecalho-pagina">
    <h2>Pedidos</h2>
    <a class="btn-primario" href="<%= ctx %>/pedidos?acao=novo">+ Novo Pedido</a>
</div>

<table class="tabela">
    <thead>
        <tr>
            <th>ID</th><th>Data</th><th>Cliente</th><th>Produto</th>
            <th>Qtd</th><th>Total</th><th>Ações</th>
        </tr>
    </thead>
    <tbody>
        <% if (pedidos == null || pedidos.isEmpty()) { %>
            <tr><td colspan="7" class="vazio">Nenhum pedido cadastrado.</td></tr>
        <% } else {
            for (Pedido ped : pedidos) {
                String nomeCli = mapaCli.getOrDefault(ped.getClienteId(), "#" + ped.getClienteId());
                String nomePro = mapaPro.getOrDefault(ped.getProdutoId(), "#" + ped.getProdutoId());
        %>
            <tr>
                <td><%= ped.getId() %></td>
                <td><%= ped.getData() %></td>
                <td><%= nomeCli %></td>
                <td><%= nomePro %></td>
                <td><%= ped.getQuantidade() %></td>
                <td><%= ped.getValorTotal() == null ? "-" : moeda.format(ped.getValorTotal()) %></td>
                <td>
                    <a class="btn-acao editar" href="<%= ctx %>/pedidos?acao=editar&id=<%= ped.getId() %>">Editar</a>
                    <form action="<%= ctx %>/pedidos" method="post" class="form-inline-acao"
                          onsubmit="return confirm('Excluir pedido #<%= ped.getId() %>?');">
                        <input type="hidden" name="acao" value="excluir">
                        <input type="hidden" name="id"   value="<%= ped.getId() %>">
                        <button type="submit" class="btn-acao excluir">Excluir</button>
                    </form>
                </td>
            </tr>
        <%  }
        } %>
    </tbody>
</table>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

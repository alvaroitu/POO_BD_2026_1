<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% request.setAttribute("tituloPagina", "R1 - JOIN"); %>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<div class="cabecalho-pagina">
    <h2>R1 — Pedidos detalhados</h2>
    <a class="btn-secundario" href="<%= ctx %>/relatorios">Voltar</a>
</div>

<div class="descricao-rel">
    Lista todos os pedidos com nome do cliente e do produto.
    <strong>Cláusula em destaque:</strong> <code>INNER JOIN</code>
    entre Pedidos, Clientes e Produtos.
</div>

<%@ include file="/WEB-INF/views/relatorios/_tabela.jsp" %>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

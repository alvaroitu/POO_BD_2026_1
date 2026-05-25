<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% request.setAttribute("tituloPagina", "R5 - GROUP BY"); %>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<div class="cabecalho-pagina">
    <h2>R5 — Gasto total por cliente</h2>
    <a class="btn-secundario" href="<%= ctx %>/relatorios">Voltar</a>
</div>

<div class="descricao-rel">
    Total gasto por cada cliente (incluindo quem nunca comprou).
    <strong>Cláusulas em destaque:</strong>
    <code>LEFT JOIN</code> + <code>GROUP BY</code> + <code>SUM</code>.
</div>

<%@ include file="/WEB-INF/views/relatorios/_tabela.jsp" %>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

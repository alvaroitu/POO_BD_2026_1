<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% request.setAttribute("tituloPagina", "R6 - HAVING COUNT"); %>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<%
    Object min = request.getAttribute("minimo");
    if (min == null) min = 7;
%>

<div class="cabecalho-pagina">
    <h2>R6 — Clientes que fizeram mais de N pedidos</h2>
    <a class="btn-secundario" href="<%= ctx %>/relatorios">Voltar</a>
</div>

<div class="descricao-rel">
    Lista os clientes que fizeram MAIS de N pedidos.
    <strong>Cláusulas em destaque:</strong>
    <code>GROUP BY</code> + <code>HAVING COUNT(*) &gt; ?</code>.
</div>

<form action="<%= ctx %>/relatorios" method="get" class="formulario inline">
    <input type="hidden" name="r" value="6">
    <label>Mínimo de pedidos
        <input type="number" name="minimo" min="0" value="<%= min %>" required>
    </label>
    <button type="submit" class="btn-primario">Buscar</button>
</form>

<%@ include file="/WEB-INF/views/relatorios/_tabela.jsp" %>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

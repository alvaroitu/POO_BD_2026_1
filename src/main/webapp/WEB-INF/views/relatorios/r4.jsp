<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% request.setAttribute("tituloPagina", "R4 - BETWEEN datas"); %>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<%
    String ini = (String) request.getAttribute("inicio");
    String fim = (String) request.getAttribute("fim");
    if (ini == null) ini = "2026-01-01";
    if (fim == null) fim = "2026-02-28";
%>

<div class="cabecalho-pagina">
    <h2>R4 — Pedidos em um intervalo de datas</h2>
    <a class="btn-secundario" href="<%= ctx %>/relatorios">Voltar</a>
</div>

<div class="descricao-rel">
    Pedidos com nome do cliente e do produto, dentro do período informado.
    <strong>Cláusulas em destaque:</strong> <code>BETWEEN</code> (datas) + <code>INNER JOIN</code>.
</div>

<form action="<%= ctx %>/relatorios" method="get" class="formulario inline">
    <input type="hidden" name="r" value="4">
    <label>De
        <input type="date" name="inicio" value="<%= ini %>" required>
    </label>
    <label>Até
        <input type="date" name="fim"    value="<%= fim %>" required>
    </label>
    <button type="submit" class="btn-primario">Buscar</button>
</form>

<%@ include file="/WEB-INF/views/relatorios/_tabela.jsp" %>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

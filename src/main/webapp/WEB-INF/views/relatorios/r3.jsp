<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% request.setAttribute("tituloPagina", "R3 - BETWEEN preço"); %>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<%
    String cat = (String) request.getAttribute("categoria");
    String min = (String) request.getAttribute("precoMin");
    String max = (String) request.getAttribute("precoMax");
    if (cat == null) cat = "";
    if (min == null) min = "0";
    if (max == null) max = "5000";
%>

<div class="cabecalho-pagina">
    <h2>R3 — Produtos por categoria + faixa de preço</h2>
    <a class="btn-secundario" href="<%= ctx %>/relatorios">Voltar</a>
</div>

<div class="descricao-rel">
    Filtra produtos por categoria + faixa de preço.
    <strong>Cláusulas em destaque:</strong> <code>WHERE</code> + <code>BETWEEN</code> (decimal).
</div>

<form action="<%= ctx %>/relatorios" method="get" class="formulario inline">
    <input type="hidden" name="r" value="3">
    <label>Categoria
        <input type="text" name="categoria" placeholder="ex: Informática" value="<%= cat %>">
    </label>
    <label>Preço mínimo
        <input type="number" name="precoMin" step="0.01" min="0" value="<%= min %>">
    </label>
    <label>Preço máximo
        <input type="number" name="precoMax" step="0.01" min="0" value="<%= max %>">
    </label>
    <button type="submit" class="btn-primario">Buscar</button>
</form>

<%@ include file="/WEB-INF/views/relatorios/_tabela.jsp" %>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

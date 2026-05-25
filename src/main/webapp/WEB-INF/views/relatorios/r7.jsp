<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% request.setAttribute("tituloPagina", "R7 - HAVING SUM"); %>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<%
    String min = (String) request.getAttribute("minimo");
    if (min == null) min = "5000";
%>

<div class="cabecalho-pagina">
    <h2>R7 — Categorias com faturamento acima de X</h2>
    <a class="btn-secundario" href="<%= ctx %>/relatorios">Voltar</a>
</div>

<div class="descricao-rel">
    Categorias cujo faturamento total ultrapassa o valor informado.
    <strong>Cláusulas em destaque:</strong>
    <code>JOIN</code> + <code>GROUP BY</code> + <code>HAVING SUM(...) &gt; ?</code>.
</div>

<form action="<%= ctx %>/relatorios" method="get" class="formulario inline">
    <input type="hidden" name="r" value="7">
    <label>Faturamento mínimo (R$)
        <input type="number" name="minimo" step="0.01" min="0" value="<%= min %>" required>
    </label>
    <button type="submit" class="btn-primario">Buscar</button>
</form>

<%@ include file="/WEB-INF/views/relatorios/_tabela.jsp" %>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

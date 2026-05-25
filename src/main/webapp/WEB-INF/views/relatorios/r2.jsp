<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% request.setAttribute("tituloPagina", "R2 - LIKE"); %>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<%
    String pNome   = (String) request.getAttribute("nome");
    String pCidade = (String) request.getAttribute("cidade");
    if (pNome == null)   pNome   = "";
    if (pCidade == null) pCidade = "";
%>

<div class="cabecalho-pagina">
    <h2>R2 — Buscar clientes por nome/cidade</h2>
    <a class="btn-secundario" href="<%= ctx %>/relatorios">Voltar</a>
</div>

<div class="descricao-rel">
    Busca clientes por trecho do nome OU cidade.
    <strong>Cláusula em destaque:</strong> <code>LIKE</code> com <code>%termo%</code>.
</div>

<form action="<%= ctx %>/relatorios" method="get" class="formulario inline">
    <input type="hidden" name="r" value="2">
    <label>Nome contém
        <input type="text" name="nome"   placeholder="ex: ana" value="<%= pNome %>">
    </label>
    <label>Cidade contém
        <input type="text" name="cidade" placeholder="ex: são" value="<%= pCidade %>">
    </label>
    <button type="submit" class="btn-primario">Buscar</button>
</form>

<%@ include file="/WEB-INF/views/relatorios/_tabela.jsp" %>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

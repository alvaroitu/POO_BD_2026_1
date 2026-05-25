<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% request.setAttribute("tituloPagina", "Relatórios"); %>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<%
    String erro = (String) request.getAttribute("erro");
%>

<h2>Relatórios SQL</h2>
<p class="subtitulo">Cada relatório exercita uma cláusula da aula de Banco de Dados de 11/05/2026.</p>

<% if (erro != null) { %>
    <div class="alerta alerta-erro"><%= erro %></div>
<% } %>

<div class="cards-relatorios">
    <a class="card-relatorio" href="<%= ctx %>/relatorios?r=1">
        <span class="rel-id">R1</span>
        <h3>Pedidos detalhados</h3>
        <p><code>INNER JOIN</code> entre Pedidos, Clientes e Produtos.</p>
    </a>
    <a class="card-relatorio" href="<%= ctx %>/relatorios?r=2">
        <span class="rel-id">R2</span>
        <h3>Busca de clientes</h3>
        <p><code>LIKE</code> sobre nome e cidade.</p>
    </a>
    <a class="card-relatorio" href="<%= ctx %>/relatorios?r=3">
        <span class="rel-id">R3</span>
        <h3>Produtos por faixa de preço</h3>
        <p><code>WHERE</code> + <code>BETWEEN</code> em valores decimais.</p>
    </a>
    <a class="card-relatorio" href="<%= ctx %>/relatorios?r=4">
        <span class="rel-id">R4</span>
        <h3>Pedidos em período</h3>
        <p><code>BETWEEN</code> em datas + <code>INNER JOIN</code>.</p>
    </a>
    <a class="card-relatorio" href="<%= ctx %>/relatorios?r=5">
        <span class="rel-id">R5</span>
        <h3>Gasto por cliente</h3>
        <p><code>LEFT JOIN</code> + <code>GROUP BY</code> + <code>SUM</code>.</p>
    </a>
    <a class="card-relatorio" href="<%= ctx %>/relatorios?r=6">
        <span class="rel-id">R6</span>
        <h3>Clientes frequentes</h3>
        <p><code>GROUP BY</code> + <code>HAVING COUNT</code>.</p>
    </a>
    <a class="card-relatorio" href="<%= ctx %>/relatorios?r=7">
        <span class="rel-id">R7</span>
        <h3>Faturamento por categoria</h3>
        <p><code>JOIN</code> + <code>GROUP BY</code> + <code>HAVING SUM</code>.</p>
    </a>
</div>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

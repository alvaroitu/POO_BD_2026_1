<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%-- Tela inicial / apresentação do projeto --%>
<% request.setAttribute("tituloPagina", "Início"); %>
<%@ include file="/WEB-INF/views/_layout/header.jsp" %>

<section class="hero">
    <h2>Projeto Didático — CEUNSP</h2>
    <p class="subtitulo">
        Integração das disciplinas <strong>POO (Itu)</strong> e <strong>Banco de Dados (Salto)</strong>
    </p>

    <div class="cards-hero">
        <article class="card-hero">
            <h3>POO</h3>
            <ul>
                <li>Classe abstrata <code>EntidadeBase</code> (herança)</li>
                <li>Interface <code>IRepositorio&lt;T&gt;</code> (polimorfismo)</li>
                <li>DAOs concretos para <em>Cliente</em>, <em>Produto</em>, <em>Pedido</em></li>
                <li>Servlet base com tratamento comum</li>
            </ul>
        </article>
        <article class="card-hero">
            <h3>Banco de Dados</h3>
            <ul>
                <li><strong>JOIN</strong> entre Pedidos x Clientes x Produtos</li>
                <li><strong>LIKE</strong> para busca textual</li>
                <li><strong>BETWEEN</strong> de datas e preços</li>
                <li><strong>GROUP BY</strong> + <strong>HAVING</strong> para agregações</li>
            </ul>
        </article>
        <article class="card-hero">
            <h3>Stack</h3>
            <ul>
                <li>Java 17 + Servlet puro (sem Spring)</li>
                <li>MySQL 8 + Flyway (migrations)</li>
                <li>JSP + CSS externo (sem JS)</li>
                <li>Maven + Tomcat embutido</li>
            </ul>
        </article>
    </div>

    <div class="acoes-hero">
        <a class="btn-primario"   href="<%= request.getContextPath() %>/clientes">Começar pelos Clientes</a>
        <a class="btn-secundario" href="<%= request.getContextPath() %>/relatorios">Ver Relatórios</a>
    </div>
</section>

<%@ include file="/WEB-INF/views/_layout/footer.jsp" %>

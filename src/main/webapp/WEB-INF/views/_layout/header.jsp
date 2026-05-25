<%--
    Header compartilhado por todas as paginas.
    Incluido com: <%@ include file="/WEB-INF/views/_layout/header.jsp" %>

    Expoe:
      - request.attribute "tituloPagina" (opcional) -> aparece no <title>
      - request.parameter "msg" e "tipo" (opcional) -> mensagem flash
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String tituloPagina = (String) request.getAttribute("tituloPagina");
    if (tituloPagina == null) tituloPagina = "Sistema CRUD Students";

    // mensagem flash via query string (?msg=...&tipo=sucesso|erro)
    String msg  = request.getParameter("msg");
    String tipo = request.getParameter("tipo");
    String ctx  = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= tituloPagina %> - CEUNSP</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap">
    <link rel="stylesheet" href="<%= ctx %>/css/style.css">
</head>
<body>

<header class="topo">
    <div class="topo-inner">
        <h1 class="logo"><a href="<%= ctx %>/">CRUD<span>Students</span></a></h1>
        <nav class="menu">
            <a class="nav-btn" href="<%= ctx %>/">Início</a>
            <a class="nav-btn" href="<%= ctx %>/clientes">Clientes</a>
            <a class="nav-btn" href="<%= ctx %>/produtos">Produtos</a>
            <a class="nav-btn" href="<%= ctx %>/pedidos">Pedidos</a>
            <a class="nav-btn" href="<%= ctx %>/relatorios">Relatórios</a>
        </nav>
    </div>
</header>

<main class="conteudo">

<% if (msg != null && !msg.isEmpty()) { %>
    <div class="alerta <%= "erro".equals(tipo) ? "alerta-erro" : "alerta-sucesso" %>">
        <%= msg %>
    </div>
<% } %>

<%--
    Fragmento reutilizavel que renderiza uma List<Map<String,Object>>
    como tabela HTML. Cada relatorio inclui esse fragmento depois de
    executar sua query.
--%>
<%@ page import="java.util.List, java.util.Map, java.text.NumberFormat, java.util.Locale, java.math.BigDecimal, java.math.RoundingMode" %>
<%
    List<Map<String, Object>> linhas =
            (List<Map<String, Object>>) request.getAttribute("linhas");
    NumberFormat moeda = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
%>
<% if (linhas == null) { %>
    <%-- nada a renderizar ainda (form sem submit) --%>
<% } else if (linhas.isEmpty()) { %>
    <p class="vazio">Sem resultados.</p>
<% } else { %>
    <table class="tabela-resultado">
        <thead>
            <tr>
            <% for (String coluna : linhas.get(0).keySet()) { %>
                <th><%= coluna %></th>
            <% } %>
            </tr>
        </thead>
        <tbody>
        <% for (Map<String, Object> linha : linhas) { %>
            <tr>
            <% for (Map.Entry<String, Object> celula : linha.entrySet()) {
                String chave  = celula.getKey().toLowerCase();
                Object valor  = celula.getValue();
                String texto  = valor == null ? "-" : String.valueOf(valor);
                boolean ehMoeda = (valor instanceof Number || valor instanceof BigDecimal)
                        && (chave.contains("total") || chave.contains("valor")
                            || chave.contains("faturamento") || chave.contains("gasto")
                            || chave.contains("preco"));
                if (ehMoeda) {
                    BigDecimal bd = (valor instanceof BigDecimal)
                            ? (BigDecimal) valor
                            : new BigDecimal(String.valueOf(valor));
                    texto = moeda.format(bd.setScale(2, RoundingMode.HALF_UP));
                }
            %>
                <td><%= texto %></td>
            <% } %>
            </tr>
        <% } %>
        </tbody>
    </table>
<% } %>

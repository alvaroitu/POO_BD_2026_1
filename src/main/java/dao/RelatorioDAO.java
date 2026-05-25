package dao;

import util.ConexaoDB;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * DAO especializado em consultas para a tela de Relatorios.
 *
 * Cada metodo demonstra explicitamente uma clausula SQL exigida pela
 * aula de Banco de Dados de 11/05/2026:
 *
 *   R1 - INNER JOIN
 *   R2 - LIKE + WHERE
 *   R3 - WHERE + BETWEEN (decimal)
 *   R4 - BETWEEN (datas) + JOIN
 *   R5 - LEFT JOIN + GROUP BY + SUM
 *   R6 - GROUP BY + HAVING (COUNT)
 *   R7 - JOIN + GROUP BY + HAVING (SUM)
 *
 * Todos os resultados sao retornados como List<Map<String,Object>>
 * para que possam ser serializados em JSON sem precisar de uma classe DTO
 * por relatorio.
 */
public class RelatorioDAO {

    // =================================================================
    // R1 - Pedidos detalhados com nome do cliente e do produto
    // Clausula em destaque: INNER JOIN (duas vezes)
    // =================================================================
    public List<Map<String, Object>> pedidosDetalhados() {
        String sql =
            "SELECT p.ID AS pedidoId, p.Data, " +
            "       c.ID AS clienteId, c.Nome AS clienteNome, c.Cidade, " +
            "       pr.ID AS produtoId, pr.Nome AS produtoNome, pr.Categoria, " +
            "       p.Quantidade, p.ValorTotal " +
            "FROM Pedidos p " +
            "INNER JOIN Clientes c  ON c.ID  = p.ClienteID " +    // JOIN 1
            "INNER JOIN Produtos pr ON pr.ID = p.ProdutoID " +    // JOIN 2
            "ORDER BY p.Data, p.ID";
        return executar(sql);
    }

    // =================================================================
    // R2 - Buscar clientes por trecho do nome OU cidade
    // Clausula em destaque: LIKE
    // =================================================================
    public List<Map<String, Object>> buscarClientes(String termoNome, String termoCidade) {
        String sql =
            "SELECT ID, Nome, Cidade, Idade " +
            "FROM Clientes " +
            "WHERE (? = '' OR Nome   LIKE ?) " +
            "  AND (? = '' OR Cidade LIKE ?) " +
            "ORDER BY Nome";
        String tN = termoNome   == null ? "" : termoNome.trim();
        String tC = termoCidade == null ? "" : termoCidade.trim();
        try (Connection conn = ConexaoDB.obter();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tN);
            ps.setString(2, "%" + tN + "%");
            ps.setString(3, tC);
            ps.setString(4, "%" + tC + "%");
            try (ResultSet rs = ps.executeQuery()) {
                return resultSetParaLista(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro no R2: " + e.getMessage(), e);
        }
    }

    // =================================================================
    // R3 - Buscar produtos por categoria + faixa de preco
    // Clausulas em destaque: WHERE, BETWEEN (decimal)
    // =================================================================
    public List<Map<String, Object>> buscarProdutos(String categoria, BigDecimal precoMin, BigDecimal precoMax) {
        String sql =
            "SELECT ID, Nome, Preco, Categoria " +
            "FROM Produtos " +
            "WHERE (? = '' OR Categoria = ?) " +
            "  AND Preco BETWEEN ? AND ? " +
            "ORDER BY Preco";
        String cat = categoria == null ? "" : categoria.trim();
        BigDecimal min = precoMin == null ? BigDecimal.ZERO       : precoMin;
        BigDecimal max = precoMax == null ? new BigDecimal("999999999") : precoMax;
        try (Connection conn = ConexaoDB.obter();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cat);
            ps.setString(2, cat);
            ps.setBigDecimal(3, min);
            ps.setBigDecimal(4, max);
            try (ResultSet rs = ps.executeQuery()) {
                return resultSetParaLista(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro no R3: " + e.getMessage(), e);
        }
    }

    // =================================================================
    // R4 - Pedidos em um intervalo de datas
    // Clausulas em destaque: BETWEEN (datas) + JOIN
    // =================================================================
    public List<Map<String, Object>> pedidosNoPeriodo(Date inicio, Date fim) {
        String sql =
            "SELECT p.ID AS pedidoId, p.Data, c.Nome AS clienteNome, " +
            "       pr.Nome AS produtoNome, p.Quantidade, p.ValorTotal " +
            "FROM Pedidos p " +
            "INNER JOIN Clientes c  ON c.ID  = p.ClienteID " +
            "INNER JOIN Produtos pr ON pr.ID = p.ProdutoID " +
            "WHERE p.Data BETWEEN ? AND ? " +
            "ORDER BY p.Data";
        try (Connection conn = ConexaoDB.obter();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, inicio);
            ps.setDate(2, fim);
            try (ResultSet rs = ps.executeQuery()) {
                return resultSetParaLista(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro no R4: " + e.getMessage(), e);
        }
    }

    // =================================================================
    // R5 - Total gasto por cliente (inclui clientes SEM pedidos)
    // Clausulas em destaque: LEFT JOIN + GROUP BY + SUM
    // =================================================================
    public List<Map<String, Object>> gastoPorCliente() {
        String sql =
            "SELECT c.ID, c.Nome, c.Cidade, " +
            "       COUNT(p.ID)                  AS qtdPedidos, " +
            "       COALESCE(SUM(p.ValorTotal),0) AS totalGasto " +
            "FROM Clientes c " +
            "LEFT JOIN Pedidos p ON p.ClienteID = c.ID " +
            "GROUP BY c.ID, c.Nome, c.Cidade " +
            "ORDER BY totalGasto DESC";
        return executar(sql);
    }

    // =================================================================
    // R6 - Clientes que fizeram mais de N pedidos
    // Clausulas em destaque: GROUP BY + HAVING (COUNT)
    // =================================================================
    public List<Map<String, Object>> clientesFrequentes(int minimo) {
        String sql =
            "SELECT c.ID, c.Nome, c.Cidade, COUNT(p.ID) AS qtdPedidos " +
            "FROM Clientes c " +
            "INNER JOIN Pedidos p ON p.ClienteID = c.ID " +
            "GROUP BY c.ID, c.Nome, c.Cidade " +
            "HAVING COUNT(p.ID) > ? " +
            "ORDER BY qtdPedidos DESC";
        try (Connection conn = ConexaoDB.obter();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, minimo);
            try (ResultSet rs = ps.executeQuery()) {
                return resultSetParaLista(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro no R6: " + e.getMessage(), e);
        }
    }

    // =================================================================
    // R7 - Categorias com faturamento total > X
    // Clausulas em destaque: JOIN + GROUP BY + HAVING (SUM)
    // =================================================================
    public List<Map<String, Object>> faturamentoPorCategoria(BigDecimal minimo) {
        String sql =
            "SELECT pr.Categoria, " +
            "       COUNT(p.ID)         AS qtdPedidos, " +
            "       SUM(p.ValorTotal)   AS faturamento " +
            "FROM Pedidos p " +
            "INNER JOIN Produtos pr ON pr.ID = p.ProdutoID " +
            "GROUP BY pr.Categoria " +
            "HAVING SUM(p.ValorTotal) > ? " +
            "ORDER BY faturamento DESC";
        try (Connection conn = ConexaoDB.obter();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBigDecimal(1, minimo == null ? BigDecimal.ZERO : minimo);
            try (ResultSet rs = ps.executeQuery()) {
                return resultSetParaLista(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro no R7: " + e.getMessage(), e);
        }
    }

    // -----------------------------------------------------------------
    //  Helpers internos
    // -----------------------------------------------------------------

    private List<Map<String, Object>> executar(String sql) {
        try (Connection conn = ConexaoDB.obter();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return resultSetParaLista(rs);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao executar relatorio: " + e.getMessage(), e);
        }
    }

    /**
     * Converte um ResultSet em uma List<Map<String,Object>> generica,
     * preservando a ordem das colunas (LinkedHashMap).
     */
    private List<Map<String, Object>> resultSetParaLista(ResultSet rs) throws SQLException {
        List<Map<String, Object>> lista = new ArrayList<>();
        ResultSetMetaData meta = rs.getMetaData();
        int colunas = meta.getColumnCount();
        while (rs.next()) {
            Map<String, Object> linha = new LinkedHashMap<>();
            for (int i = 1; i <= colunas; i++) {
                String nome = meta.getColumnLabel(i);
                Object valor = rs.getObject(i);
                // Date do JDBC -> string ISO para o JSON ficar amigavel
                if (valor instanceof Date d) valor = d.toLocalDate().toString();
                linha.put(nome, valor);
            }
            lista.add(linha);
        }
        return lista;
    }
}

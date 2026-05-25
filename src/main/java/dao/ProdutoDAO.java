package dao;

import model.Produto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO da entidade Produto.
 */
public class ProdutoDAO extends AbstractDAO<Produto> {

    @Override
    protected String getNomeTabela() {
        return "Produtos";
    }

    @Override
    public Produto inserir(Produto p) {
        if (p.getId() <= 0) {
            p.setId(proximoId());
        }
        String sql = "INSERT INTO Produtos (ID, Nome, Preco, Categoria) VALUES (?, ?, ?, ?)";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getId());
            ps.setString(2, p.getNome());
            ps.setBigDecimal(3, p.getPreco());
            ps.setString(4, p.getCategoria());
            ps.executeUpdate();
            return p;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir produto: " + e.getMessage(), e);
        }
    }

    @Override
    public Produto atualizar(Produto p) {
        String sql = "UPDATE Produtos SET Nome = ?, Preco = ?, Categoria = ? WHERE ID = ?";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNome());
            ps.setBigDecimal(2, p.getPreco());
            ps.setString(3, p.getCategoria());
            ps.setInt(4, p.getId());
            int linhas = ps.executeUpdate();
            return linhas > 0 ? p : null;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar produto: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean excluir(int id) {
        String sql = "DELETE FROM Produtos WHERE ID = ?";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir produto: " + e.getMessage(), e);
        }
    }

    @Override
    public Produto buscarPorId(int id) {
        String sql = "SELECT ID, Nome, Preco, Categoria FROM Produtos WHERE ID = ?";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar produto: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Produto> listarTodos() {
        String sql = "SELECT ID, Nome, Preco, Categoria FROM Produtos ORDER BY ID";
        List<Produto> lista = new ArrayList<>();
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar produtos: " + e.getMessage(), e);
        }
    }

    /** Verifica se o produto possui pedidos vinculados (bloqueia DELETE). */
    public boolean possuiPedidos(int produtoId) {
        String sql = "SELECT 1 FROM Pedidos WHERE ProdutoID = ? LIMIT 1";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, produtoId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar pedidos do produto: " + e.getMessage(), e);
        }
    }

    private Produto mapear(ResultSet rs) throws SQLException {
        Produto p = new Produto();
        p.setId(rs.getInt("ID"));
        p.setNome(rs.getString("Nome"));
        p.setPreco(rs.getBigDecimal("Preco"));
        p.setCategoria(rs.getString("Categoria"));
        return p;
    }
}

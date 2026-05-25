package dao;

import model.Pedido;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO da entidade Pedido.
 */
public class PedidoDAO extends AbstractDAO<Pedido> {

    @Override
    protected String getNomeTabela() {
        return "Pedidos";
    }

    @Override
    public Pedido inserir(Pedido p) {
        if (p.getId() <= 0) {
            p.setId(proximoId());
        }
        String sql = "INSERT INTO Pedidos (ID, Data, ClienteID, ProdutoID, Quantidade, ValorTotal) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getId());
            ps.setDate(2, Date.valueOf(p.getData()));
            ps.setInt(3, p.getClienteId());
            ps.setInt(4, p.getProdutoId());
            ps.setInt(5, p.getQuantidade());
            ps.setBigDecimal(6, p.getValorTotal());
            ps.executeUpdate();
            return p;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir pedido: " + e.getMessage(), e);
        }
    }

    @Override
    public Pedido atualizar(Pedido p) {
        String sql = "UPDATE Pedidos SET Data = ?, ClienteID = ?, ProdutoID = ?, "
                   + "Quantidade = ?, ValorTotal = ? WHERE ID = ?";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(p.getData()));
            ps.setInt(2, p.getClienteId());
            ps.setInt(3, p.getProdutoId());
            ps.setInt(4, p.getQuantidade());
            ps.setBigDecimal(5, p.getValorTotal());
            ps.setInt(6, p.getId());
            int linhas = ps.executeUpdate();
            return linhas > 0 ? p : null;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar pedido: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean excluir(int id) {
        String sql = "DELETE FROM Pedidos WHERE ID = ?";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir pedido: " + e.getMessage(), e);
        }
    }

    @Override
    public Pedido buscarPorId(int id) {
        String sql = "SELECT ID, Data, ClienteID, ProdutoID, Quantidade, ValorTotal "
                   + "FROM Pedidos WHERE ID = ?";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar pedido: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Pedido> listarTodos() {
        String sql = "SELECT ID, Data, ClienteID, ProdutoID, Quantidade, ValorTotal "
                   + "FROM Pedidos ORDER BY ID";
        List<Pedido> lista = new ArrayList<>();
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar pedidos: " + e.getMessage(), e);
        }
    }

    private Pedido mapear(ResultSet rs) throws SQLException {
        Pedido p = new Pedido();
        p.setId(rs.getInt("ID"));
        p.setData(rs.getDate("Data").toLocalDate());
        p.setClienteId(rs.getInt("ClienteID"));
        p.setProdutoId(rs.getInt("ProdutoID"));
        p.setQuantidade(rs.getInt("Quantidade"));
        p.setValorTotal(rs.getBigDecimal("ValorTotal"));
        return p;
    }
}

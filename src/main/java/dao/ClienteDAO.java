package dao;

import model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO da entidade Cliente.
 *
 * - Herda AbstractDAO (recebe contar/existePorId/proximoId).
 * - Implementa IRepositorio<Cliente> (contrato CRUD).
 *
 * Toda query usa PreparedStatement para evitar SQL Injection.
 */
public class ClienteDAO extends AbstractDAO<Cliente> {

    @Override
    protected String getNomeTabela() {
        return "Clientes";
    }

    @Override
    public Cliente inserir(Cliente c) {
        if (c.getId() <= 0) {
            c.setId(proximoId());
        }
        String sql = "INSERT INTO Clientes (ID, Nome, Cidade, Idade) VALUES (?, ?, ?, ?)";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, c.getId());
            ps.setString(2, c.getNome());
            ps.setString(3, c.getCidade());
            if (c.getIdade() == null) ps.setNull(4, Types.INTEGER);
            else                      ps.setInt(4, c.getIdade());
            ps.executeUpdate();
            return c;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public Cliente atualizar(Cliente c) {
        String sql = "UPDATE Clientes SET Nome = ?, Cidade = ?, Idade = ? WHERE ID = ?";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNome());
            ps.setString(2, c.getCidade());
            if (c.getIdade() == null) ps.setNull(3, Types.INTEGER);
            else                      ps.setInt(3, c.getIdade());
            ps.setInt(4, c.getId());
            int linhas = ps.executeUpdate();
            return linhas > 0 ? c : null;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean excluir(int id) {
        String sql = "DELETE FROM Clientes WHERE ID = ?";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public Cliente buscarPorId(int id) {
        String sql = "SELECT ID, Nome, Cidade, Idade FROM Clientes WHERE ID = ?";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Cliente> listarTodos() {
        String sql = "SELECT ID, Nome, Cidade, Idade FROM Clientes ORDER BY ID";
        List<Cliente> lista = new ArrayList<>();
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar clientes: " + e.getMessage(), e);
        }
    }

    /** Verifica se o cliente possui pedidos vinculados (bloqueia DELETE). */
    public boolean possuiPedidos(int clienteId) {
        String sql = "SELECT 1 FROM Pedidos WHERE ClienteID = ? LIMIT 1";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, clienteId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar pedidos do cliente: " + e.getMessage(), e);
        }
    }

    private Cliente mapear(ResultSet rs) throws SQLException {
        Cliente c = new Cliente();
        c.setId(rs.getInt("ID"));
        c.setNome(rs.getString("Nome"));
        c.setCidade(rs.getString("Cidade"));
        int idade = rs.getInt("Idade");
        c.setIdade(rs.wasNull() ? null : idade);
        return c;
    }
}

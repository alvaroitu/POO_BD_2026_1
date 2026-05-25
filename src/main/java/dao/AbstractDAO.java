package dao;

import model.EntidadeBase;
import util.ConexaoDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Classe abstrata base para os DAOs concretos.
 *
 * Demonstra HERANCA: ClienteDAO, ProdutoDAO e PedidoDAO herdam dessa classe
 * e reaproveitam os metodos utilitarios de abertura de conexao e contagem.
 *
 * @param <T> tipo da entidade gerenciada pelo DAO
 */
public abstract class AbstractDAO<T extends EntidadeBase> implements IRepositorio<T> {

    /** Cada DAO concreto informa o nome da tabela que gerencia. */
    protected abstract String getNomeTabela();

    /**
     * Helper para obter conexao - centraliza o ponto de obtencao para que,
     * no futuro, seja facil trocar por um pool de conexoes.
     */
    protected Connection abrirConexao() throws SQLException {
        return ConexaoDB.obter();
    }

    /**
     * Conta quantas linhas existem na tabela. Util para testes e relatorios.
     * Eh um metodo concreto na classe abstrata, herdado por todos os DAOs.
     */
    public int contar() {
        String sql = "SELECT COUNT(*) AS total FROM " + getNomeTabela();
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt("total") : 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao contar " + getNomeTabela() + ": " + e.getMessage(), e);
        }
    }

    /**
     * Verifica se ja existe uma entidade com o ID informado.
     * Util para validar PUT e POST com ID manual.
     */
    public boolean existePorId(int id) {
        String sql = "SELECT 1 FROM " + getNomeTabela() + " WHERE ID = ?";
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar existencia em " + getNomeTabela()
                    + ": " + e.getMessage(), e);
        }
    }

    /**
     * Gera o proximo ID disponivel (MAX(ID)+1) - aceitavel para fins didaticos.
     * Em producao real, usariamos AUTO_INCREMENT no schema.
     */
    protected int proximoId() {
        String sql = "SELECT COALESCE(MAX(ID), 0) + 1 AS prox FROM " + getNomeTabela();
        try (Connection conn = abrirConexao();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt("prox") : 1;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao gerar proximo ID: " + e.getMessage(), e);
        }
    }
}

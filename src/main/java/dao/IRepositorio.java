package dao;

import model.EntidadeBase;

import java.util.List;

/**
 * Interface generica que define o contrato CRUD para qualquer entidade.
 *
 * Demonstra POLIMORFISMO: ClienteDAO, ProdutoDAO e PedidoDAO implementam
 * essa mesma interface, e qualquer codigo cliente pode trata-los pelo tipo
 * IRepositorio<T> sem se importar com a classe concreta.
 *
 * @param <T> tipo da entidade (deve herdar de EntidadeBase)
 */
public interface IRepositorio<T extends EntidadeBase> {

    /** Insere uma nova entidade. Retorna a entidade persistida (com ID). */
    T inserir(T entidade);

    /** Atualiza uma entidade existente. Retorna a entidade atualizada. */
    T atualizar(T entidade);

    /** Remove uma entidade pelo ID. Retorna true se removeu alguma linha. */
    boolean excluir(int id);

    /** Busca entidade pelo ID. Retorna null se nao encontrada. */
    T buscarPorId(int id);

    /** Retorna todas as entidades. */
    List<T> listarTodos();
}

package model;

/**
 * Classe abstrata que define o contrato comum de qualquer entidade do dominio.
 *
 * Demonstra os pilares de POO usados no projeto:
 *  - HERANCA: Cliente, Produto e Pedido herdam dessa classe.
 *  - POLIMORFISMO: o metodo validar() eh abstrato e cada filha define
 *    suas proprias regras de validacao, mas o resto do codigo pode
 *    tratar qualquer entidade pelo tipo EntidadeBase.
 */
public abstract class EntidadeBase {

    protected int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    /**
     * Cada entidade concreta implementa suas proprias regras de validacao.
     * Retorna true se os campos estao consistentes para persistencia.
     */
    public abstract boolean validar();

    /**
     * Retorna o nome legivel da entidade, usado em mensagens de erro.
     * Pode ser sobrescrito pelas filhas se quiserem outro nome.
     */
    public String nomeEntidade() {
        return getClass().getSimpleName();
    }
}

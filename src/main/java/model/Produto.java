package model;

import java.math.BigDecimal;

/**
 * Entidade Produto - mapeada para a tabela 'Produtos' do banco.
 */
public class Produto extends EntidadeBase {

    private String nome;
    private BigDecimal preco;
    private String categoria;

    public Produto() {}

    public Produto(int id, String nome, BigDecimal preco, String categoria) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
    }

    public String getNome()              { return nome; }
    public void setNome(String n)        { this.nome = n; }

    public BigDecimal getPreco()         { return preco; }
    public void setPreco(BigDecimal p)   { this.preco = p; }

    public String getCategoria()         { return categoria; }
    public void setCategoria(String c)   { this.categoria = c; }

    /**
     * Regras de validacao do Produto:
     *  - Nome obrigatorio
     *  - Preco obrigatorio e >= 0
     */
    @Override
    public boolean validar() {
        if (nome == null || nome.trim().isEmpty()) return false;
        if (preco == null || preco.signum() < 0) return false;
        return true;
    }
}

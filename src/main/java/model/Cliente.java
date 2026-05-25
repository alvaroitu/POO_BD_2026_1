package model;

/**
 * Entidade Cliente - mapeada para a tabela 'Clientes' do banco.
 * Herda de EntidadeBase (id + validar()).
 */
public class Cliente extends EntidadeBase {

    private String nome;
    private String cidade;
    private Integer idade;

    public Cliente() {}

    public Cliente(int id, String nome, String cidade, Integer idade) {
        this.id = id;
        this.nome = nome;
        this.cidade = cidade;
        this.idade = idade;
    }

    public String getNome()         { return nome; }
    public void setNome(String n)   { this.nome = n; }

    public String getCidade()       { return cidade; }
    public void setCidade(String c) { this.cidade = c; }

    public Integer getIdade()       { return idade; }
    public void setIdade(Integer i) { this.idade = i; }

    /**
     * Regras de validacao do Cliente:
     *  - Nome obrigatorio (nao vazio)
     *  - Idade, se informada, deve ser positiva e razoavel
     */
    @Override
    public boolean validar() {
        if (nome == null || nome.trim().isEmpty()) return false;
        if (idade != null && (idade < 0 || idade > 130)) return false;
        return true;
    }
}

package model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Entidade Pedido - mapeada para a tabela 'Pedidos' do banco.
 * Possui chaves estrangeiras para Clientes e Produtos.
 */
public class Pedido extends EntidadeBase {

    private LocalDate data;
    private Integer clienteId;
    private Integer produtoId;
    private Integer quantidade;
    private BigDecimal valorTotal;

    public Pedido() {}

    public Pedido(int id, LocalDate data, Integer clienteId, Integer produtoId,
                  Integer quantidade, BigDecimal valorTotal) {
        this.id = id;
        this.data = data;
        this.clienteId = clienteId;
        this.produtoId = produtoId;
        this.quantidade = quantidade;
        this.valorTotal = valorTotal;
    }

    public LocalDate getData()             { return data; }
    public void setData(LocalDate d)       { this.data = d; }

    public Integer getClienteId()          { return clienteId; }
    public void setClienteId(Integer c)    { this.clienteId = c; }

    public Integer getProdutoId()          { return produtoId; }
    public void setProdutoId(Integer p)    { this.produtoId = p; }

    public Integer getQuantidade()         { return quantidade; }
    public void setQuantidade(Integer q)   { this.quantidade = q; }

    public BigDecimal getValorTotal()      { return valorTotal; }
    public void setValorTotal(BigDecimal v){ this.valorTotal = v; }

    /**
     * Regras de validacao do Pedido:
     *  - Data, ClienteID, ProdutoID, Quantidade e ValorTotal obrigatorios
     *  - Quantidade > 0
     *  - ValorTotal >= 0
     */
    @Override
    public boolean validar() {
        if (data == null) return false;
        if (clienteId == null || clienteId <= 0) return false;
        if (produtoId == null || produtoId <= 0) return false;
        if (quantidade == null || quantidade <= 0) return false;
        if (valorTotal == null || valorTotal.signum() < 0) return false;
        return true;
    }
}

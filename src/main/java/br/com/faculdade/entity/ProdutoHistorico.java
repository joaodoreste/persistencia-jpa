package br.com.faculdade.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "produtos_historico")
public class ProdutoHistorico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long produtoId;

    private String nomeAnterior;

    private BigDecimal precoAnterior;

    private Integer quantidadeEstoqueAnterior;

    private String acao;

    private LocalDateTime dataAlteracao;

    public ProdutoHistorico() {
    }

    public ProdutoHistorico(Produto produto, String acao) {
        this.produtoId = produto.getId();
        this.nomeAnterior = produto.getNome();
        this.precoAnterior = produto.getPreco();
        this.quantidadeEstoqueAnterior = produto.getQuantidadeEstoque();
        this.acao = acao;
        this.dataAlteracao = LocalDateTime.now();
    }

}
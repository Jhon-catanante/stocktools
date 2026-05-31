package com.stocktools.domain.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "ferramentas")
public class Ferramenta {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nome;

    // updatable = false → imutável após cadastro (RN04)
    @Column(name = "codigo_patrimonial", nullable = false, unique = true, updatable = false, length = 50)
    private String codigoPatrimonial;

    @Column(name = "quantidade_total")
    private Integer quantidadeTotal = 0;

    @Column(name = "quantidade_disponivel")
    private Integer quantidadeDisponivel = 0;

    @Column(name = "quantidade_minima")
    private Integer quantidadeMinima = 0;

    @Column(length = 100)
    private String localizacao;

    private boolean ativo = true;

    @Column(name = "data_cadastro", nullable = false)
    private LocalDate dataCadastro = LocalDate.now();

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "fornecedor_id")
    private Fornecedor fornecedor;

    public Long getId()                                { return id; }
    public String getNome()                            { return nome; }
    public void setNome(String nome)                   { this.nome = nome; }
    public String getCodigoPatrimonial()               { return codigoPatrimonial; }
    public void setCodigoPatrimonial(String c)         { this.codigoPatrimonial = c; }
    public Integer getQuantidadeTotal()                { return quantidadeTotal; }
    public void setQuantidadeTotal(Integer q)          { this.quantidadeTotal = q; }
    public Integer getQuantidadeDisponivel()           { return quantidadeDisponivel; }
    public void setQuantidadeDisponivel(Integer q)     { this.quantidadeDisponivel = q; }
    public Integer getQuantidadeMinima()               { return quantidadeMinima; }
    public void setQuantidadeMinima(Integer q)         { this.quantidadeMinima = q; }
    public String getLocalizacao()                     { return localizacao; }
    public void setLocalizacao(String l)               { this.localizacao = l; }
    public boolean isAtivo()                           { return ativo; }
    public void setAtivo(boolean ativo)                { this.ativo = ativo; }
    public LocalDate getDataCadastro()                 { return dataCadastro; }
    public Categoria getCategoria()                    { return categoria; }
    public void setCategoria(Categoria c)              { this.categoria = c; }
    public Fornecedor getFornecedor()                  { return fornecedor; }
    public void setFornecedor(Fornecedor f)            { this.fornecedor = f; }
}

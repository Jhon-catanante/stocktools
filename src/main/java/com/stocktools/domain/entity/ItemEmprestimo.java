package com.stocktools.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "itens_emprestimo")
public class ItemEmprestimo {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "emprestimo_id", nullable = false)
    private Emprestimo emprestimo;

    @ManyToOne
    @JoinColumn(name = "ferramenta_id", nullable = false)
    private Ferramenta ferramenta;

    @Column(nullable = false)
    private Integer quantidade;

    private boolean devolvido = false;
    private String observacoes;

    public Long getId()                        { return id; }
    public Emprestimo getEmprestimo()          { return emprestimo; }
    public void setEmprestimo(Emprestimo e)    { this.emprestimo = e; }
    public Ferramenta getFerramenta()          { return ferramenta; }
    public void setFerramenta(Ferramenta f)    { this.ferramenta = f; }
    public Integer getQuantidade()             { return quantidade; }
    public void setQuantidade(Integer q)       { this.quantidade = q; }
    public boolean isDevolvido()               { return devolvido; }
    public void setDevolvido(boolean d)        { this.devolvido = d; }
    public String getObservacoes()             { return observacoes; }
    public void setObservacoes(String o)       { this.observacoes = o; }
}

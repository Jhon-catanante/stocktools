package com.stocktools.domain.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "categorias")
public class Categoria {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String nome;

    private String descricao;
    private boolean ativo = true;

    @OneToMany(mappedBy = "categoria")
    private List<Ferramenta> ferramentas;

    public Long getId()                      { return id; }
    public String getNome()                  { return nome; }
    public void setNome(String nome)         { this.nome = nome; }
    public String getDescricao()             { return descricao; }
    public void setDescricao(String d)       { this.descricao = d; }
    public boolean isAtivo()                 { return ativo; }
    public void setAtivo(boolean ativo)      { this.ativo = ativo; }
    public List<Ferramenta> getFerramentas() { return ferramentas; }
}

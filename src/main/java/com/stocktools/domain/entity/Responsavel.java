package com.stocktools.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "responsaveis")
public class Responsavel {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nome;

    @Column(unique = true, length = 50)
    private String matricula;

    @Column(length = 150)
    private String email;

    @Column(length = 100)
    private String setor;

    private boolean ativo = true;

    public Long getId()                        { return id; }
    public String getNome()                    { return nome; }
    public void setNome(String nome)           { this.nome = nome; }
    public String getMatricula()               { return matricula; }
    public void setMatricula(String m)         { this.matricula = m; }
    public String getEmail()                   { return email; }
    public void setEmail(String email)         { this.email = email; }
    public String getSetor()                   { return setor; }
    public void setSetor(String setor)         { this.setor = setor; }
    public boolean isAtivo()                   { return ativo; }
    public void setAtivo(boolean ativo)        { this.ativo = ativo; }
}

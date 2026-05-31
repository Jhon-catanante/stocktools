package com.stocktools.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "fornecedores")
public class Fornecedor {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nome;

    @Column(unique = true, length = 18)
    private String cnpj;

    @Column(length = 150)
    private String email;

    private boolean ativo = true;

    public Long getId()                    { return id; }
    public String getNome()                { return nome; }
    public void setNome(String nome)       { this.nome = nome; }
    public String getCnpj()                { return cnpj; }
    public void setCnpj(String cnpj)       { this.cnpj = cnpj; }
    public String getEmail()               { return email; }
    public void setEmail(String email)     { this.email = email; }
    public boolean isAtivo()               { return ativo; }
    public void setAtivo(boolean ativo)    { this.ativo = ativo; }
}

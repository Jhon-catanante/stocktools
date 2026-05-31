package com.stocktools.domain.entity;

import com.stocktools.domain.enums.PerfilOperador;
import jakarta.persistence.*;

@Entity
@Table(name = "operadores")
public class Operador {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nome;

    @Column(nullable = false, unique = true, length = 100)
    private String login;

    @Column(nullable = false, length = 255)
    private String senha; // hash BCrypt

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PerfilOperador perfil;

    private boolean ativo = true;

    public Long getId()                          { return id; }
    public String getNome()                      { return nome; }
    public void setNome(String nome)             { this.nome = nome; }
    public String getLogin()                     { return login; }
    public void setLogin(String login)           { this.login = login; }
    public String getSenha()                     { return senha; }
    public void setSenha(String senha)           { this.senha = senha; }
    public PerfilOperador getPerfil()            { return perfil; }
    public void setPerfil(PerfilOperador p)      { this.perfil = p; }
    public boolean isAtivo()                     { return ativo; }
    public void setAtivo(boolean ativo)          { this.ativo = ativo; }
}

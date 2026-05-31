package com.stocktools.domain.entity;

import com.stocktools.domain.enums.StatusEmprestimo;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "emprestimos")
public class Emprestimo {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "responsavel_id", nullable = false)
    private Responsavel responsavel;

    @ManyToOne
    @JoinColumn(name = "operador_id")
    private Operador operadorRegistro;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusEmprestimo status = StatusEmprestimo.ATIVO;

    @Column(name = "data_emprestimo", nullable = false)
    private LocalDate dataEmprestimo = LocalDate.now();

    @Column(name = "data_prevista_devolucao", nullable = false)
    private LocalDate dataPrevistaDevolucao;

    @Column(name = "data_devolucao")
    private LocalDate dataDevolucao;

    @Column(columnDefinition = "TEXT")
    private String observacoes;

    // cascade ALL + orphanRemoval: apagar empréstimo remove os itens (RN08 não se aplica aqui)
    @OneToMany(mappedBy = "emprestimo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemEmprestimo> itens;

    public Long getId()                                        { return id; }
    public Responsavel getResponsavel()                        { return responsavel; }
    public void setResponsavel(Responsavel r)                  { this.responsavel = r; }
    public Operador getOperadorRegistro()                      { return operadorRegistro; }
    public void setOperadorRegistro(Operador o)                { this.operadorRegistro = o; }
    public StatusEmprestimo getStatus()                        { return status; }
    public void setStatus(StatusEmprestimo s)                  { this.status = s; }
    public LocalDate getDataEmprestimo()                       { return dataEmprestimo; }
    public LocalDate getDataPrevistaDevolucao()                { return dataPrevistaDevolucao; }
    public void setDataPrevistaDevolucao(LocalDate d)          { this.dataPrevistaDevolucao = d; }
    public LocalDate getDataDevolucao()                        { return dataDevolucao; }
    public void setDataDevolucao(LocalDate d)                  { this.dataDevolucao = d; }
    public String getObservacoes()                             { return observacoes; }
    public void setObservacoes(String o)                       { this.observacoes = o; }
    public List<ItemEmprestimo> getItens()                     { return itens; }
    public void setItens(List<ItemEmprestimo> i)               { this.itens = i; }
}

package com.stocktools.domain.entity;

import com.stocktools.domain.enums.TipoMovimentacao;
import jakarta.persistence.*;
import java.time.LocalDateTime;

// Ledger imutável (RN08): sem setters de edição
@Entity
@Table(name = "movimentacoes")
public class Movimentacao {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "ferramenta_id", nullable = false)
    private Ferramenta ferramenta;

    @ManyToOne
    @JoinColumn(name = "operador_id")
    private Operador operador;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoMovimentacao tipo;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String motivo;

    // updatable = false → imutável (RN08)
    @Column(name = "data_hora", nullable = false, updatable = false)
    private LocalDateTime dataHora = LocalDateTime.now();

    // Construtor para criar via Service (não expõe setter)
    public Movimentacao() {}

    public Movimentacao(Ferramenta ferramenta, Operador operador,
                        TipoMovimentacao tipo, Integer quantidade, String motivo) {
        this.ferramenta = ferramenta;
        this.operador   = operador;
        this.tipo       = tipo;
        this.quantidade = quantidade;
        this.motivo     = motivo;
    }

    // Apenas getters — sem setters para proteger a imutabilidade
    public Long getId()                  { return id; }
    public Ferramenta getFerramenta()    { return ferramenta; }
    public Operador getOperador()        { return operador; }
    public TipoMovimentacao getTipo()    { return tipo; }
    public Integer getQuantidade()       { return quantidade; }
    public String getMotivo()            { return motivo; }
    public LocalDateTime getDataHora()   { return dataHora; }
}

package com.stocktools.service;

import com.stocktools.domain.entity.*;
import com.stocktools.domain.enums.TipoMovimentacao;
import com.stocktools.exception.BusinessException;
import com.stocktools.repository.FerramentaRepository;
import com.stocktools.repository.MovimentacaoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository movRepo;
    private final FerramentaRepository ferramentaRepo;

    public MovimentacaoService(MovimentacaoRepository movRepo,
                               FerramentaRepository ferramentaRepo) {
        this.movRepo        = movRepo;
        this.ferramentaRepo = ferramentaRepo;
    }

    // RF06.4 — histórico por ferramenta
    public Page<Movimentacao> listarPorFerramenta(Long ferramentaId, Pageable pageable) {
        return movRepo.findByFerramentaIdOrderByDataHoraDesc(ferramentaId, pageable);
    }

    // RF06.1 — entrada manual
    @Transactional
    public Movimentacao registrarEntrada(Long ferramentaId, Integer quantidade,
                                        String motivo, Operador operador) {
        validarMotivo(motivo);
        Ferramenta f = buscarFerramenta(ferramentaId);
        f.setQuantidadeDisponivel(f.getQuantidadeDisponivel() + quantidade);
        f.setQuantidadeTotal(f.getQuantidadeTotal() + quantidade);
        ferramentaRepo.save(f);
        return movRepo.save(new Movimentacao(f, operador, TipoMovimentacao.ENTRADA, quantidade, motivo));
    }

    // RF06.2 — saída manual
    @Transactional
    public Movimentacao registrarSaida(Long ferramentaId, Integer quantidade,
                                       String motivo, Operador operador) {
        validarMotivo(motivo);
        Ferramenta f = buscarFerramenta(ferramentaId);
        if (f.getQuantidadeDisponivel() < quantidade)
            throw new BusinessException("Estoque insuficiente para saída: disponível = " + f.getQuantidadeDisponivel());
        f.setQuantidadeDisponivel(f.getQuantidadeDisponivel() - quantidade);
        f.setQuantidadeTotal(f.getQuantidadeTotal() - quantidade);
        ferramentaRepo.save(f);
        return movRepo.save(new Movimentacao(f, operador, TipoMovimentacao.SAIDA, quantidade, motivo));
    }

    private void validarMotivo(String motivo) {
        if (motivo == null || motivo.isBlank())
            throw new BusinessException("O motivo da movimentação é obrigatório. (RN08)");
    }

    private Ferramenta buscarFerramenta(Long id) {
        return ferramentaRepo.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Ferramenta não encontrada: " + id));
    }
}

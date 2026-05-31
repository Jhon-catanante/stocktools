package com.stocktools.repository;

import com.stocktools.domain.entity.Movimentacao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {
    // RF06.4 — histórico por ferramenta
    Page<Movimentacao> findByFerramentaIdOrderByDataHoraDesc(Long ferramentaId, Pageable pageable);
}

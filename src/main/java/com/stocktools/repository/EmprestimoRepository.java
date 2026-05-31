package com.stocktools.repository;

import com.stocktools.domain.entity.Emprestimo;
import com.stocktools.domain.enums.StatusEmprestimo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {

    Page<Emprestimo> findByStatus(StatusEmprestimo status, Pageable pageable);
    List<Emprestimo> findByStatus(StatusEmprestimo status);             // atualizarAtrasados
    Page<Emprestimo> findByResponsavelId(Long responsavelId, Pageable pageable);

    // RN05 — ferramenta tem empréstimo ativo?
    boolean existsByItensFerramentaIdAndStatus(Long ferramentaId, StatusEmprestimo status);

    // RN06 — responsável tem empréstimo ativo?
    boolean existsByResponsavelIdAndStatus(Long responsavelId, StatusEmprestimo status);
}

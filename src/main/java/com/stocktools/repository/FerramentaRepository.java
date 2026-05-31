package com.stocktools.repository;

import com.stocktools.domain.entity.Ferramenta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface FerramentaRepository extends JpaRepository<Ferramenta, Long> {

    Page<Ferramenta> findByAtivoTrue(Pageable pageable);
    Page<Ferramenta> findByNomeContainingIgnoreCaseAndAtivoTrue(String nome, Pageable pageable);
    Page<Ferramenta> findByCategoriaIdAndAtivoTrue(Long categoriaId, Pageable pageable);
    boolean existsByCodigoPatrimonial(String codigo);

    // RF01.6 / RN12 — estoque abaixo do mínimo
    @Query("SELECT f FROM Ferramenta f WHERE f.ativo = true AND f.quantidadeDisponivel < f.quantidadeMinima")
    List<Ferramenta> findEstoqueBaixo();

    // RN07 — categoria tem ferramentas ativas?
    boolean existsByCategoriaIdAndAtivoTrue(Long categoriaId);
}

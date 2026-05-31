package com.stocktools.repository;
import com.stocktools.domain.entity.Responsavel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface ResponsavelRepository extends JpaRepository<Responsavel, Long> {
    boolean existsByMatricula(String matricula);
    Optional<Responsavel> findByMatricula(String matricula);
}

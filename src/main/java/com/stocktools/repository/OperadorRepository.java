package com.stocktools.repository;
import com.stocktools.domain.entity.Operador;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface OperadorRepository extends JpaRepository<Operador, Long> {
    Optional<Operador> findByLogin(String login); // usado pelo Spring Security
}

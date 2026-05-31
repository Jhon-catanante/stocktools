package com.stocktools.service;

import com.stocktools.domain.entity.*;
import com.stocktools.domain.enums.StatusEmprestimo;
import com.stocktools.domain.enums.TipoMovimentacao;
import com.stocktools.exception.BusinessException;
import com.stocktools.repository.EmprestimoRepository;
import com.stocktools.repository.MovimentacaoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepo;
    private final MovimentacaoRepository movimentacaoRepo;

    public EmprestimoService(EmprestimoRepository emprestimoRepo,
                             MovimentacaoRepository movimentacaoRepo) {
        this.emprestimoRepo  = emprestimoRepo;
        this.movimentacaoRepo = movimentacaoRepo;
    }

    // RF05.1 + RF05.2 + RF05.3
    @Transactional
    public Emprestimo registrarEmprestimo(Emprestimo emprestimo) {
        for (ItemEmprestimo item : emprestimo.getItens()) {
            Ferramenta f = item.getFerramenta();

            // RN01 — verificar disponibilidade
            if (f.getQuantidadeDisponivel() < item.getQuantidade())
                throw new BusinessException(
                    "Estoque insuficiente para: " + f.getNome()
                    + " | Disponível: " + f.getQuantidadeDisponivel()
                    + " | Solicitado: " + item.getQuantidade());

            // RN02 — decrementar estoque
            f.setQuantidadeDisponivel(f.getQuantidadeDisponivel() - item.getQuantidade());
            item.setEmprestimo(emprestimo);
        }

        emprestimo.setDataEmprestimo(LocalDate.now());
        emprestimo.setStatus(StatusEmprestimo.ATIVO);
        return emprestimoRepo.save(emprestimo);
    }

    // RF05.4 — devolver (RN03)
    @Transactional
    public Emprestimo registrarDevolucao(Long id) {
        Emprestimo emp = buscarPorId(id);

        if (emp.getStatus() != StatusEmprestimo.ATIVO && emp.getStatus() != StatusEmprestimo.ATRASADO)
            throw new BusinessException("Empréstimo não está ativo. Status atual: " + emp.getStatus());

        // RN03 — incrementar estoque
        for (ItemEmprestimo item : emp.getItens()) {
            Ferramenta f = item.getFerramenta();
            f.setQuantidadeDisponivel(f.getQuantidadeDisponivel() + item.getQuantidade());
            item.setDevolvido(true);
        }

        emp.setStatus(StatusEmprestimo.DEVOLVIDO);
        emp.setDataDevolucao(LocalDate.now());
        return emprestimoRepo.save(emp);
    }

    // RF05.7 — cancelar (RN10: observações obrigatórias)
    @Transactional
    public Emprestimo cancelar(Long id, String observacoes) {
        if (observacoes == null || observacoes.isBlank())
            throw new BusinessException("O motivo do cancelamento é obrigatório. (RN10)");

        Emprestimo emp = buscarPorId(id);
        if (emp.getStatus() != StatusEmprestimo.ATIVO && emp.getStatus() != StatusEmprestimo.ATRASADO)
            throw new BusinessException("Apenas empréstimos ativos ou atrasados podem ser cancelados.");

        // Devolver estoque ao cancelar
        for (ItemEmprestimo item : emp.getItens()) {
            Ferramenta f = item.getFerramenta();
            f.setQuantidadeDisponivel(f.getQuantidadeDisponivel() + item.getQuantidade());
        }

        emp.setStatus(StatusEmprestimo.CANCELADO);
        emp.setObservacoes(observacoes);
        return emprestimoRepo.save(emp);
    }

    // RF05.6 — marcar atrasados (roda todo dia à meia-noite — RN09)
    @Scheduled(cron = "0 0 0 * * *")
    @Transactional
    public void atualizarAtrasados() {
        List<Emprestimo> ativos = emprestimoRepo.findByStatus(StatusEmprestimo.ATIVO);
        LocalDate hoje = LocalDate.now();
        ativos.stream()
            .filter(e -> e.getDataPrevistaDevolucao().isBefore(hoje))
            .forEach(e -> e.setStatus(StatusEmprestimo.ATRASADO));
        // dirty checking do JPA salva automaticamente no @Transactional
    }


    // RF05.5 — listar com filtro de status
    public org.springframework.data.domain.Page<Emprestimo> listarComFiltro(
            com.stocktools.domain.enums.StatusEmprestimo status,
            org.springframework.data.domain.Pageable pageable) {
        if (status != null)
            return emprestimoRepo.findByStatus(status, pageable);
        return emprestimoRepo.findAll(pageable);
    }

    public Emprestimo buscarPorId(Long id) {
        return emprestimoRepo.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Empréstimo não encontrado: " + id));
    }
}

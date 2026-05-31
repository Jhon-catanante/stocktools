package com.stocktools.service;

import com.stocktools.domain.entity.Ferramenta;
import com.stocktools.domain.enums.StatusEmprestimo;
import com.stocktools.exception.BusinessException;
import com.stocktools.repository.EmprestimoRepository;
import com.stocktools.repository.FerramentaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FerramentaService {

    private final FerramentaRepository ferramentaRepo;
    private final EmprestimoRepository emprestimoRepo;

    public FerramentaService(FerramentaRepository ferramentaRepo,
                             EmprestimoRepository emprestimoRepo) {
        this.ferramentaRepo = ferramentaRepo;
        this.emprestimoRepo = emprestimoRepo;
    }

    // RF01.2 — listar com paginação
    public Page<Ferramenta> listar(String nome, Long categoriaId, Pageable pageable) {
        if (nome != null && !nome.isBlank())
            return ferramentaRepo.findByNomeContainingIgnoreCaseAndAtivoTrue(nome, pageable);
        if (categoriaId != null)
            return ferramentaRepo.findByCategoriaIdAndAtivoTrue(categoriaId, pageable);
        return ferramentaRepo.findByAtivoTrue(pageable);
    }

    // RF01.3 — detalhe
    public Ferramenta buscarPorId(Long id) {
        return ferramentaRepo.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Ferramenta não encontrada: " + id));
    }

    // RF01.1 — cadastrar (RN04: código patrimonial único)
    @Transactional
    public Ferramenta cadastrar(Ferramenta ferramenta) {
        if (ferramentaRepo.existsByCodigoPatrimonial(ferramenta.getCodigoPatrimonial()))
            throw new BusinessException("Código patrimonial já cadastrado: " + ferramenta.getCodigoPatrimonial());
        return ferramentaRepo.save(ferramenta);
    }

    // RF01.4 — editar (código patrimonial bloqueado pelo updatable=false na entidade)
    @Transactional
    public Ferramenta editar(Long id, Ferramenta dados) {
        Ferramenta f = buscarPorId(id);
        f.setNome(dados.getNome());
        f.setLocalizacao(dados.getLocalizacao());
        f.setQuantidadeMinima(dados.getQuantidadeMinima());
        f.setCategoria(dados.getCategoria());
        f.setFornecedor(dados.getFornecedor());
        return ferramentaRepo.save(f);
    }

    // RF01.5 — inativar (RN05: sem empréstimo ativo)
    @Transactional
    public void inativar(Long id) {
        Ferramenta f = buscarPorId(id);
        if (emprestimoRepo.existsByItensFerramentaIdAndStatus(id, StatusEmprestimo.ATIVO))
            throw new BusinessException("Ferramenta possui empréstimos ativos e não pode ser inativada.");
        f.setAtivo(false);
        ferramentaRepo.save(f);
    }

    // RF01.6 / RN12 — estoque baixo
    public List<Ferramenta> listarEstoqueBaixo() {
        return ferramentaRepo.findEstoqueBaixo();
    }
}

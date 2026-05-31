package com.stocktools.controller;

import com.stocktools.domain.entity.Emprestimo;
import com.stocktools.domain.enums.StatusEmprestimo;
import com.stocktools.service.EmprestimoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/emprestimos")
public class EmprestimoController {

    private final EmprestimoService service;

    public EmprestimoController(EmprestimoService service) {
        this.service = service;
    }

    // GET /api/emprestimos?status=ATIVO&responsavelId=1
    @GetMapping
    public Page<Emprestimo> listar(
            @RequestParam(required = false) StatusEmprestimo status,
            @PageableDefault(size = 20) Pageable pageable) {
        // filtro por status via repo diretamente; expandir conforme necessário
        return service.listarComFiltro(status, pageable);
    }

    // GET /api/emprestimos/{id}
    @GetMapping("/{id}")
    public Emprestimo buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // POST /api/emprestimos
    @PostMapping
    public ResponseEntity<Emprestimo> registrar(@RequestBody Emprestimo emprestimo) {
        return ResponseEntity.status(201).body(service.registrarEmprestimo(emprestimo));
    }

    // PATCH /api/emprestimos/{id}/devolver
    @PatchMapping("/{id}/devolver")
    public Emprestimo devolver(@PathVariable Long id) {
        return service.registrarDevolucao(id);
    }

    // PATCH /api/emprestimos/{id}/cancelar  — body: { "observacoes": "motivo aqui" }
    @PatchMapping("/{id}/cancelar")
    public Emprestimo cancelar(@PathVariable Long id,
                               @RequestBody Map<String, String> body) {
        return service.cancelar(id, body.get("observacoes"));
    }
}

package com.stocktools.controller;

import com.stocktools.domain.entity.Ferramenta;
import com.stocktools.service.FerramentaService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ferramentas")
public class FerramentaController {

    private final FerramentaService service;

    public FerramentaController(FerramentaService service) {
        this.service = service;
    }

    // GET /api/ferramentas?nome=x&categoriaId=1&page=0&size=20
    @GetMapping
    public Page<Ferramenta> listar(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Long categoriaId,
            @PageableDefault(size = 20, sort = "nome") Pageable pageable) {
        return service.listar(nome, categoriaId, pageable);
    }

    // GET /api/ferramentas/{id}
    @GetMapping("/{id}")
    public Ferramenta buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // GET /api/ferramentas/estoque-baixo
    @GetMapping("/estoque-baixo")
    public List<Ferramenta> estoqueBaixo() {
        return service.listarEstoqueBaixo();
    }

    // POST /api/ferramentas
    @PostMapping
    public ResponseEntity<Ferramenta> cadastrar(@Valid @RequestBody Ferramenta ferramenta) {
        return ResponseEntity.status(201).body(service.cadastrar(ferramenta));
    }

    // PUT /api/ferramentas/{id}
    @PutMapping("/{id}")
    public Ferramenta editar(@PathVariable Long id, @Valid @RequestBody Ferramenta ferramenta) {
        return service.editar(id, ferramenta);
    }

    // PATCH /api/ferramentas/{id}/inativar
    @PatchMapping("/{id}/inativar")
    public ResponseEntity<Void> inativar(@PathVariable Long id) {
        service.inativar(id);
        return ResponseEntity.noContent().build();
    }
}

package com.stocktools.controller;

import com.stocktools.domain.entity.Movimentacao;
import com.stocktools.service.MovimentacaoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/movimentacoes")
public class MovimentacaoController {

    private final MovimentacaoService service;

    public MovimentacaoController(MovimentacaoService service) {
        this.service = service;
    }

    // GET /api/movimentacoes/ferramenta/{id}
    @GetMapping("/ferramenta/{ferramentaId}")
    public Page<Movimentacao> historico(@PathVariable Long ferramentaId,
                                        @PageableDefault(size = 20) Pageable pageable) {
        return service.listarPorFerramenta(ferramentaId, pageable);
    }

    // POST /api/movimentacoes/entrada — body: { "ferramentaId":1, "quantidade":5, "motivo":"Compra NF 123" }
    @PostMapping("/entrada")
    public ResponseEntity<Movimentacao> entrada(@RequestBody Map<String, Object> body) {
        Long fId    = Long.valueOf(body.get("ferramentaId").toString());
        Integer qtd = Integer.valueOf(body.get("quantidade").toString());
        String mot  = body.get("motivo").toString();
        return ResponseEntity.status(201).body(service.registrarEntrada(fId, qtd, mot, null));
    }

    // POST /api/movimentacoes/saida
    @PostMapping("/saida")
    public ResponseEntity<Movimentacao> saida(@RequestBody Map<String, Object> body) {
        Long fId    = Long.valueOf(body.get("ferramentaId").toString());
        Integer qtd = Integer.valueOf(body.get("quantidade").toString());
        String mot  = body.get("motivo").toString();
        return ResponseEntity.status(201).body(service.registrarSaida(fId, qtd, mot, null));
    }
}

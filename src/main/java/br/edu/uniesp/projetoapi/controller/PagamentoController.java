package br.edu.uniesp.projetoapi.controller;

import br.edu.uniesp.projetoapi.model.Pagamento;
import br.edu.uniesp.projetoapi.service.PagamentoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pagamentos")
public class PagamentoController {

    private final PagamentoService pagamentoService;

    public PagamentoController(PagamentoService pagamentoService) {
        this.pagamentoService = pagamentoService;
    }

    @PostMapping("/encomenda/{encomendaId}")
    public ResponseEntity<Pagamento> registrar(@PathVariable Long encomendaId,
                                               @Valid @RequestBody Pagamento pagamento) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pagamentoService.registrar(encomendaId, pagamento));
    }

    @GetMapping("/encomenda/{encomendaId}")
    public ResponseEntity<List<Pagamento>> listarPorEncomenda(@PathVariable Long encomendaId) {
        return ResponseEntity.ok(pagamentoService.listarPorEncomenda(encomendaId));
    }

    @GetMapping("/encomenda/{encomendaId}/saldo")
    public ResponseEntity<Map<String, BigDecimal>> consultarSaldo(@PathVariable Long encomendaId) {
        BigDecimal saldo = pagamentoService.calcularSaldoRestante(encomendaId);
        return ResponseEntity.ok(Map.of("saldoRestante", saldo));
    }
}

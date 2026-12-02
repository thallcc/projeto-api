package br.edu.uniesp.projetoapi.controller;

import br.edu.uniesp.projetoapi.model.Encomenda;
import br.edu.uniesp.projetoapi.model.StatusEncomenda;
import br.edu.uniesp.projetoapi.service.EncomendaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/encomendas")
public class EncomendaController {

    private final EncomendaService encomendaService;

    public EncomendaController(EncomendaService encomendaService) {
        this.encomendaService = encomendaService;
    }

    @PostMapping("/cliente/{clienteId}")
    public ResponseEntity<Encomenda> criar(@PathVariable Long clienteId,
                                           @Valid @RequestBody Encomenda encomenda) {
        return ResponseEntity.status(HttpStatus.CREATED).body(encomendaService.criar(clienteId, encomenda));
    }

    @GetMapping
    public ResponseEntity<List<Encomenda>> listar(@RequestParam(required = false) StatusEncomenda status) {
        if (status != null) {
            return ResponseEntity.ok(encomendaService.listarPorStatus(status));
        }
        return ResponseEntity.ok(encomendaService.listarTodas());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Encomenda> atualizarStatus(@PathVariable Long id,
                                                     @RequestParam StatusEncomenda status) {
        return ResponseEntity.ok(encomendaService.atualizarStatus(id, status));
    }
}

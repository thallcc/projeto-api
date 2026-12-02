package br.edu.uniesp.projetoapi.service;

import br.edu.uniesp.projetoapi.model.Encomenda;
import br.edu.uniesp.projetoapi.model.Pagamento;
import br.edu.uniesp.projetoapi.repository.PagamentoRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class PagamentoService {

    private final PagamentoRepository pagamentoRepository;
    private final EncomendaService encomendaService;

    public PagamentoService(PagamentoRepository pagamentoRepository, EncomendaService encomendaService) {
        this.pagamentoRepository = pagamentoRepository;
        this.encomendaService = encomendaService;
    }

    public Pagamento registrar(Long encomendaId, Pagamento pagamento) {
        Encomenda encomenda = encomendaService.buscarPorId(encomendaId);
        BigDecimal saldoRestante = calcularSaldoRestante(encomendaId);

        if (pagamento.getValorPago().compareTo(saldoRestante) > 0) {
            throw new RuntimeException("Valor pago ultrapassa o saldo restante de R$ " + saldoRestante);
        }

        pagamento.setEncomenda(encomenda);
        return pagamentoRepository.save(pagamento);
    }

    public List<Pagamento> listarPorEncomenda(Long encomendaId) {
        return pagamentoRepository.findByEncomendaId(encomendaId);
    }

    public BigDecimal calcularSaldoRestante(Long encomendaId) {
        Encomenda encomenda = encomendaService.buscarPorId(encomendaId);
        BigDecimal totalPago = listarPorEncomenda(encomendaId)
                .stream()
                .map(Pagamento::getValorPago)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return encomenda.getValorTotal().subtract(totalPago);
    }
}

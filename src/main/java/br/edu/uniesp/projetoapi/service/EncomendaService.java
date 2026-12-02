package br.edu.uniesp.projetoapi.service;

import br.edu.uniesp.projetoapi.model.Cliente;
import br.edu.uniesp.projetoapi.model.Encomenda;
import br.edu.uniesp.projetoapi.model.Pagamento;
import br.edu.uniesp.projetoapi.model.StatusEncomenda;
import br.edu.uniesp.projetoapi.repository.EncomendaRepository;
import br.edu.uniesp.projetoapi.repository.PagamentoRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class EncomendaService {

    private final EncomendaRepository encomendaRepository;
    private final ClienteService clienteService;
    private final PagamentoRepository pagamentoRepository;

    public EncomendaService(EncomendaRepository encomendaRepository,
                            ClienteService clienteService,
                            PagamentoRepository pagamentoRepository) {
        this.encomendaRepository = encomendaRepository;
        this.clienteService = clienteService;
        this.pagamentoRepository = pagamentoRepository;
    }

    public Encomenda criar(Long clienteId, Encomenda encomenda) {
        Cliente cliente = clienteService.buscarPorId(clienteId);
        encomenda.setCliente(cliente);
        encomenda.setStatus(StatusEncomenda.AGUARDANDO_ARTE);
        return encomendaRepository.save(encomenda);
    }

    public List<Encomenda> listarTodas() {
        return encomendaRepository.findAll();
    }

    public List<Encomenda> listarPorStatus(StatusEncomenda status) {
        return encomendaRepository.findByStatus(status);
    }

    public Encomenda buscarPorId(Long id) {
        return encomendaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Encomenda não encontrada"));
    }

    public Encomenda atualizarStatus(Long id, StatusEncomenda novoStatus) {
        Encomenda encomenda = buscarPorId(id);

        if (novoStatus == StatusEncomenda.ENTREGUE) {
            BigDecimal totalPago = pagamentoRepository.findByEncomendaId(id)
                    .stream()
                    .map(Pagamento::getValorPago)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            if (totalPago.compareTo(encomenda.getValorTotal()) < 0) {
                throw new RuntimeException("Não é possível entregar: pagamento pendente!");
            }
        }

        encomenda.setStatus(novoStatus);
        return encomendaRepository.save(encomenda);
    }
}

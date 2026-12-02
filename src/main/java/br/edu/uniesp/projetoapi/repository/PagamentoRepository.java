package br.edu.uniesp.projetoapi.repository;

import br.edu.uniesp.projetoapi.model.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {
    List<Pagamento> findByEncomendaId(Long encomendaId);
}

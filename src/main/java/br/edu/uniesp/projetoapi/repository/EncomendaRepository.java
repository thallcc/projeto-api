package br.edu.uniesp.projetoapi.repository;

import br.edu.uniesp.projetoapi.model.Encomenda;
import br.edu.uniesp.projetoapi.model.StatusEncomenda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EncomendaRepository extends JpaRepository<Encomenda, Long> {
    List<Encomenda> findByStatus(StatusEncomenda status);
    List<Encomenda> findByClienteId(Long clienteId);
}

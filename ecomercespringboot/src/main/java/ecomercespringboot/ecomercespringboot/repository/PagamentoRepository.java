package ecomercespringboot.ecomercespringboot.repository;

import ecomercespringboot.ecomercespringboot.entity.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {
}

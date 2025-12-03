package ecomercespringboot.ecomercespringboot.repository;

import ecomercespringboot.ecomercespringboot.entity.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}

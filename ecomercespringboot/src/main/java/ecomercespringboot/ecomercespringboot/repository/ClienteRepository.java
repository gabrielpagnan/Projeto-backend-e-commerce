package ecomercespringboot.ecomercespringboot.repository;

import ecomercespringboot.ecomercespringboot.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}

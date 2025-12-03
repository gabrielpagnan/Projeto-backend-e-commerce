package ecomercespringboot.ecomercespringboot.repository;

import ecomercespringboot.ecomercespringboot.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}

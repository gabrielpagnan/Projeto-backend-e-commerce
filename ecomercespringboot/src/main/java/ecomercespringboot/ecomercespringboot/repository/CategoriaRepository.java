package ecomercespringboot.ecomercespringboot.repository;

import ecomercespringboot.ecomercespringboot.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}

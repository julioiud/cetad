package co.mil.fac.cetad.app.port;

import co.mil.fac.cetad.app.domain.model.Product;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para persistencia de productos
 * Define las operaciones de persistencia sin depender de infraestructura
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
public interface ProductRepository {

    List<Product> findAll();

    Optional<Product> findById(Long id);

    Optional<Product> findByName(String name);

    List<Product> findByNameContainingIgnoreCase(String name);

    Product save(Product product);

    void deleteById(Long id);
}


package co.mil.fac.cetad.app.port;

import co.mil.fac.cetad.app.domain.model.Product;

import java.util.List;
import java.util.Optional;

/**
 * Puerto para operaciones con productos
 * Representa la interfaz para llamar a los servicios de productos
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
public interface ProductPort {

    List<Product> getAllProducts();

    Optional<Product> getProductById(Long id);

    List<Product> getProductsByName(String name);

    Product createProduct(Product product);

    Product updateProduct(Long id, Product product);

    void deleteProduct(Long id);
}


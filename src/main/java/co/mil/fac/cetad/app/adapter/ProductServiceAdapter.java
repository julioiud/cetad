package co.mil.fac.cetad.app.adapter;

import co.mil.fac.cetad.app.domain.model.Product;
import co.mil.fac.cetad.app.port.ProductPort;
import co.mil.fac.cetad.app.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptador que implementa ProductPort
 * Conecta los controllers con los servicios de negocio
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
@Component
@AllArgsConstructor
public class ProductServiceAdapter implements ProductPort {

    private final ProductService productService;

    @Override
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return productService.getProductById(id);
    }

    @Override
    public List<Product> getProductsByName(String name) {
        return productService.getProductsByName(name);
    }

    @Override
    public Product createProduct(Product product) {
        return productService.createProduct(product);
    }

    @Override
    public Product updateProduct(Long id, Product product) {
        return productService.updateProduct(id, product);
    }

    @Override
    public void deleteProduct(Long id) {
        productService.deleteProduct(id);
    }
}


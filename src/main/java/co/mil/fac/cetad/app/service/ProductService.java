package co.mil.fac.cetad.app.service;

import co.mil.fac.cetad.app.domain.exception.BadRequestException;
import co.mil.fac.cetad.app.domain.exception.InternalServerErrorException;
import co.mil.fac.cetad.app.domain.exception.NotFoundException;
import co.mil.fac.cetad.app.domain.model.Product;
import co.mil.fac.cetad.app.port.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Servicio de lógica de negocio para productos
 * No depende de infraestructura, solo del dominio
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
@Slf4j
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {
        try {
            log.debug("Iniciando consulta de todos los productos");
            List<Product> products = productRepository.findAll();
            
            if (products == null || products.isEmpty()) {
                log.info("No se encontraron productos");
                return Collections.emptyList();
            }
            
            log.debug("Se encontraron {} productos", products.size());
            return products;
        } catch (Exception e) {
            log.error("Error inesperado al obtener productos", e);
            throw new InternalServerErrorException("Error al procesar la solicitud");
        }
    }

    public Optional<Product> getProductById(Long id) {
        try {
            log.debug("Buscando producto con ID: {}", id);
            Optional<Product> product = productRepository.findById(id);
            
            if (product.isEmpty()) {
                log.warn("Producto no encontrado con ID: {}", id);
                throw new NotFoundException(String.format("Producto no encontrado con ID: %d", id));
            }
            
            log.debug("Producto encontrado con ID: {}", id);
            return product;
        } catch (NotFoundException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al obtener producto por ID", e);
            throw new InternalServerErrorException("Error al procesar la solicitud");
        }
    }

    public List<Product> getProductsByName(String name) {
        try {
            log.debug("Buscando productos con nombre: {}", name);
            List<Product> products = productRepository.findByNameContainingIgnoreCase(name);
            
            if (products == null || products.isEmpty()) {
                log.info("No se encontraron productos con el nombre: {}", name);
                return Collections.emptyList();
            }
            
            log.debug("Se encontraron {} productos con el nombre: {}", products.size(), name);
            return products;
        } catch (Exception e) {
            log.error("Error inesperado al buscar productos por nombre", e);
            throw new InternalServerErrorException("Error al procesar la solicitud");
        }
    }

    public Product createProduct(Product product) {
        try {
            log.debug("Creando producto: {}", product.getName());
            
            // Validar que no exista un producto con el mismo nombre
            productRepository.findByName(product.getName())
                    .ifPresent(existing -> {
                        log.warn("Ya existe un producto con el nombre: {}", product.getName());
                        throw new BadRequestException(
                                String.format("Ya existe un producto con el nombre: %s", product.getName()));
                    });
            
            Product saved = productRepository.save(product);
            log.info("Producto creado con ID: {}", saved.getId());
            return saved;
        } catch (BadRequestException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al crear producto", e);
            throw new InternalServerErrorException("Error al procesar la solicitud");
        }
    }

    public Product updateProduct(Long id, Product product) {
        try {
            log.debug("Actualizando producto con ID: {}", id);
            
            Product existing = productRepository.findById(id)
                    .orElseThrow(() -> {
                        log.warn("Producto no encontrado con ID: {}", id);
                        return new NotFoundException(String.format("Producto no encontrado con ID: %d", id));
                    });
            
            // Validar que si se cambia el nombre, no exista otro producto con ese nombre
            if (!existing.getName().equals(product.getName())) {
                productRepository.findByName(product.getName())
                        .ifPresent(existingProduct -> {
                            log.warn("Ya existe un producto con el nombre: {}", product.getName());
                            throw new BadRequestException(
                                    String.format("Ya existe un producto con el nombre: %s", product.getName()));
                        });
            }
            
            existing.setName(product.getName());
            existing.setDescription(product.getDescription());
            
            Product updated = productRepository.save(existing);
            log.info("Producto actualizado con ID: {}", id);
            return updated;
        } catch (NotFoundException | BadRequestException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al actualizar producto", e);
            throw new InternalServerErrorException("Error al procesar la solicitud");
        }
    }

    public void deleteProduct(Long id) {
        try {
            log.debug("Eliminando producto con ID: {}", id);
            
            productRepository.findById(id)
                    .orElseThrow(() -> {
                        log.warn("Producto no encontrado con ID: {}", id);
                        return new NotFoundException(String.format("Producto no encontrado con ID: %d", id));
                    });
            
            productRepository.deleteById(id);
            log.info("Producto eliminado con ID: {}", id);
        } catch (NotFoundException e) {
            throw e;
        } catch (Exception e) {
            log.error("Error inesperado al eliminar producto", e);
            throw new InternalServerErrorException("Error al procesar la solicitud");
        }
    }
}


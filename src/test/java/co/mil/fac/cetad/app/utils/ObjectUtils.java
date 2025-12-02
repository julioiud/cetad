package co.mil.fac.cetad.app.utils;

import co.mil.fac.cetad.app.domain.model.Product;
import co.mil.fac.cetad.app.infrastructure.dto.ProductRequestDTO;
import co.mil.fac.cetad.app.infrastructure.dto.ProductResponseDTO;
import co.mil.fac.cetad.app.infrastructure.persistence.entity.ProductEntity;

import java.util.List;

/**
 * Utilidades para crear objetos mock en las pruebas unitarias
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
public class ObjectUtils {

    private ObjectUtils() {
        // Clase utilitaria, no debe instanciarse
    }

    // ========== Product (Domain) ==========

    /**
     * Crea un Product con valores por defecto
     * 
     * @return Product con id=1L, name="Producto Test", description="Descripción Test"
     */
    public static Product createProduct() {
        return createProduct(1L, "Producto Test", "Descripción Test");
    }

    /**
     * Crea un Product con valores personalizados
     * 
     * @param id ID del producto
     * @param name Nombre del producto
     * @param description Descripción del producto
     * @return Product con los valores especificados
     */
    public static Product createProduct(Long id, String name, String description) {
        Product product = new Product();
        product.setId(id);
        product.setName(name);
        product.setDescription(description);
        return product;
    }

    /**
     * Crea un Product actualizado
     * 
     * @return Product con id=1L, name="Producto Actualizado", description="Descripción Actualizada"
     */
    public static Product createUpdatedProduct() {
        return createProduct(1L, "Producto Actualizado", "Descripción Actualizada");
    }

    /**
     * Crea una lista con un Product por defecto
     * 
     * @return Lista con un Product
     */
    public static List<Product> createProductList() {
        return List.of(createProduct());
    }

    // ========== ProductEntity (Infrastructure) ==========

    /**
     * Crea un ProductEntity con valores por defecto
     * 
     * @return ProductEntity con id=1L, name="Producto Test", description="Descripción Test"
     */
    public static ProductEntity createProductEntity() {
        return createProductEntity(1L, "Producto Test", "Descripción Test");
    }

    /**
     * Crea un ProductEntity con valores personalizados
     * 
     * @param id ID del producto
     * @param name Nombre del producto
     * @param description Descripción del producto
     * @return ProductEntity con los valores especificados
     */
    public static ProductEntity createProductEntity(Long id, String name, String description) {
        ProductEntity entity = new ProductEntity();
        entity.setId(id);
        entity.setName(name);
        entity.setDescription(description);
        return entity;
    }

    /**
     * Crea un ProductEntity actualizado
     * 
     * @return ProductEntity con id=1L, name="Producto Actualizado", description="Descripción Actualizada"
     */
    public static ProductEntity createUpdatedProductEntity() {
        return createProductEntity(1L, "Producto Actualizado", "Descripción Actualizada");
    }

    /**
     * Crea un ProductEntity duplicado (para pruebas de validación)
     * 
     * @return ProductEntity con id=2L, name="Nombre Duplicado", description="Descripción"
     */
    public static ProductEntity createDuplicateProductEntity() {
        return createProductEntity(2L, "Nombre Duplicado", "Descripción");
    }

    /**
     * Crea una lista con un ProductEntity por defecto
     * 
     * @return Lista con un ProductEntity
     */
    public static List<ProductEntity> createProductEntityList() {
        return List.of(createProductEntity());
    }

    // ========== ProductRequestDTO ==========

    /**
     * Crea un ProductRequestDTO con valores por defecto
     * 
     * @return ProductRequestDTO con name="Producto Test", description="Descripción Test"
     */
    public static ProductRequestDTO createProductRequestDTO() {
        return createProductRequestDTO("Producto Test", "Descripción Test");
    }

    /**
     * Crea un ProductRequestDTO con valores personalizados
     * 
     * @param name Nombre del producto
     * @param description Descripción del producto
     * @return ProductRequestDTO con los valores especificados
     */
    public static ProductRequestDTO createProductRequestDTO(String name, String description) {
        return ProductRequestDTO.builder()
                .name(name)
                .description(description)
                .build();
    }

    /**
     * Crea un ProductRequestDTO para actualización
     * 
     * @return ProductRequestDTO con name="Producto Actualizado", description="Descripción Actualizada"
     */
    public static ProductRequestDTO createUpdateProductRequestDTO() {
        return createProductRequestDTO("Producto Actualizado", "Descripción Actualizada");
    }

    /**
     * Crea un ProductRequestDTO con nombre duplicado (para pruebas de validación)
     * 
     * @return ProductRequestDTO con name="Nombre Duplicado", description="Descripción"
     */
    public static ProductRequestDTO createDuplicateNameProductRequestDTO() {
        return createProductRequestDTO("Nombre Duplicado", "Descripción");
    }

    // ========== ProductResponseDTO ==========

    /**
     * Crea un ProductResponseDTO con valores por defecto
     * 
     * @return ProductResponseDTO con id=1L, name="Producto Test", description="Descripción Test"
     */
    public static ProductResponseDTO createProductResponseDTO() {
        return createProductResponseDTO(1L, "Producto Test", "Descripción Test");
    }

    /**
     * Crea un ProductResponseDTO con valores personalizados
     * 
     * @param id ID del producto
     * @param name Nombre del producto
     * @param description Descripción del producto
     * @return ProductResponseDTO con los valores especificados
     */
    public static ProductResponseDTO createProductResponseDTO(Long id, String name, String description) {
        return ProductResponseDTO.builder()
                .id(id)
                .name(name)
                .description(description)
                .build();
    }

    /**
     * Crea un ProductResponseDTO actualizado
     * 
     * @return ProductResponseDTO con id=1L, name="Producto Actualizado", description="Descripción Actualizada"
     */
    public static ProductResponseDTO createUpdatedProductResponseDTO() {
        return createProductResponseDTO(1L, "Producto Actualizado", "Descripción Actualizada");
    }

    /**
     * Crea una lista con un ProductResponseDTO por defecto
     * 
     * @return Lista con un ProductResponseDTO
     */
    public static List<ProductResponseDTO> createProductResponseDTOList() {
        return List.of(createProductResponseDTO());
    }
}

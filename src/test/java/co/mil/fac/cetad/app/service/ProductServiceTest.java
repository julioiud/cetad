package co.mil.fac.cetad.app.service;

import co.mil.fac.cetad.app.domain.exception.BadRequestException;
import co.mil.fac.cetad.app.domain.exception.InternalServerErrorException;
import co.mil.fac.cetad.app.domain.exception.NotFoundException;
import co.mil.fac.cetad.app.domain.model.Product;
import co.mil.fac.cetad.app.port.ProductRepository;
import co.mil.fac.cetad.app.utils.ObjectUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * @author Julio Martinez
 * @version 1.0.0
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias para ProductService")
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product product;
    private Product productForUpdate;

    @BeforeEach
    void setUp() {
        product = ObjectUtils.createProduct();
        productForUpdate = ObjectUtils.createUpdatedProduct();
    }

    @Test
    @DisplayName("getAllProducts Debe retornar lista vacía cuando no hay productos")
    void getAllProducts_WhenNoProducts_ShouldReturnEmptyList() {
        // Given
        when(productRepository.findAll()).thenReturn(Collections.emptyList());

        // When
        List<Product> result = productService.getAllProducts();

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(productRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("getAllProducts Debe retornar lista de productos cuando existen")
    void getAllProducts_WhenProductsExist_ShouldReturnProductList() {
        // Given
        List<Product> products = ObjectUtils.createProductList();
        when(productRepository.findAll()).thenReturn(products);

        // When
        List<Product> result = productService.getAllProducts();

        // Then
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        verify(productRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("getAllProducts Debe lanzar InternalServerErrorException cuando hay error")
    void getAllProducts_WhenException_ShouldThrowInternalServerErrorException() {
        // Given
        when(productRepository.findAll()).thenThrow(new RuntimeException("Database error"));

        // When & Then
        assertThrows(InternalServerErrorException.class, () -> productService.getAllProducts());
        verify(productRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("getProductById Debe retornar producto cuando existe")
    void getProductById_WhenProductExists_ShouldReturnProduct() {
        // Given
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        // When
        Optional<Product> result = productService.getProductById(1L);

        // Then
        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
        assertEquals("Producto Test", result.get().getName());
        verify(productRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("getProductById Debe lanzar NotFoundException cuando el producto no existe")
    void getProductById_WhenProductNotExists_ShouldThrowNotFoundException() {
        // Given
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(NotFoundException.class, () -> productService.getProductById(999L));
        verify(productRepository, times(1)).findById(999L);
    }

    @Test
    @DisplayName("getProductById Debe lanzar InternalServerErrorException cuando hay error")
    void getProductById_WhenException_ShouldThrowInternalServerErrorException() {
        // Given
        when(productRepository.findById(1L)).thenThrow(new RuntimeException("Database error"));

        // When & Then
        assertThrows(InternalServerErrorException.class, () -> productService.getProductById(1L));
        verify(productRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("getProductsByName Debe retornar lista vacía cuando no hay coincidencias")
    void getProductsByName_WhenNoMatches_ShouldReturnEmptyList() {
        // Given
        when(productRepository.findByNameContainingIgnoreCase("NoExiste")).thenReturn(Collections.emptyList());

        // When
        List<Product> result = productService.getProductsByName("NoExiste");

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(productRepository, times(1)).findByNameContainingIgnoreCase("NoExiste");
    }

    @Test
    @DisplayName("getProductsByName Debe retornar productos que coincidan con el nombre")
    void getProductsByName_WhenMatchesExist_ShouldReturnMatchingProducts() {
        // Given
        List<Product> products = ObjectUtils.createProductList();
        when(productRepository.findByNameContainingIgnoreCase("Producto")).thenReturn(products);

        // When
        List<Product> result = productService.getProductsByName("Producto");

        // Then
        assertNotNull(result);
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
        verify(productRepository, times(1)).findByNameContainingIgnoreCase("Producto");
    }

    @Test
    @DisplayName("createProduct Debe crear un producto exitosamente")
    void createProduct_WhenValidRequest_ShouldCreateProduct() {
        // Given
        when(productRepository.findByName("Producto Test")).thenReturn(Optional.empty());
        when(productRepository.save(any(Product.class))).thenReturn(product);

        // When
        Product result = productService.createProduct(product);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Producto Test", result.getName());
        verify(productRepository, times(1)).findByName("Producto Test");
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    @DisplayName("createProduct Debe lanzar BadRequestException cuando el nombre ya existe")
    void createProduct_WhenNameAlreadyExists_ShouldThrowBadRequestException() {
        // Given
        when(productRepository.findByName("Producto Test")).thenReturn(Optional.of(product));

        // When & Then
        assertThrows(BadRequestException.class, () -> productService.createProduct(product));
        verify(productRepository, times(1)).findByName("Producto Test");
        verify(productRepository, never()).save(any(Product.class));
    }

    @Test
    @DisplayName("updateProduct Debe actualizar un producto exitosamente")
    void updateProduct_WhenProductExists_ShouldUpdateProduct() {
        // Given
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        when(productRepository.findByName("Producto Actualizado")).thenReturn(Optional.empty());
        when(productRepository.save(any(Product.class))).thenReturn(productForUpdate);

        // When
        Product result = productService.updateProduct(1L, productForUpdate);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Producto Actualizado", result.getName());
        verify(productRepository, times(1)).findById(1L);
        verify(productRepository, times(1)).findByName("Producto Actualizado");
        verify(productRepository, times(1)).save(any(Product.class));
    }

    @Test
    @DisplayName("updateProduct Debe lanzar NotFoundException cuando el producto no existe")
    void updateProduct_WhenProductNotExists_ShouldThrowNotFoundException() {
        // Given
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(NotFoundException.class, () -> productService.updateProduct(999L, productForUpdate));
        verify(productRepository, times(1)).findById(999L);
        verify(productRepository, never()).save(any(Product.class));
    }

    @Test
    @DisplayName("deleteProduct Debe eliminar un producto exitosamente")
    void deleteProduct_WhenProductExists_ShouldDeleteProduct() {
        // Given
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));
        doNothing().when(productRepository).deleteById(1L);

        // When
        assertDoesNotThrow(() -> productService.deleteProduct(1L));

        // Then
        verify(productRepository, times(1)).findById(1L);
        verify(productRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("deleteProduct Debe lanzar NotFoundException cuando el producto no existe")
    void deleteProduct_WhenProductNotExists_ShouldThrowNotFoundException() {
        // Given
        when(productRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(NotFoundException.class, () -> productService.deleteProduct(999L));
        verify(productRepository, times(1)).findById(999L);
        verify(productRepository, never()).deleteById(anyLong());
    }
}


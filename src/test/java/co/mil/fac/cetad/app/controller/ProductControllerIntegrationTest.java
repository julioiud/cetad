package co.mil.fac.cetad.app.controller;

import co.mil.fac.cetad.app.infrastructure.dto.AuthResponseDTO;
import co.mil.fac.cetad.app.infrastructure.dto.LoginRequestDTO;
import co.mil.fac.cetad.app.infrastructure.dto.ProductRequestDTO;
import co.mil.fac.cetad.app.infrastructure.dto.ProductResponseDTO;
import co.mil.fac.cetad.app.infrastructure.dto.RegisterRequestDTO;
import co.mil.fac.cetad.app.infrastructure.persistence.jpa.ProductJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Julio Martinez
 * @version 1.0.0
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class ProductControllerIntegrationTest {

    @LocalServerPort
    private int port;

    private TestRestTemplate restTemplate;

    @Autowired
    private ProductJpaRepository productRepository;

    private String baseUrl;
    private String authUrl;
    private String token;

    @BeforeEach
    void setUp() {
        baseUrl = "http://localhost:" + port + "/products";
        authUrl = "http://localhost:" + port + "/api/auth";
        restTemplate = new TestRestTemplate();
        productRepository.deleteAll();
        token = getAuthToken();
    }

    private String getAuthToken() {
        // Register user
        RegisterRequestDTO registerRequest = new RegisterRequestDTO("testuser", "password123");
        restTemplate.postForEntity(authUrl + "/register", registerRequest, AuthResponseDTO.class);

        // Login to get token
        LoginRequestDTO loginRequest = new LoginRequestDTO("testuser", "password123");
        ResponseEntity<AuthResponseDTO> loginResponse = restTemplate.postForEntity(
                authUrl + "/login", loginRequest, AuthResponseDTO.class);
        return loginResponse.getBody().getToken();
    }

    private HttpEntity<?> createHttpEntityWithToken(Object body) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        return new HttpEntity<>(body, headers);
    }

    private HttpEntity<?> createHttpEntityWithToken() {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        return new HttpEntity<>(headers);
    }

    @Test
    @DisplayName("GET /products Debe retornar lista vacía cuando no hay productos")
    void getAllProducts_WhenNoProducts_ShouldReturnEmptyList() {
        ResponseEntity<List<ProductResponseDTO>> response = restTemplate.exchange(
                baseUrl, HttpMethod.GET, null,
                new ParameterizedTypeReference<List<ProductResponseDTO>>() {});

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    @DisplayName("GET /products Debe retornar todos los productos")
    void getAllProducts_WhenProductsExist_ShouldReturnAllProducts() {
        // Given
        ProductRequestDTO request1 = ProductRequestDTO.builder()
                .name("Producto 1")
                .description("Descripción 1")
                .build();
        ProductRequestDTO request2 = ProductRequestDTO.builder()
                .name("Producto 2")
                .description("Descripción 2")
                .build();

        restTemplate.exchange(baseUrl, HttpMethod.POST, createHttpEntityWithToken(request1), ProductResponseDTO.class);
        restTemplate.exchange(baseUrl, HttpMethod.POST, createHttpEntityWithToken(request2), ProductResponseDTO.class);

        // When
        ResponseEntity<List<ProductResponseDTO>> response = restTemplate.exchange(
                baseUrl, HttpMethod.GET, null,
                new ParameterizedTypeReference<List<ProductResponseDTO>>() {});

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
    }

    @Test
    @DisplayName("GET /products/{id} Debe retornar producto cuando existe")
    void getProductById_WhenProductExists_ShouldReturnProduct() {
        // Given
        ProductRequestDTO request = ProductRequestDTO.builder()
                .name("Producto Test")
                .description("Descripción Test")
                .build();

        ResponseEntity<ProductResponseDTO> createResponse = restTemplate.exchange(
                baseUrl, HttpMethod.POST, createHttpEntityWithToken(request), ProductResponseDTO.class);
        Long productId = createResponse.getBody().getId();

        // When
        ResponseEntity<ProductResponseDTO> response = restTemplate.exchange(
                baseUrl + "/" + productId, HttpMethod.GET, createHttpEntityWithToken(), ProductResponseDTO.class);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(productId, response.getBody().getId());
        assertEquals("Producto Test", response.getBody().getName());
        assertEquals("Descripción Test", response.getBody().getDescription());
    }

    @Test
    @DisplayName("GET /products/{id} Debe retornar 404 cuando el producto no existe")
    void getProductById_WhenProductNotExists_ShouldReturn404() {
        ResponseEntity<ProductResponseDTO> response = restTemplate.exchange(
                baseUrl + "/999", HttpMethod.GET, createHttpEntityWithToken(), ProductResponseDTO.class);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    @DisplayName("GET /products/search?name={name} - Debe retornar productos que coincidan con el nombre")
    void getProductsByName_WhenProductsExist_ShouldReturnMatchingProducts() {
        // Given
        ProductRequestDTO request1 = ProductRequestDTO.builder()
                .name("Laptop HP")
                .description("Laptop")
                .build();
        ProductRequestDTO request2 = ProductRequestDTO.builder()
                .name("Laptop Dell")
                .description("Laptop")
                .build();
        ProductRequestDTO request3 = ProductRequestDTO.builder()
                .name("Mouse Logitech")
                .description("Mouse")
                .build();

        restTemplate.exchange(baseUrl, HttpMethod.POST, createHttpEntityWithToken(request1), ProductResponseDTO.class);
        restTemplate.exchange(baseUrl, HttpMethod.POST, createHttpEntityWithToken(request2), ProductResponseDTO.class);
        restTemplate.exchange(baseUrl, HttpMethod.POST, createHttpEntityWithToken(request3), ProductResponseDTO.class);

        // When
        ResponseEntity<List<ProductResponseDTO>> response = restTemplate.exchange(
                baseUrl + "/search?name=Laptop", HttpMethod.GET, createHttpEntityWithToken(),
                new ParameterizedTypeReference<List<ProductResponseDTO>>() {});

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(2, response.getBody().size());
    }

    @Test
    @DisplayName("GET /products/search?name={name} Debe retornar lista vacía cuando no hay coincidencias")
    void getProductsByName_WhenNoMatches_ShouldReturnEmptyList() {
        ResponseEntity<List<ProductResponseDTO>> response = restTemplate.exchange(
                baseUrl + "/search?name=NoExiste", HttpMethod.GET, createHttpEntityWithToken(),
                new ParameterizedTypeReference<List<ProductResponseDTO>>() {});

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    @DisplayName("POST /products Debe crear un nuevo producto")
    void createProduct_WhenValidRequest_ShouldCreateProduct() {
        // Given
        ProductRequestDTO request = ProductRequestDTO.builder()
                .name("Nuevo Producto")
                .description("Descripción del nuevo producto")
                .build();

        // When
        ResponseEntity<ProductResponseDTO> response = restTemplate.exchange(
                baseUrl, HttpMethod.POST, createHttpEntityWithToken(request), ProductResponseDTO.class);

        // Then
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getId());
        assertEquals("Nuevo Producto", response.getBody().getName());
        assertEquals("Descripción del nuevo producto", response.getBody().getDescription());
    }

    @Test
    @DisplayName("POST /products Debe retornar 400 cuando el nombre está vacío")
    void createProduct_WhenNameIsBlank_ShouldReturn400() {
        // Given
        ProductRequestDTO request = ProductRequestDTO.builder()
                .name("")
                .description("Descripción")
                .build();

        // When
        ResponseEntity<ProductResponseDTO> response = restTemplate.exchange(
                baseUrl, HttpMethod.POST, createHttpEntityWithToken(request), ProductResponseDTO.class);

        // Then
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    @DisplayName("POST /products Debe retornar 400 cuando el nombre excede 50 caracteres")
    void createProduct_WhenNameExceedsMaxLength_ShouldReturn400() {
        // Given
        ProductRequestDTO request = ProductRequestDTO.builder()
                .name("A".repeat(51))
                .description("Descripción")
                .build();

        // When
        ResponseEntity<ProductResponseDTO> response = restTemplate.exchange(
                baseUrl, HttpMethod.POST, createHttpEntityWithToken(request), ProductResponseDTO.class);

        // Then
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    @DisplayName("POST /products Debe retornar 400 cuando el nombre ya existe")
    void createProduct_WhenNameAlreadyExists_ShouldReturn400() {
        // Given
        ProductRequestDTO request1 = ProductRequestDTO.builder()
                .name("Producto Duplicado")
                .description("Descripción 1")
                .build();
        ProductRequestDTO request2 = ProductRequestDTO.builder()
                .name("Producto Duplicado")
                .description("Descripción 2")
                .build();

        restTemplate.exchange(baseUrl, HttpMethod.POST, createHttpEntityWithToken(request1), ProductResponseDTO.class);

        // When
        ResponseEntity<ProductResponseDTO> response = restTemplate.exchange(
                baseUrl, HttpMethod.POST, createHttpEntityWithToken(request2), ProductResponseDTO.class);

        // Then
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    @DisplayName("PUT /products/{id} Debe actualizar un producto existente")
    void updateProduct_WhenProductExists_ShouldUpdateProduct() {
        // Given
        ProductRequestDTO createRequest = ProductRequestDTO.builder()
                .name("Producto Original")
                .description("Descripción Original")
                .build();

        ResponseEntity<ProductResponseDTO> createResponse = restTemplate.exchange(
                baseUrl, HttpMethod.POST, createHttpEntityWithToken(createRequest), ProductResponseDTO.class);
        Long productId = createResponse.getBody().getId();

        ProductRequestDTO updateRequest = ProductRequestDTO.builder()
                .name("Producto Actualizado")
                .description("Descripción Actualizada")
                .build();

        // When
        ResponseEntity<ProductResponseDTO> response = restTemplate.exchange(
                baseUrl + "/" + productId, HttpMethod.PUT, createHttpEntityWithToken(updateRequest), ProductResponseDTO.class);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(productId, response.getBody().getId());
        assertEquals("Producto Actualizado", response.getBody().getName());
        assertEquals("Descripción Actualizada", response.getBody().getDescription());
    }

    @Test
    @DisplayName("PUT /products/{id} Debe retornar 404 cuando el producto no existe")
    void updateProduct_WhenProductNotExists_ShouldReturn404() {
        // Given
        ProductRequestDTO updateRequest = ProductRequestDTO.builder()
                .name("Producto Actualizado")
                .description("Descripción Actualizada")
                .build();

        // When
        ResponseEntity<ProductResponseDTO> response = restTemplate.exchange(
                baseUrl + "/999", HttpMethod.PUT, createHttpEntityWithToken(updateRequest), ProductResponseDTO.class);

        // Then
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    @DisplayName("PUT /products/{id} Debe retornar 400 cuando el nuevo nombre ya existe en otro producto")
    void updateProduct_WhenNewNameAlreadyExists_ShouldReturn400() {
        // Given
        ProductRequestDTO request1 = ProductRequestDTO.builder()
                .name("Producto 1")
                .description("Descripción 1")
                .build();
        ProductRequestDTO request2 = ProductRequestDTO.builder()
                .name("Producto 2")
                .description("Descripción 2")
                .build();

        ResponseEntity<ProductResponseDTO> createResponse1 = restTemplate.exchange(
                baseUrl, HttpMethod.POST, createHttpEntityWithToken(request1), ProductResponseDTO.class);
        restTemplate.exchange(baseUrl, HttpMethod.POST, createHttpEntityWithToken(request2), ProductResponseDTO.class);

        Long productId1 = createResponse1.getBody().getId();

        ProductRequestDTO updateRequest = ProductRequestDTO.builder()
                .name("Producto 2")
                .description("Descripción Actualizada")
                .build();

        // When
        ResponseEntity<ProductResponseDTO> response = restTemplate.exchange(
                baseUrl + "/" + productId1, HttpMethod.PUT, createHttpEntityWithToken(updateRequest), ProductResponseDTO.class);

        // Then
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    @DisplayName("DELETE /products/{id} Debe eliminar un producto existente")
    void deleteProduct_WhenProductExists_ShouldDeleteProduct() {
        // Given
        ProductRequestDTO request = ProductRequestDTO.builder()
                .name("Producto a Eliminar")
                .description("Descripción")
                .build();

        ResponseEntity<ProductResponseDTO> createResponse = restTemplate.exchange(
                baseUrl, HttpMethod.POST, createHttpEntityWithToken(request), ProductResponseDTO.class);
        Long productId = createResponse.getBody().getId();

        // When
        ResponseEntity<Void> response = restTemplate.exchange(
                baseUrl + "/" + productId, HttpMethod.DELETE, createHttpEntityWithToken(), Void.class);

        // Then
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());

        // Verify product is deleted
        ResponseEntity<ProductResponseDTO> getResponse = restTemplate.exchange(
                baseUrl + "/" + productId, HttpMethod.GET, createHttpEntityWithToken(), ProductResponseDTO.class);
        assertEquals(HttpStatus.NOT_FOUND, getResponse.getStatusCode());
    }

    @Test
    @DisplayName("DELETE /products/{id} Debe retornar 404 cuando el producto no existe")
    void deleteProduct_WhenProductNotExists_ShouldReturn404() {
        ResponseEntity<ProductResponseDTO> response = restTemplate.exchange(
                baseUrl + "/999", HttpMethod.DELETE, createHttpEntityWithToken(), ProductResponseDTO.class);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    @DisplayName("Flujo completo CRUD Crear, leer, actualizar y eliminar")
    void fullCrudFlow_ShouldWorkCorrectly() {
        // 1. Create
        ProductRequestDTO createRequest = ProductRequestDTO.builder()
                .name("Producto CRUD")
                .description("Descripción CRUD")
                .build();

        ResponseEntity<ProductResponseDTO> createResponse = restTemplate.exchange(
                baseUrl, HttpMethod.POST, createHttpEntityWithToken(createRequest), ProductResponseDTO.class);
        assertEquals(HttpStatus.CREATED, createResponse.getStatusCode());
        Long productId = createResponse.getBody().getId();

        // 2. Read
        ResponseEntity<ProductResponseDTO> readResponse = restTemplate.exchange(
                baseUrl + "/" + productId, HttpMethod.GET, createHttpEntityWithToken(), ProductResponseDTO.class);
        assertEquals(HttpStatus.OK, readResponse.getStatusCode());
        assertEquals("Producto CRUD", readResponse.getBody().getName());

        // 3. Update
        ProductRequestDTO updateRequest = ProductRequestDTO.builder()
                .name("Producto CRUD Actualizado")
                .description("Descripción CRUD Actualizada")
                .build();

        ResponseEntity<ProductResponseDTO> updateResponse = restTemplate.exchange(
                baseUrl + "/" + productId, HttpMethod.PUT, createHttpEntityWithToken(updateRequest), ProductResponseDTO.class);
        assertEquals(HttpStatus.OK, updateResponse.getStatusCode());
        assertEquals("Producto CRUD Actualizado", updateResponse.getBody().getName());

        // 4. Delete
        ResponseEntity<Void> deleteResponse = restTemplate.exchange(
                baseUrl + "/" + productId, HttpMethod.DELETE, createHttpEntityWithToken(), Void.class);
        assertEquals(HttpStatus.NO_CONTENT, deleteResponse.getStatusCode());

        // 5. Verify deletion
        ResponseEntity<ProductResponseDTO> verifyResponse = restTemplate.exchange(
                baseUrl + "/" + productId, HttpMethod.GET, createHttpEntityWithToken(), ProductResponseDTO.class);
        assertEquals(HttpStatus.NOT_FOUND, verifyResponse.getStatusCode());
    }
}


package co.mil.fac.cetad.app.controller;

import co.mil.fac.cetad.app.domain.model.Product;
import co.mil.fac.cetad.app.infrastructure.dto.ErrorDTO;
import co.mil.fac.cetad.app.infrastructure.dto.ProductRequestDTO;
import co.mil.fac.cetad.app.infrastructure.dto.ProductResponseDTO;
import co.mil.fac.cetad.app.infrastructure.mapper.ProductMapper;
import co.mil.fac.cetad.app.port.ProductPort;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@AllArgsConstructor
@RestController
@RequestMapping("/products")
@Tag(name = "Productos", description = "API REST para la gestión de productos.")
public class ProductController {

    private final ProductPort productPort;
    private static final ProductMapper mapper = ProductMapper.INSTANCE;

    @Operation(summary = "Obtener todos los productos", description = "Retorna una lista con todos los productos disponibles en el sistema.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponseDTO.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class)))
    })
    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        List<Product> products = productPort.getAllProducts();
        List<ProductResponseDTO> response = products.stream()
                .map(mapper::toProductResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Obtener producto por ID", description = "Retorna la información detallada de un producto específico.", security = @SecurityRequirement(name = "Bearer Authentication"))
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class)))
    })
    @Secured("ROLE_USER")
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@Parameter(description = "Identificador único del producto", required = true, example = "1") @PathVariable Long id) {
        Product product = productPort.getProductById(id)
                .orElseThrow(() -> new co.mil.fac.cetad.app.domain.exception.NotFoundException("Producto no encontrado con ID: " + id));
        return ResponseEntity.ok(mapper.toProductResponseDTO(product));
    }

    @Operation(summary = "Buscar productos por nombre", description = "Retorna una lista de productos que coinciden con el nombre proporcionado.", security = @SecurityRequirement(name = "Bearer Authentication"))
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class)))
    })
    @Secured("ROLE_USER")
    @GetMapping("/search")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByName(@Parameter(description = "Nombre o parte del nombre del producto", required = true, example = "Laptop") @RequestParam String name) {
        List<Product> products = productPort.getProductsByName(name);
        List<ProductResponseDTO> response = products.stream()
                .map(mapper::toProductResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Crear un nuevo producto", description = "Crea un nuevo producto en el sistema.", security = @SecurityRequirement(name = "Bearer Authentication"))
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Producto creado exitosamente.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class)))
    })
    @Secured("ROLE_USER")
    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(@Parameter(description = "Datos del producto a crear", required = true) @Valid @RequestBody ProductRequestDTO productRequestDTO) {
        Product product = mapper.toDomain(productRequestDTO);
        Product created = productPort.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toProductResponseDTO(created));
    }

    @Operation(summary = "Actualizar un producto existente", description = "Actualiza la información de un producto existente.", security = @SecurityRequirement(name = "Bearer Authentication"))
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Operación exitosa.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ProductResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class)))
    })
    @Secured("ROLE_USER")
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(@Parameter(description = "Identificador único del producto", required = true, example = "1") @PathVariable Long id, @Parameter(description = "Datos actualizados del producto", required = true) @Valid @RequestBody ProductRequestDTO productRequestDTO) {
        Product product = mapper.toDomain(productRequestDTO);
        Product updated = productPort.updateProduct(id, product);
        return ResponseEntity.ok(mapper.toProductResponseDTO(updated));
    }

    @Operation(summary = "Eliminar un producto", description = "Elimina permanentemente un producto del sistema.", security = @SecurityRequirement(name = "Bearer Authentication"))
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Operación exitosa."),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class)))
    })
    @Secured("ROLE_USER")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@Parameter(description = "Identificador único del producto", required = true, example = "1") @PathVariable Long id) {
        productPort.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}


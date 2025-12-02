package co.mil.fac.cetad.app.controller;

import co.mil.fac.cetad.app.domain.model.User;
import co.mil.fac.cetad.app.infrastructure.dto.AuthResponseDTO;
import co.mil.fac.cetad.app.infrastructure.dto.ErrorDTO;
import co.mil.fac.cetad.app.infrastructure.dto.LoginRequestDTO;
import co.mil.fac.cetad.app.infrastructure.dto.RegisterRequestDTO;
import co.mil.fac.cetad.app.port.UserPort;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Autenticación", description = "API REST para autenticación y registro de usuarios.")
public class AuthController {

    private final UserPort userPort;

    @Operation(summary = "Registrar un nuevo usuario", description = "Crea un nuevo usuario en el sistema y retorna un token JWT.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuario registrado exitosamente.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuthResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida. Errores de validación o username ya en uso.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class)))
    })
    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(@Parameter(description = "Datos del usuario a registrar", required = true) @Valid @RequestBody RegisterRequestDTO registerRequest) {
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(registerRequest.getPassword());
        
        String token = userPort.register(user);
        
        AuthResponseDTO response = new AuthResponseDTO(token, "Bearer", user.getUsername());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Iniciar sesión", description = "Autentica un usuario y retorna un token JWT.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Autenticación exitosa.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuthResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "Credenciales inválidas.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida. Errores de validación.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class))),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor.", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorDTO.class)))
    })
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Parameter(description = "Credenciales de acceso", required = true) @Valid @RequestBody LoginRequestDTO loginRequest) {
        String token = userPort.login(loginRequest.getUsername(), loginRequest.getPassword());
        
        AuthResponseDTO response = new AuthResponseDTO(token, "Bearer", loginRequest.getUsername());
        return ResponseEntity.ok(response);
    }
}


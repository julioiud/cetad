package co.mil.fac.cetad.app.infrastructure.config;

import co.mil.fac.cetad.app.port.ProductRepository;
import co.mil.fac.cetad.app.port.UserRepository;
import co.mil.fac.cetad.app.port.AuthenticationService;
import co.mil.fac.cetad.app.port.JwtTokenGenerator;
import co.mil.fac.cetad.app.port.PasswordEncoder;
import co.mil.fac.cetad.app.service.ProductService;
import co.mil.fac.cetad.app.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de servicios de negocio
 * Mantiene los servicios libres de anotaciones de Spring (arquitectura hexagonal pura)
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
@Configuration
public class ServiceConfig {

    @Bean
    public ProductService productService(ProductRepository productRepository) {
        return new ProductService(productRepository);
    }

    @Bean
    public UserService userService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtTokenGenerator jwtTokenGenerator,
            AuthenticationService authenticationService) {
        return new UserService(userRepository, passwordEncoder, jwtTokenGenerator, authenticationService);
    }
}


package co.mil.fac.cetad.app.service;

import co.mil.fac.cetad.app.domain.exception.BadRequestException;
import co.mil.fac.cetad.app.domain.model.User;
import co.mil.fac.cetad.app.port.UserRepository;
import co.mil.fac.cetad.app.port.AuthenticationService;
import co.mil.fac.cetad.app.port.JwtTokenGenerator;
import co.mil.fac.cetad.app.port.PasswordEncoder;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Servicio de lógica de negocio para usuarios y autenticación
 * No depende de infraestructura, solo del dominio
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
@Slf4j
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenGenerator jwtTokenGenerator;
    private final AuthenticationService authenticationService;

    public String register(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new BadRequestException("El username ya está en uso");
        }

        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        user.setEnabled(true);

        User savedUser = userRepository.save(user);

        return jwtTokenGenerator.generateToken(savedUser.getUsername());
    }

    public String login(String username, String password) {
        authenticationService.authenticate(username, password);
        return jwtTokenGenerator.generateToken(username);
    }
}


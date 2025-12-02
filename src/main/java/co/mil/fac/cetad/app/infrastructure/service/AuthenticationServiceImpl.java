package co.mil.fac.cetad.app.infrastructure.service;

import co.mil.fac.cetad.app.port.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Component;

/**
 * Implementación de AuthenticationService del dominio
 * Adapta Spring Security AuthenticationManager al dominio
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
@Component
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final AuthenticationManager authenticationManager;

    @Override
    public void authenticate(String username, String password) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );
    }
}


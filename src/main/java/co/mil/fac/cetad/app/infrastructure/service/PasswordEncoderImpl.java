package co.mil.fac.cetad.app.infrastructure.service;

import co.mil.fac.cetad.app.port.PasswordEncoder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Implementación de PasswordEncoder del dominio
 * Adapta Spring Security PasswordEncoder al dominio
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
@Component
@RequiredArgsConstructor
public class PasswordEncoderImpl implements PasswordEncoder {

    private final org.springframework.security.crypto.password.PasswordEncoder springPasswordEncoder;

    @Override
    public String encode(CharSequence rawPassword) {
        return springPasswordEncoder.encode(rawPassword);
    }
}


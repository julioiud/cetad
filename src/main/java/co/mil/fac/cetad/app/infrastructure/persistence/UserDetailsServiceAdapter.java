package co.mil.fac.cetad.app.infrastructure.persistence;

import co.mil.fac.cetad.app.infrastructure.persistence.entity.UserEntity;
import co.mil.fac.cetad.app.infrastructure.persistence.jpa.UserJpaRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Adaptador de UserDetailsService para Spring Security
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
@Service
@AllArgsConstructor
public class UserDetailsServiceAdapter implements UserDetailsService {

    private final UserJpaRepository userJpaRepository;

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userJpaRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

        return User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .disabled(!user.getEnabled())
                .authorities("ROLE_USER")
                .build();
    }
}


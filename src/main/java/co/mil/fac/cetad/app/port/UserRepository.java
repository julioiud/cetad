package co.mil.fac.cetad.app.port;

import co.mil.fac.cetad.app.domain.model.User;

import java.util.Optional;

/**
 * Puerto de salida para persistencia de usuarios
 * Define las operaciones de persistencia sin depender de infraestructura
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
public interface UserRepository {

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    User save(User user);
}


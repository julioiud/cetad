package co.mil.fac.cetad.app.infrastructure.persistence;

import co.mil.fac.cetad.app.domain.model.User;
import co.mil.fac.cetad.app.port.UserRepository;
import co.mil.fac.cetad.app.infrastructure.persistence.entity.UserEntity;
import co.mil.fac.cetad.app.infrastructure.persistence.jpa.UserJpaRepository;
import co.mil.fac.cetad.app.infrastructure.persistence.mapper.UserEntityMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Implementación del repositorio de usuarios
 * Adapta las entidades JPA al modelo de dominio
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
@Repository
@AllArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final UserJpaRepository jpaRepository;
    private static final UserEntityMapper mapper = UserEntityMapper.INSTANCE;

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findByUsername(String username) {
        return jpaRepository.findByUsername(username)
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByUsername(String username) {
        return jpaRepository.existsByUsername(username);
    }

    @Override
    @Transactional
    public User save(User user) {
        UserEntity entity = mapper.toEntityWithPassword(user);
        UserEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }
}


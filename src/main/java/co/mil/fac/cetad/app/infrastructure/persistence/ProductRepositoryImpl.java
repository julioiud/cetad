package co.mil.fac.cetad.app.infrastructure.persistence;

import co.mil.fac.cetad.app.domain.model.Product;
import co.mil.fac.cetad.app.port.ProductRepository;
import co.mil.fac.cetad.app.infrastructure.persistence.entity.ProductEntity;
import co.mil.fac.cetad.app.infrastructure.persistence.jpa.ProductJpaRepository;
import co.mil.fac.cetad.app.infrastructure.persistence.mapper.ProductEntityMapper;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementación del repositorio de productos
 * Adapta las entidades JPA al modelo de dominio
 * 
 * @author Julio Martinez
 * @version 1.0.0
 */
@Repository
@AllArgsConstructor
public class ProductRepositoryImpl implements ProductRepository {

    private final ProductJpaRepository jpaRepository;
    private static final ProductEntityMapper mapper = ProductEntityMapper.INSTANCE;

    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return mapper.toDomainList(jpaRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Product> findByName(String name) {
        return jpaRepository.findByName(name)
                .map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Product> findByNameContainingIgnoreCase(String name) {
        return mapper.toDomainList(jpaRepository.findByNameContainingIgnoreCase(name));
    }

    @Override
    @Transactional
    public Product save(Product product) {
        ProductEntity entity = mapper.toEntity(product);
        ProductEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}


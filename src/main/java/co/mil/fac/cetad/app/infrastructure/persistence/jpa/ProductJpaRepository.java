package co.mil.fac.cetad.app.infrastructure.persistence.jpa;

import co.mil.fac.cetad.app.infrastructure.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductJpaRepository extends JpaRepository<ProductEntity, Long> {
    
    Optional<ProductEntity> findByName(String name);
    
    List<ProductEntity> findByNameContainingIgnoreCase(String name);
}


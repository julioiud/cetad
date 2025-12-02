package co.mil.fac.cetad.app.infrastructure.persistence.mapper;

import co.mil.fac.cetad.app.domain.model.Product;
import co.mil.fac.cetad.app.infrastructure.persistence.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface ProductEntityMapper {

    ProductEntityMapper INSTANCE = Mappers.getMapper(ProductEntityMapper.class);

    Product toDomain(ProductEntity entity);

    ProductEntity toEntity(Product domain);

    List<Product> toDomainList(List<ProductEntity> entities);

    List<ProductEntity> toEntityList(List<Product> domains);
}


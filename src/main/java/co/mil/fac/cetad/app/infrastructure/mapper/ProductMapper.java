package co.mil.fac.cetad.app.infrastructure.mapper;

import co.mil.fac.cetad.app.domain.model.Product;
import co.mil.fac.cetad.app.infrastructure.dto.ProductRequestDTO;
import co.mil.fac.cetad.app.infrastructure.dto.ProductResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface ProductMapper {

    ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);

    ProductResponseDTO toProductResponseDTO(Product product);

    List<ProductResponseDTO> toProductResponseDTOList(List<Product> products);

    @Mapping(target = "id", ignore = true)
    Product toDomain(ProductRequestDTO dto);

    @Mapping(target = "id", ignore = true)
    void updateDomainFromDTO(ProductRequestDTO dto, @MappingTarget Product product);
}


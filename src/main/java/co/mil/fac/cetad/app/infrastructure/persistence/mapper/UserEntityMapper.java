package co.mil.fac.cetad.app.infrastructure.persistence.mapper;

import co.mil.fac.cetad.app.domain.model.User;
import co.mil.fac.cetad.app.infrastructure.persistence.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserEntityMapper {

    UserEntityMapper INSTANCE = Mappers.getMapper(UserEntityMapper.class);

    User toDomain(UserEntity entity);

    @Mapping(target = "password", ignore = true)
    UserEntity toEntity(User domain);

    default UserEntity toEntityWithPassword(User domain) {
        UserEntity entity = toEntity(domain);
        if (domain.getPassword() != null) {
            entity.setEncodedPassword(domain.getPassword());
        }
        return entity;
    }
}


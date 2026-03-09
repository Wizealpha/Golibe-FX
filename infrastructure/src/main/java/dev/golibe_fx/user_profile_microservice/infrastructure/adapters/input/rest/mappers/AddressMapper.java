package dev.golibe_fx.user_profile_microservice.infrastructure.adapters.input.rest.mappers;

import dev.golibe_fx.api.core.userprofile.dto.ApiAddress;
import dev.golibe_fx.user_profile_microservice.domain.vo.Address;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.mapstruct.factory.Mappers;

/**
 * Dedicated mapper for Address value object <-> API Address DTO.
 * Reusable across mappers (e.g., UserProfileMapper, OrderMapper if needed).
 */
@Mapper(componentModel = "spring")
public interface AddressMapper {
    AddressMapper INSTANCE = Mappers.getMapper(AddressMapper.class);
    ApiAddress toApi(Address domain);
    Address toDomain(ApiAddress dto);
}


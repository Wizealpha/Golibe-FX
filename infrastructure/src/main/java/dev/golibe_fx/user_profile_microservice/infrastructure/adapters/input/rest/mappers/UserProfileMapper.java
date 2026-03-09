package dev.golibe_fx.user_profile_microservice.infrastructure.adapters.input.rest.mappers;

import dev.golibe_fx.api.core.userprofile.dto.UserProfileResponse;
import dev.golibe_fx.api.core.userprofile.dto.UserStatus;
import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import dev.golibe_fx.user_profile_microservice.domain.vo.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDate;
import java.util.UUID;

/**
 * MapStruct mapper for UserProfile <-> API DTOs.
 * Uses AddressMapper for Address conversions.
 */
@Mapper(
        componentModel = "spring",
        uses = { AddressMapper.class },
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface UserProfileMapper {

    // ---------------- Domain -> API ----------------
    @Mappings({
            @Mapping(target = "userId", expression = "java(domain.getUserId().getValue().toString())"),
            @Mapping(target = "username", expression = "java(domain.getUsername().getValue())"),
            @Mapping(target = "email", expression = "java(domain.getEmail().getEmail())"),
            @Mapping(target = "phoneNumber", expression = "java(domain.getPhoneNumber().getValue())"),
            @Mapping(target = "dateOfBirth", expression = "java(domain.getDateOfBirth() != null ? domain.getDateOfBirth().toString() : null)"),
            @Mapping(target = "status", expression = "java(map(domain.getStatus()))"),
            @Mapping(target = "failedLoginAttempts", source = "failedLoginAttempts"),
            @Mapping(target = "createdAt", source = "createdAt"),
            @Mapping(target = "updatedAt", source = "updatedAt"),
            @Mapping(target = "serviceAddress", ignore = true)
    })
    UserProfileResponse domainToApi(UserProfile domain);

    // ---------------- API -> Domain ----------------
    // Use rehydrate factory, since API supplies full state
    default UserProfile apiToDomain(UserProfileResponse dto) {
        return UserProfile.rehydrate(
                new UserId(UUID.fromString(dto.userId())),
                new Username(dto.username()),
                new EmailAddress(dto.email()),
                new PhoneNumber(dto.phoneNumber()),
                dto.address() != null ? AddressMapper.INSTANCE.toDomain(dto.address()) : null, // ⚠️ FIX THIS NEXT
                dto.dateOfBirth() != null ? new DateOfBirth(LocalDate.parse(dto.dateOfBirth())) : null,
                map(dto.status()),
                dto.failedLoginAttempts(),
                dto.createdAt(),
                dto.updatedAt()
        );
    }

    // ---------------- Enum mapping ----------------
    default UserStatus map(UserProfile.Status status) {
        return status != null ? UserStatus.valueOf(status.name()) : null;
    }

    default UserProfile.Status map(UserStatus status) {
        return status != null ? UserProfile.Status.valueOf(status.name()) : null;
    }
}

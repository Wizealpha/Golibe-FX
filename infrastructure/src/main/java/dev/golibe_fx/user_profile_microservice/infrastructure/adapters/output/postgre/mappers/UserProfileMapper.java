package dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.postgre.mappers;

import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import dev.golibe_fx.user_profile_microservice.domain.vo.*;
import dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.postgre.entity.UserProfileEntityJpa;

/**
 * Dual mapper for converting between domain aggregate and persistence entities (JPA + R2DBC).
 *
 * - Always use UserProfile.rehydrate(...) for safe domain reconstruction.
 * - Prevents accidental event creation during persistence loads.
 */
public class UserProfileMapper {

    // ============================================
    // Domain → JPA Entity
    // ============================================
    public static UserProfileEntityJpa toJpaEntity(UserProfile domain) {
        if (domain == null) return null;

        UserProfileEntityJpa entity = new UserProfileEntityJpa();
        entity.setUserId(domain.getUserId().getValue());
        entity.setUsername(domain.getUsername().getValue());
        entity.setEmail(domain.getEmail().getEmail());
        entity.setPhoneNumber(domain.getPhoneNumber().getValue());
        entity.setStreet(domain.getAddress().getStreet());
        entity.setCity(domain.getAddress().getCity());
        entity.setCountry(domain.getAddress().getCountry());
        entity.setDateOfBirth(domain.getDateOfBirth().value());
        entity.setStatus(UserProfileEntityJpa.Status.valueOf(domain.getStatus().name()));
        entity.setFailedLoginAttempts(domain.getFailedLoginAttempts());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());
        return entity;
    }

    // ============================================
    // JPA Entity → Domain
    // ============================================
    public static UserProfile toDomain(UserProfileEntityJpa entity) {
        if (entity == null) return null;

        return UserProfile.rehydrate(
                new UserId(entity.getUserId()),
                new Username(entity.getUsername()),
                new EmailAddress(entity.getEmail()),
                new PhoneNumber(entity.getPhoneNumber()),
                new Address(entity.getStreet(), entity.getCity(), entity.getCountry()),
                new DateOfBirth(entity.getDateOfBirth()),
                //false, // TODO: map kycVerified when modeled
                UserProfile.Status.valueOf(entity.getStatus().name()),
                entity.getFailedLoginAttempts(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

}

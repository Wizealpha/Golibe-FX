package dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.postgre.repository;

import dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.postgre.entity.UserProfileEntityJpa;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;
import java.util.UUID;

public interface JpaUserProfileRepository extends JpaRepository<UserProfileEntityJpa, UUID> {
    Optional<UserProfileEntityJpa> findByEmail(String email);
    List<UserProfileEntityJpa> findAllByStatus(UserProfileEntityJpa.Status status);
}


package dev.golibe_fx.user_profile_microservice.application.ports.out;

import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import dev.golibe_fx.user_profile_microservice.domain.vo.UserId;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Reactive Output Port for UserProfile persistence.
 * Exposes fully reactive repository operations to the application layer.
 */
public interface UserProfileManagementRepositoryOutputPort {

    // ---------------- Create / Update ----------------
    Mono<UserProfile> save(UserProfile userProfile);

    // ---------------- Read ----------------
    Mono<UserProfile> findById(UserId id);
    Mono<UserProfile> findByEmail(String email);
    Flux<UserProfile> findAllByStatus(UserProfile.Status status);

    // ---------------- Delete ----------------
    Mono<Void> delete(UserProfile userProfile);
}

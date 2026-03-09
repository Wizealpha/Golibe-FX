package dev.golibe_fx.user_profile_microservice.application.usecases;

import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import dev.golibe_fx.user_profile_microservice.domain.vo.*;

import java.util.List;
import java.util.Optional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/// src/main/java/dev/golibe_fx/user_profile_microservice/application/usecases/UserProfileManagementUseCase.java
public interface UserProfileManagementUseCase {
    Mono<UserProfile> createUserProfile(UserId id, Username username, EmailAddress email,
                                        PhoneNumber phone, Address address, DateOfBirth dob);

    Mono<UserProfile> findById(UserId userId);
    Mono<UserProfile> findByEmail(String email);
    Flux<UserProfile> findAllByStatus(UserProfile.Status status);

    Mono<UserProfile> updateContact(UserId userId, EmailAddress email, PhoneNumber phone);
    Mono<UserProfile> updateAddress(UserId userId, Address address);
    Mono<UserProfile> updateUsername(UserId userId, Username username);
    Mono<UserProfile> updateDateOfBirth(UserId userId, DateOfBirth dob);

    Mono<UserProfile> softDelete(UserId userId, String reason);
    Mono<UserProfile> restore(UserId userId);
    Mono<Void> hardDelete(UserId userId);

    Mono<UserProfile> lock(UserId userId, String reason);
    Mono<UserProfile> unlock(UserId userId);
    Mono<UserProfile> suspend(UserId userId, String reason);
    Mono<UserProfile> reactivate(UserId userId);
    Mono<UserProfile> deactivate(UserId userId, String reason);

    Mono<UserProfile> registerFailedLogin(UserId userId, int attempts);
    Mono<UserProfile> resetFailedLogins(UserId userId);
    Mono<UserProfile> forceLock(UserId userId, String reason);
    Mono<UserProfile> forceUnlock(UserId userId);
}

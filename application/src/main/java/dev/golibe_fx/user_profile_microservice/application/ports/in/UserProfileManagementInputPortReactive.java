package dev.golibe_fx.user_profile_microservice.application.ports.in;

import dev.golibe_fx.user_profile_microservice.application.ports.out.DomainEventPublisherOutputPort;
import dev.golibe_fx.user_profile_microservice.application.ports.out.TimeProvider;
import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import dev.golibe_fx.user_profile_microservice.application.usecases.UserProfileManagementUseCase;
import dev.golibe_fx.user_profile_microservice.domain.event.DomainEvent;
import dev.golibe_fx.user_profile_microservice.domain.service.impl.DefaultUserProfileManagementService;
import dev.golibe_fx.user_profile_microservice.domain.service.UserProfileDomainService;
import dev.golibe_fx.user_profile_microservice.domain.vo.*;
import dev.golibe_fx.user_profile_microservice.domain.event.UserProfileCreatedEvent;
import dev.golibe_fx.user_profile_microservice.application.ports.out.UserProfileManagementRepositoryOutputPort;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

/**
 * Reactive Input Port implementing UserProfileManagementUseCase.
 * Orchestrates domain service, repository output port, with fully reactive types.
 */


/**
 * Reactive Input Port implementing UserProfileManagementUseCase.
 * Orchestrates domain service + repository + event publication.
 *
 * Event Publication Strategy:
 * - Aggregate (UserProfile) records domain events during behavior (create, updates, etc.)
 * - We pull uncommitted events AFTER we build the aggregate but BEFORE save (so we keep
 *   a stable snapshot of what should be published if persistence succeeds).
 * - After a successful save we publish each event (fire-and-forget via the output port).
 *
 * NOTE:
 * - If you need stronger consistency (e.g. no lost events on publisher failure), implement
 *   an Outbox pattern instead of direct publish here.
 */

//@Service
public class UserProfileManagementInputPortReactive implements UserProfileManagementUseCase {

    private final UserProfileDomainService domainService;
    private final UserProfileManagementRepositoryOutputPort repository;
    private final DomainEventPublisherOutputPort eventPublisher;
    private final TimeProvider timeProvider;

    public UserProfileManagementInputPortReactive(
            UserProfileDomainService domainService,
            UserProfileManagementRepositoryOutputPort repository,
            DomainEventPublisherOutputPort eventPublisher,
            TimeProvider timeProvider




    ) {
        this.domainService = domainService;
        this.repository = repository;
        this.eventPublisher = eventPublisher;
        this.timeProvider = timeProvider;
    }

    // ---------------- Create ----------------
    // 1. Let the domain layer create the aggregate (this records UserProfileCreatedEvent internally)
    // 2. Pull (and clear) uncommitted events BEFORE persistence, so we have a durable reference.
    //    We only publish them if the save succeeds.
    // 3. Persist, then publish events on success
    // Publish all captured events (if the save actually succeeded and returned a non-null entity)

    @Override
   //@Transactional
    public Mono<UserProfile> createUserProfile(UserId id, Username username, EmailAddress email,
                                               PhoneNumber phone, Address address, DateOfBirth dob) {
        // 1. Let the domain layer create the aggregate (this records UserProfileCreatedEvent internally)
        UserProfile profile = domainService.createUserProfile(id, username, email, phone, address, dob);
        // 2. Pull (and clear) uncommitted events BEFORE persistence, so we have a durable reference.
        //    We only publish them if the save succeeds.
        List<DomainEvent> eventsToPublish = profile.pullUncommittedEvents();

        // 3. Persist, then publish events on success
        return repository.save(profile)
                .doOnSuccess(savedFestival -> {
                    // Publish all captured events (if the save actually succeeded and returned a non-null entity)
                    for (DomainEvent event : eventsToPublish) {
                        eventsToPublish.forEach(eventPublisher::publish);
                    }
                });

    }

    /*
     * Alternative to allow event publication failures to propagate into the reactive chain:
     *
     * return repository.save(profile)
     *        .flatMap(saved -> {
     *            return Flux.fromIterable(eventsToPublish)
     *                       .doOnNext(eventPublisher::publish)
     *                       .then(Mono.just(saved));
     *        });
     *
     * But since eventPublisher.publish(...) currently returns void and is async underneath (Kafka),
     * we treat it as side-effect (fire-and-forget).
     */

    // ---------------- Read (repository-related) ----------------
    @Override
    public Mono<UserProfile> findById(UserId id) {
        return repository.findById(id);
    }

    @Override
    public Mono<UserProfile> findByEmail(String email) {
        return repository.findByEmail(email);
    }

    @Override
    public Flux<UserProfile> findAllByStatus(UserProfile.Status status) {
        return repository.findAllByStatus(status);
    }

    // ---------------- Update ----------------
    @Override
    //@Transactional
    public Mono<UserProfile> updateContact(UserId id, EmailAddress email, PhoneNumber phone) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(profile -> domainService.updateContact(profile, email, phone))
                .flatMap(repository::save);
    }

    @Override
   // @Transactional
    public Mono<UserProfile> updateAddress(UserId id, Address address) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(profile -> domainService.updateAddress(profile, address))
                .flatMap(repository::save);
    }

    @Override
   // @Transactional
    public Mono<UserProfile> updateUsername(UserId id, Username username) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(profile -> domainService.updateUsername(profile, username))
                .flatMap(repository::save);
    }

    @Override
    //@Transactional
    public Mono<UserProfile> updateDateOfBirth(UserId id, DateOfBirth dob) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(profile -> domainService.updateDateOfBirth(profile, dob))
                .flatMap(repository::save);
    }

    // ---------------- Delete / Lifecycle ----------------
    @Override
    //@Transactional
    public Mono<UserProfile> softDelete(UserId id, String reason) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(profile -> domainService.softDelete(profile, reason))
                .flatMap(repository::save);
    }

    @Override
    //@Transactional
    public Mono<UserProfile> restore(UserId id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(domainService::restore)
                .flatMap(repository::save);
    }

    @Override
    //@Transactional
    public Mono<Void> hardDelete(UserId id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .flatMap(profile -> repository.delete(profile)
                        .then(Mono.fromRunnable(() -> domainService.hardDelete(profile))));
    }

    @Override
    //@Transactional
    public Mono<UserProfile> lock(UserId id, String reason) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(profile -> domainService.lock(profile, reason))
                .flatMap(repository::save);
    }

    @Override
    //@Transactional
    public Mono<UserProfile> unlock(UserId id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(domainService::unlock)
                .flatMap(repository::save);
    }

    @Override
    //@Transactional
    public Mono<UserProfile> suspend(UserId id, String reason) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(profile -> domainService.suspend(profile, reason))
                .flatMap(repository::save);
    }

    @Override
    //@Transactional
    public Mono<UserProfile> reactivate(UserId id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(domainService::reactivate)
                .flatMap(repository::save);
    }

    @Override
    //@Transactional
    public Mono<UserProfile> deactivate(UserId id, String reason) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(profile -> domainService.deactivate(profile, reason))
                .flatMap(repository::save);
    }

    // ---------------- Security / Login Attempts ----------------
    @Override
    //@Transactional
    public Mono<UserProfile> registerFailedLogin(UserId id, int lockAfterAttempts) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(profile -> domainService.registerFailedLogin(profile, lockAfterAttempts))
                .flatMap(repository::save);
    }

    @Override
    //@Transactional
    public Mono<UserProfile> resetFailedLogins(UserId id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(domainService::resetFailedLogins)
                .flatMap(repository::save);
    }

    @Override
    //@Transactional
    public Mono<UserProfile> forceLock(UserId id, String reason) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(profile -> domainService.forceLock(profile, reason))
                .flatMap(repository::save);
    }

    @Override
    //@Transactional
    public Mono<UserProfile> forceUnlock(UserId id) {
        return repository.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("User not found: " + id)))
                .map(domainService::forceUnlock)
                .flatMap(repository::save);
    }
}

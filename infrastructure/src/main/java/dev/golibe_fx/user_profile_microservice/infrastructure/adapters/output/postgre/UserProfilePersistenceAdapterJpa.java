package dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.postgre;

import dev.golibe_fx.user_profile_microservice.application.ports.out.UserProfileManagementRepositoryOutputPort;
import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import dev.golibe_fx.user_profile_microservice.domain.vo.UserId;
import dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.postgre.entity.UserProfileEntityJpa;
import dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.postgre.mappers.UserProfileMapper;
import dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.postgre.repository.JpaUserProfileRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.function.Supplier;


@Component
@Profile({"local-jdbc", "docker-jdbc"})
public class UserProfilePersistenceAdapterJpa implements UserProfileManagementRepositoryOutputPort {

    private final JpaUserProfileRepository repository;
    private final TransactionTemplate txTemplate;

    public UserProfilePersistenceAdapterJpa(JpaUserProfileRepository repository,TransactionTemplate transactionTemplate) {

        this.repository = repository;

        this.txTemplate = transactionTemplate;
    }


//    this is a `reactive bridge` save method.
//    blocking repository call wrapped in a transaction via TransactionTemplate.
//    Uses Mono.defer for true laziness (no premature execution when the pipeline is assembled).
//    Enforces execution on boundedElastic.
    //Avoids an extra map if the transaction failed (emit error early).
@Override
public Mono<UserProfile> save(UserProfile domain) {
    return Mono.defer(() ->
                    Mono.fromCallable(() ->
                            txTemplate.execute(status ->
                                    repository.save(UserProfileMapper.toJpaEntity(domain))
                            )
                    )
            )
            .subscribeOn(Schedulers.boundedElastic())

            // Translate specific unique / integrity failures first
            .onErrorMap(DataIntegrityViolationException.class,
                    ex -> new DuplicateKeyException("UserProfile uniqueness violation: " + ex.getMessage(), ex))

            // Continue the normal happy path mapping
            .flatMap(savedEntity -> {
                if (savedEntity == null) {
                    return Mono.error(new IllegalStateException(
                            "Transaction returned null entity when saving UserProfile " + domain.getUserId()));
                }
                return Mono.just(UserProfileMapper.toDomain(savedEntity));
            })

            // (Optional) further refinement for other low-level exceptions can go here
            ;
}

    @Override
    public Mono<UserProfile> findById(UserId id) {
        return blocking(() -> repository.findById(id.getValue())
                .map(UserProfileMapper::toDomain)
                .orElse(null))
                .flatMap(Mono::justOrEmpty); // turn null into Mono.empty
    }

    @Override
    public Mono<UserProfile> findByEmail(String email) {
        return blocking(() -> repository.findByEmail(email)
                .map(UserProfileMapper::toDomain)
                .orElse(null))
                .flatMap(Mono::justOrEmpty);
    }

    @Override
    public Flux<UserProfile> findAllByStatus(UserProfile.Status status) {
        return blocking(() ->
                repository.findAllByStatus(
                        UserProfileEntityJpa.Status.valueOf(status.name())
                )
        ).flatMapMany(list -> Flux.fromIterable(list)
                .map(UserProfileMapper::toDomain));
    }

    @Override
    public Mono<Void> delete(UserProfile userProfile) {
        return Mono.fromRunnable(() ->
                        repository.delete(UserProfileMapper.toJpaEntity(userProfile))
                )
                .subscribeOn(Schedulers.boundedElastic())
                .then();
    }

    private <T> Mono<T> blocking(Supplier<T> supplier) {
        return Mono.fromSupplier(supplier)
                .subscribeOn(Schedulers.boundedElastic());
    }
}
package dev.golibe_fx.user_profile_microservice.infrastructure.config;

import dev.golibe_fx.user_profile_microservice.application.ports.in.UserProfileManagementInputPortReactive;
import dev.golibe_fx.user_profile_microservice.application.ports.out.DomainEventPublisherOutputPort;
import dev.golibe_fx.user_profile_microservice.application.ports.out.TimeProvider;
import dev.golibe_fx.user_profile_microservice.application.ports.out.UserProfileManagementRepositoryOutputPort;
import dev.golibe_fx.user_profile_microservice.application.usecases.UserProfileManagementUseCase;
import dev.golibe_fx.user_profile_microservice.domain.event.DomainEvent;
import dev.golibe_fx.user_profile_microservice.domain.service.UserProfileDomainService;
import dev.golibe_fx.user_profile_microservice.domain.service.impl.DefaultUserProfileManagementService;
import dev.golibe_fx.user_profile_microservice.domain.specification.AdultAgeSpecification;
import dev.golibe_fx.user_profile_microservice.domain.specification.EmailFormatSpecification;
import dev.golibe_fx.user_profile_microservice.domain.specification.PasswordStrengthSpecification;
import dev.golibe_fx.user_profile_microservice.domain.specification.PhoneNumberSpecification;
import dev.golibe_fx.user_profile_microservice.domain.specification.UsernameFormatSpecification;
import dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.messaging.kafka.EventMapperRegistry;
import dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.messaging.kafka.EventMappers.AvroEventMapper;
import dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.messaging.kafka.KafkaDomainEventPublisherAdapter;
import dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.timeprovider.SystemTimeProvider;
import org.apache.avro.specific.SpecificRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaTemplate;

import java.util.List;

/**
 * Central Spring configuration for the User Profile microservice.
 *
 * Registers:
 *  - Domain specifications (validation / formatting rules)
 *  - Domain service (pure business logic)
 *  - Application use case (input port implementation)
 *  - Time provider
 *  - Event mapper registry + Kafka publisher adapter
 *
 * NOTE:
 *  The domain layer stays framework-agnostic; specs are provided as Spring beans here.
 *  If later the domain service is extended to use password / username specs, just
 *  adjust the factory method signature and pass them in.
 */
@Configuration
public class UserProfileServiceConfig {

    /* =========================================================
     * Specification Beans
     * ========================================================= */

    @Bean
    public EmailFormatSpecification emailFormatSpecification() {
        return new EmailFormatSpecification();
    }

    @Bean
    public PhoneNumberSpecification phoneNumberSpecification() {
        return new PhoneNumberSpecification();
    }

    @Bean
    public UsernameFormatSpecification usernameFormatSpecification() {
        return new UsernameFormatSpecification();
    }

    @Bean
    public PasswordStrengthSpecification passwordStrengthSpecification() {
        return new PasswordStrengthSpecification();
    }

    @Bean
    public AdultAgeSpecification adultAgeSpecification(
            @Value("${user-profile.spec.min-adult-age:18}") int minimumAge) {
        return new AdultAgeSpecification(minimumAge);
    }

    /* =========================================================
     * Domain Service
     * ========================================================= */

    /**
     * Create the domain service.
     *
     * Currently the domain service requires only the email, phone and adult age specifications.
     * If/when you extend {@link DefaultUserProfileManagementService} to enforce username/password
     * rules at the domain level, add the corresponding constructor parameters here.
     */
    @Bean
    public UserProfileDomainService userProfileDomainService(EmailFormatSpecification emailSpec,
                                                             PhoneNumberSpecification phoneSpec,
                                                             AdultAgeSpecification adultAgeSpec
                                                             /* , UsernameFormatSpecification usernameSpec,
                                                                PasswordStrengthSpecification passwordSpec */) {
        return new DefaultUserProfileManagementService(emailSpec, phoneSpec, adultAgeSpec);
        // For future (if constructor updated):
        // return new DefaultUserProfileManagementService(emailSpec, phoneSpec, adultAgeSpec, usernameSpec, passwordSpec);
    }

    /* =========================================================
     * Application Use Case (Input Port Implementation)
     * ========================================================= */

    @Bean
    public UserProfileManagementUseCase userProfileManagementUseCase(
            UserProfileDomainService domainService,
            UserProfileManagementRepositoryOutputPort repository,
            DomainEventPublisherOutputPort eventPublisher,
            TimeProvider timeProvider
    ) {
        return new UserProfileManagementInputPortReactive(
                domainService, repository, eventPublisher, timeProvider
        );
    }

    /* =========================================================
     * Time Provider
     * ========================================================= */

    @Bean
    public TimeProvider timeProvider() {
        return new SystemTimeProvider();
    }

    /* =========================================================
     * Event Mapping + Publishing
     * ========================================================= */

    @Bean
    public EventMapperRegistry eventMapperRegistry(List<AvroEventMapper<? extends DomainEvent>> mappers) {
        return new EventMapperRegistry(mappers);
    }

//    @Bean
//    public DomainEventPublisherOutputPort domainEventPublisher(
//            KafkaTemplate<String, SpecificRecord> kafkaTemplate,
//            KafkaTopicsProperties topics,
//            EventMapperRegistry mapperRegistry
//    ) {
//        return new KafkaDomainEventPublisherAdapter(kafkaTemplate, topics, mapperRegistry);
//    }
}
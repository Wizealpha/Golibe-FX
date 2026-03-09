// src/test/java/dev/golibe_fx/user_profile_microservice/application/ApplicationTestData.java
package dev.golibe_.user_profile_microservice.application;

import dev.golibe_fx.user_profile_microservice.application.ports.in.UserProfileManagementInputPortReactive;
import dev.golibe_fx.user_profile_microservice.application.ports.out.UserProfileManagementRepositoryOutputPort;
import dev.golibe_fx.user_profile_microservice.application.ports.out.DomainEventPublisherOutputPort;
import dev.golibe_fx.user_profile_microservice.application.ports.out.TimeProvider;
import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import dev.golibe_fx.user_profile_microservice.domain.service.impl.DefaultUserProfileManagementService;
import dev.golibe_fx.user_profile_microservice.domain.specification.AdultAgeSpecification;
import dev.golibe_fx.user_profile_microservice.domain.specification.EmailFormatSpecification;
import dev.golibe_fx.user_profile_microservice.domain.specification.PhoneNumberSpecification;
import dev.golibe_fx.user_profile_microservice.domain.vo.*;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public abstract class ApplicationTestData {

    protected final EmailFormatSpecification emailSpec = new EmailFormatSpecification();
    protected  final PhoneNumberSpecification phoneSpec = new PhoneNumberSpecification();
    protected final AdultAgeSpecification ageSpec = new AdultAgeSpecification();
    protected  final DomainEventPublisherOutputPort eventPublisher =
            Mockito.mock(DomainEventPublisherOutputPort.class);
    protected  final TimeProvider timeProvider =
            Mockito.mock(TimeProvider.class);

    protected final UserProfileManagementRepositoryOutputPort repository =
            Mockito.mock(UserProfileManagementRepositoryOutputPort.class);

    protected final DefaultUserProfileManagementService domainService =
            new DefaultUserProfileManagementService(emailSpec, phoneSpec, ageSpec);

    protected final UserProfileManagementInputPortReactive inputPort =
            new UserProfileManagementInputPortReactive(domainService, repository, eventPublisher, timeProvider);

    // Sample data
    protected final UserId sampleUserId = new UserId(UUID.randomUUID());
    protected final Username sampleUsername = new Username("john_doe");
    protected final EmailAddress sampleEmail =
            new EmailAddress("john@example.com"); //, value -> value != null && value.contains("@"));
    protected final PhoneNumber samplePhone = new PhoneNumber("08012345678");
    protected final Address sampleAddress =
            new Address("Street", "City", "Country");
    protected final DateOfBirth sampleDob = new DateOfBirth(LocalDate.of(1990, 1, 1));

    protected final UserProfile sampleProfile =
            UserProfile.create(sampleUserId, sampleUsername, sampleEmail, samplePhone, sampleAddress, sampleDob);

    protected void mockFindById(UserId id, UserProfile profile) {
        Mockito.when(repository.findById(id)).thenReturn(Mono.just(profile));
    }
}


package dev.golibe_fx.user_profile_microservice.infrastructure.adapters.input.rest;




import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DuplicateKeyException;
import dev.golibe_fx.api.core.userprofile.UserProfileManagementApi;
import dev.golibe_fx.api.exceptions.InvalidInputException;
import dev.golibe_fx.api.exceptions.NotFoundException;
import dev.golibe_fx.api.exceptions.BadRequestException;
import dev.golibe_fx.api.core.userprofile.dto.*;
import dev.golibe_fx.api.core.userprofile.dto.UserStatus;
import dev.golibe_fx.user_profile_microservice.application.ports.in.UserProfileManagementInputPortReactive;
import dev.golibe_fx.user_profile_microservice.application.usecases.UserProfileManagementUseCase;
import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import dev.golibe_fx.user_profile_microservice.domain.vo.*;
import dev.golibe_fx.user_profile_microservice.infrastructure.adapters.input.rest.mappers.UserProfileMapper;
import dev.golibe_fx.util.http.ServiceUtil;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.UUID;

/**
 * REST Input Adapter.
 * Bridges external REST API requests into application input ports.
 */
@RestController
@RequestMapping(value = "/user-profiles", produces = MediaType.APPLICATION_JSON_VALUE)
public class UserProfileRestInputAdapter implements UserProfileManagementApi {

    private final UserProfileManagementUseCase userProfileManagementUseCase;
    private final UserProfileMapper mapper;
    private static final Logger LOG = LoggerFactory.getLogger(UserProfileRestInputAdapter.class);
    private final ServiceUtil serviceUtil;

    public UserProfileRestInputAdapter(UserProfileManagementUseCase userProfileManagementUseCase,
                                       UserProfileMapper mapper, ServiceUtil serviceUtil) {
        this.userProfileManagementUseCase = userProfileManagementUseCase;
        this.mapper = mapper;
        this.serviceUtil = serviceUtil;
    }

    // ---------- Create ----------

    //REST Adapter Method with Dual Address Support
    @Override
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<UserProfileResponse> createUserProfile(@RequestBody CreateUserProfileRequest request) {

        // Support both nested and flattened forms
        String street;
        String city;
        String country;
        if (request.address() != null) {
            street = request.address().street();
            city = request.address().city();
            country = request.address().country();
        } else {
            //this avoids NullPointerException when address() is null,
            street = request.address() != null ? request. address().street() : null;
             city = request.address() != null ?  request.address().city() : null;
            country = request.address() != null ? request.address().country() : null;
        }

        return userProfileManagementUseCase.createUserProfile(
                        new UserId(UUID.fromString(request.userId())),
                        new Username(request.username()),
                        new EmailAddress(request.email()),
                        new PhoneNumber(request.phoneNumber()),
                        new Address(street, city, country),
                        new DateOfBirth(LocalDate.parse(request.dateOfBirth()))
                )
                .map(mapper::domainToApi)
                .doOnSuccess(profile -> LOG.info("Profile created successfully: {}", profile.userId()))
                .onErrorMap(DuplicateKeyException.class,
                        ex -> new InvalidInputException("Duplicate key error creating UserProfile: " + ex.getMessage(), ex));
    }


    // ---------- Read ----------
    @Override
    @GetMapping("/{userId}")
    public Mono<UserProfileResponse> findById(@PathVariable String userId) {
        return userProfileManagementUseCase.findById(new UserId(UUID.fromString(userId)))
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new NotFoundException("User with ID " + userId + " not found")));
    }


    @Override
    @GetMapping("/by-email")
    public Mono<UserProfileResponse> findByEmail(@RequestParam String email) {
        return userProfileManagementUseCase.findByEmail(email)
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new NotFoundException("User with email " + email + " not found")));
    }


    @Override
    @GetMapping("/status/{status}")
    public Flux<UserProfileResponse> findAllByStatus(@PathVariable UserStatus status) {
        // Convert API enum -> domain enum if needed
        return userProfileManagementUseCase.findAllByStatus(UserProfile.Status.valueOf(status.name()))
                .map(mapper::domainToApi);
    }

    // ---------- Update ----------
    @Override
    @PutMapping("/contact")
    public Mono<UserProfileResponse> updateContact(@RequestBody UpdateContactRequest request) {
        return userProfileManagementUseCase.updateContact(
                        new UserId(UUID.fromString(request.userId())),
                        new EmailAddress(request.email()),
                        new PhoneNumber(request.phoneNumber())
                )
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new BadRequestException("The request could not be processed: " + "user id=" + request.userId() + "email=" + request.email() + " phone=" + request.phoneNumber())));
    }

    @Override
    @PutMapping("/address")
    public Mono<UserProfileResponse> updateAddress(@RequestBody UpdateAddressRequest request) {
        return userProfileManagementUseCase.updateAddress(
                        new UserId(UUID.fromString(request.userId())),
                        new Address(request.address().street(),
                                request.address().city(),
                                //request.address().state(),
                                //request.address().postalCode(),
                                request.address().country())
                )
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new BadRequestException("The request could not be processed: " + "user id=" + request.userId() + " address=" + request.address().street() + " " + request.address().city() + " " + request.address().country())));
    }

    @Override
    @PutMapping("/username")
    public Mono<UserProfileResponse> updateUsername(@RequestBody UpdateUsernameRequest request) {
        return userProfileManagementUseCase.updateUsername(
                        new UserId(UUID.fromString(request.userId())),
                        new Username(request.username()))
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new BadRequestException("The request could not be processed: " + "user id=" + request.userId() + " username=" + request.username())));
    }

    @Override
    @PutMapping("/dob")
    public Mono<UserProfileResponse> updateDateOfBirth(@RequestBody UpdateDateOfBirthRequest request) {
        return userProfileManagementUseCase.updateDateOfBirth(
                        new UserId(UUID.fromString(request.userId())),
                        new DateOfBirth(LocalDate.parse(request.dateOfBirth())))
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new BadRequestException(": " + request.userId())));
    }

    // ---------- Delete / Lifecycle ----------
    @Override
    @DeleteMapping("/soft")
    public Mono<UserProfileResponse> softDelete(@RequestBody SoftDeleteUserProfileRequest request) {
        return userProfileManagementUseCase.softDelete(
                        new UserId(UUID.fromString(request.userId())),
                        request.reason())
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new NotFoundException("The request could not be processed: " + "User id=" + request.userId())));
    }

    @Override
    @PostMapping("/{userId}/restore")
    public Mono<UserProfileResponse> restore(@PathVariable String userId) {
        return userProfileManagementUseCase.restore(new UserId(UUID.fromString(userId)))
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new NotFoundException("The request could not be processed: " + "User Id=" + userId )));
    }

    @Override
    @DeleteMapping("/{userId}")
    public Mono<Void> hardDelete(@PathVariable String userId) {
        return userProfileManagementUseCase.hardDelete(new UserId(UUID.fromString(userId)))
                .switchIfEmpty(Mono.error(new NotFoundException("The request could not be processed: " + "User Id" + userId)));
    }

    @Override
    @PostMapping("/lock")
    public Mono<UserProfileResponse> lock(@RequestBody LockUserProfileRequest request) {
        return userProfileManagementUseCase.lock(
                        new UserId(UUID.fromString(request.userId())),
                        request.reason())
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new NotFoundException("User not found for lock: " + request.userId())));
    }

    @Override
    @PostMapping("/{userId}/unlock")
    public Mono<UserProfileResponse> unlock(@PathVariable String userId) {
        return userProfileManagementUseCase.unlock(new UserId(UUID.fromString(userId)))
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new NotFoundException("User not found for unlock: " + userId)));
    }

    @Override
    @PostMapping("/suspend")
    public Mono<UserProfileResponse> suspend(@RequestBody SuspendUserProfileRequest request) {
        return userProfileManagementUseCase.suspend(
                        new UserId(UUID.fromString(request.userId())),
                        request.reason())
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new NotFoundException("User not found for suspend: " + request.userId())));
    }

    @Override
    @PostMapping("/{userId}/reactivate")
    public Mono<UserProfileResponse> reactivate(@PathVariable String userId) {
        return userProfileManagementUseCase.reactivate(new UserId(UUID.fromString(userId)))
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new NotFoundException("User not found for reactivate: " + userId)));
    }

    @Override
    @PostMapping("/deactivate")
    public Mono<UserProfileResponse> deactivate(@RequestBody DeactivateUserProfileRequest request) {
        return userProfileManagementUseCase.deactivate(
                        new UserId(UUID.fromString(request.userId())),
                        request.reason())
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new NotFoundException("User not found for deactivate: " + request.userId())));
    }

    // ---------- Security ----------
    @Override
    @PostMapping("/failed-login")
    public Mono<UserProfileResponse> registerFailedLogin(@RequestBody RegisterFailedLoginRequest request) {
        return userProfileManagementUseCase.registerFailedLogin(
                        new UserId(UUID.fromString(request.userId())),
                        request.attempts())
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new NotFoundException("User not found for failed login register: " + request.userId())));
    }

    @Override
    @PostMapping("/{userId}/reset-failed-logins")
    public Mono<UserProfileResponse> resetFailedLogins(@PathVariable String userId) {
        return userProfileManagementUseCase.resetFailedLogins(new UserId(UUID.fromString(userId)))
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new NotFoundException("User not found for reset failed logins: " + userId)));
    }

    @Override
    @PostMapping("/force-lock")
    public Mono<UserProfileResponse> forceLock(@RequestBody LockUserProfileRequest request) {
        return userProfileManagementUseCase.forceLock(
                        new UserId(UUID.fromString(request.userId())),
                        request.reason())
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new NotFoundException("User not found for force lock: " + request.userId())));
    }

    @Override
    @PostMapping("/{userId}/force-unlock")
    public Mono<UserProfileResponse> forceUnlock(@PathVariable String userId) {
        return userProfileManagementUseCase.forceUnlock(new UserId(UUID.fromString(userId)))
                .map(mapper::domainToApi)
                .switchIfEmpty(Mono.error(new NotFoundException("User not found for force unlock: " + userId)));
    }

}


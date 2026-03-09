package dev.golibe_fx.user_profile_microservice.domain.service.impl;

import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import dev.golibe_fx.user_profile_microservice.domain.exception.ValidationException;
import dev.golibe_fx.user_profile_microservice.domain.service.UserProfileDomainService;
import dev.golibe_fx.user_profile_microservice.domain.specification.AdultAgeSpecification;
import dev.golibe_fx.user_profile_microservice.domain.specification.EmailFormatSpecification;
import dev.golibe_fx.user_profile_microservice.domain.specification.PhoneNumberSpecification;
import dev.golibe_fx.user_profile_microservice.domain.vo.*;

import java.util.List;
import java.util.Optional;

/**
 * Pure domain implementation of user profile services.
 * All persistence orchestration is left to the Application Layer (UseCases).
 */
public final class DefaultUserProfileManagementService
        implements UserProfileDomainService {

    private final EmailFormatSpecification emailSpec;
    private final PhoneNumberSpecification phoneSpec;
    private final AdultAgeSpecification adultAgeSpec;

    public DefaultUserProfileManagementService(EmailFormatSpecification emailSpec,
                                               PhoneNumberSpecification phoneSpec,
                                               AdultAgeSpecification adultAgeSpec) {
        this.emailSpec = emailSpec;
        this.phoneSpec = phoneSpec;
        this.adultAgeSpec = adultAgeSpec;
    }

    // ---------------- create ----------------
    @Override
    public UserProfile createUserProfile(UserId id, Username username, EmailAddress email,
                                         PhoneNumber phone, Address address, DateOfBirth dob) {
        validateBeforeCreate(username, email, phone, dob);
        return UserProfile.create(id, username, email, phone, address, dob);
    }

    // ---------------- updates ----------------
    @Override
    public UserProfile updateContact(UserProfile profile, EmailAddress email, PhoneNumber phone) {
        validateEmailChange(email);
        validatePhoneChange(phone);
        profile.updateContactDetails(email, phone);
        return profile;
    }

    @Override
    public UserProfile updateAddress(UserProfile profile, Address address) {
        profile.updateAddress(address);
        return profile;
    }

    @Override
    public UserProfile updateUsername(UserProfile profile, Username username) {
        profile.updateUsername(username);
        return profile;
    }

    @Override
    public UserProfile updateDateOfBirth(UserProfile profile, DateOfBirth dob) {
        if (!adultAgeSpec.isSatisfiedBy(dob.value())) {
            throw new ValidationException("DOB does not meet minimum age policy");
        }
        profile.updateDateOfBirth(dob);
        return profile;
    }

    // ---------------- delete / lifecycle ----------------
    @Override
    public UserProfile softDelete(UserProfile profile, String reason) {
        profile.softDelete(reason);
        return profile;
    }

    @Override
    public UserProfile restore(UserProfile profile) {
        profile.restoreFromDelete();
        return profile;
    }

    @Override
    public UserProfile lock(UserProfile profile, String reason) {
        profile.lock(reason);
        return profile;
    }

    @Override
    public UserProfile unlock(UserProfile profile) {
        profile.unlock();
        return profile;
    }

    @Override
    public UserProfile suspend(UserProfile profile, String reason) {
        profile.suspend(reason);
        return profile;
    }

    @Override
    public UserProfile reactivate(UserProfile profile) {
        profile.reactivate();
        return profile;
    }

    @Override
    public UserProfile deactivate(UserProfile profile, String reason) {
        profile.deactivate(reason);
        return profile;
    }

    // ---------------- security ----------------
    @Override
    public UserProfile registerFailedLogin(UserProfile profile, int lockAfterAttempts) {
        profile.incrementFailedLoginAttempts(lockAfterAttempts);
        return profile;
    }

    @Override
    public UserProfile resetFailedLogins(UserProfile profile) {
        profile.resetFailedLoginAttempts();
        return profile;
    }

    @Override
    public UserProfile forceLock(UserProfile profile, String reason) {
        return lock(profile, reason);
    }

    @Override
    public UserProfile forceUnlock(UserProfile profile) {
        return unlock(profile);
    }

    // ---------------- validation ----------------
    @Override
    public void validateBeforeCreate(Username username, EmailAddress email, PhoneNumber phone, DateOfBirth dob) {
        if (!emailSpec.isSatisfiedBy(email.getEmail())) {
            throw new ValidationException("Invalid email");
        }
        if (!phoneSpec.isSatisfiedBy(phone.getValue())) {
            throw new ValidationException("Invalid phone");
        }
        if (!adultAgeSpec.isSatisfiedBy(dob.value())) {
            throw new ValidationException("Date of birth does not meet age policy");
        }
    }

    @Override
    public void validateEmailChange(EmailAddress newEmail) {
        if (!emailSpec.isSatisfiedBy(newEmail.getEmail())) {
            throw new ValidationException("Invalid email");
        }
    }

    @Override
    public void validatePhoneChange(PhoneNumber newPhone) {
        if (!phoneSpec.isSatisfiedBy(newPhone.getValue())) {
            throw new ValidationException("Invalid phone");
        }
    }

    // ---------------- repository-related (application layer only) ----------------
    @Override
    public Optional<UserProfile> findById(UserId id) {
        throw new UnsupportedOperationException("Persistence is handled at the application layer");
    }

    @Override
    public Optional<UserProfile> findByEmail(String email) {
        throw new UnsupportedOperationException("Persistence is handled at the application layer");
    }

    @Override
    public List<UserProfile> findAllByStatus(UserProfile.Status status) {
        throw new UnsupportedOperationException("Persistence is handled at the application layer");
    }

    @Override
    public void hardDelete(UserProfile profile) {
        throw new UnsupportedOperationException("Persistence is handled at the application layer");
    }
}

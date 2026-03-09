package dev.golibe_fx.user_profile_microservice.domain.service;

import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import dev.golibe_fx.user_profile_microservice.domain.vo.*;

import java.util.List;
import java.util.Optional;

public interface UserProfileManagementService {

    // ---------------- Create ----------------
    UserProfile createUserProfile(UserId id,
                                  Username username,
                                  EmailAddress email,
                                  PhoneNumber phone,
                                  Address address,
                                  DateOfBirth dob);

    // ---------------- Read (repository-related, app layer only) ----------------
    Optional<UserProfile> findById(UserId id);
    Optional<UserProfile> findByEmail(String email);
    List<UserProfile> findAllByStatus(UserProfile.Status status);

    // ---------------- Update (operate on aggregate) ----------------
    UserProfile updateContact(UserProfile profile, EmailAddress email, PhoneNumber phone);
    UserProfile updateAddress(UserProfile profile, Address address);
    UserProfile updateUsername(UserProfile profile, Username username);
    UserProfile updateDateOfBirth(UserProfile profile, DateOfBirth dob);

    // ---------------- Delete / Lifecycle ----------------
    UserProfile softDelete(UserProfile profile, String reason);
    UserProfile restore(UserProfile profile);
    void hardDelete(UserProfile profile);

    UserProfile lock(UserProfile profile, String reason);
    UserProfile unlock(UserProfile profile);
    UserProfile suspend(UserProfile profile, String reason);
    UserProfile reactivate(UserProfile profile);
    UserProfile deactivate(UserProfile profile, String reason);
}

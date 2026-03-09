package dev.golibe_fx.user_profile_microservice.domain.service;

import dev.golibe_fx.user_profile_microservice.domain.vo.*;

public interface UserProfileValidationService {

    // Validate domain invariants before creating a new user profile
    void validateBeforeCreate(Username username, EmailAddress email, PhoneNumber phone, DateOfBirth dob);

    // Validate email change
    void validateEmailChange(EmailAddress newEmail);

    // Validate phone change
    void validatePhoneChange(PhoneNumber newPhone);
}

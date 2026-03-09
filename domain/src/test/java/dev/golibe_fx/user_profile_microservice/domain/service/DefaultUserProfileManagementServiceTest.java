package dev.golibe_fx.user_profile_microservice.domain.service;

import dev.golibe_fx.user_profile_microservice.domain.entity.*;
import dev.golibe_fx.user_profile_microservice.domain.exception.ValidationException;
import dev.golibe_fx.user_profile_microservice.domain.specification.*;
import dev.golibe_fx.user_profile_microservice.domain.service.impl.DefaultUserProfileManagementService;
import dev.golibe_fx.user_profile_microservice.domain.specification.AdultAgeSpecification;
import dev.golibe_fx.user_profile_microservice.domain.specification.EmailFormatSpecification;
import dev.golibe_fx.user_profile_microservice.domain.specification.PhoneNumberSpecification;
import dev.golibe_fx.user_profile_microservice.domain.vo.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DefaultUserProfileManagementServiceTest {

    private DefaultUserProfileManagementService service;
    private EmailFormatSpecification emailSpec;
    private PhoneNumberSpecification phoneSpec;
    private AdultAgeSpecification adultAgeSpec;

    private UserId userId;
    private Username username;
    private EmailAddress email;
    private PhoneNumber phone;
    private Address address;
    private DateOfBirth dob;

    @BeforeEach
    void setUp() {
        emailSpec = new EmailFormatSpecification();
        phoneSpec = new PhoneNumberSpecification();
        adultAgeSpec = new AdultAgeSpecification();

        service = new DefaultUserProfileManagementService(emailSpec, phoneSpec, adultAgeSpec);

        userId = UserId.newId();
        username = new Username("john_doe");
        email = new EmailAddress("john.doe@example.com");          // ✅ updated
        phone = new PhoneNumber("+2348012345678");
        address = new Address("123 Street", "Lagos", "Nigeria");   // ✅ updated
        dob = new DateOfBirth(LocalDate.of(1990, 1, 1));
    }

    @Test
    void shouldCreateValidUserProfile() {
        UserProfile profile = service.createUserProfile(userId, username, email, phone, address, dob);

        assertNotNull(profile);
        assertEquals(userId, profile.getUserId());
        assertEquals(username, profile.getUsername());
        assertEquals(email, profile.getEmail());
        assertEquals(phone, profile.getPhoneNumber());
        assertEquals(address, profile.getAddress());
        assertEquals(dob, profile.getDateOfBirth());
    }

    @Test
    void shouldThrowExceptionForInvalidEmail() {
        assertThrows(ValidationException.class, () -> {
            new EmailAddress("invalid-email");  // ✅ no spec needed anymore
        });
    }

    @Test
    void shouldThrowExceptionForInvalidPhone() {
        assertThrows(ValidationException.class, () -> {
            new PhoneNumber("12345"); // ✅ VO validates inside itself
        });
    }

    @Test
    void shouldThrowExceptionForUnderageUser() {
        assertThrows(ValidationException.class, () -> {
            new DateOfBirth(LocalDate.now().minusYears(10));
        });
    }


    @Test
    void shouldUpdateEmail() {
        UserProfile profile = service.createUserProfile(userId, username, email, phone, address, dob);

        EmailAddress newEmail = new EmailAddress("new.email@example.com");
        profile.updateEmailAddress(newEmail, emailSpec);

        assertEquals(newEmail, profile.getEmail());
    }

    @Test
    void shouldUpdatePhoneNumber() {
        UserProfile profile = service.createUserProfile(userId, username, email, phone, address, dob);

        PhoneNumber newPhone = new PhoneNumber("+2348098765432");
        profile.updatePhoneNumber(newPhone, phoneSpec);

        assertEquals(newPhone, profile.getPhoneNumber());
    }

    @Test
    void shouldUpdateAddress() {
        UserProfile profile = service.createUserProfile(userId, username, email, phone, address, dob);

        Address newAddress = new Address("456 Avenue", "Abuja", "Nigeria");
        profile.updateAddress(newAddress);

        assertEquals(newAddress, profile.getAddress());
    }
}

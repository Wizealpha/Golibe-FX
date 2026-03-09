// src/test/java/dev/golibe_fx/user_profile_microservice/application/stepdefinitions/CreateUserProfileSteps.java
package dev.golibe_.user_profile_microservice.application.stepdefinitions;

import dev.golibe_.user_profile_microservice.application.ApplicationTestData;
import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import dev.golibe_fx.user_profile_microservice.domain.vo.*;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.UUID;

public class create_user_profile extends ApplicationTestData {

    private UserId currentId;
    private Username currentUsername;
    private EmailAddress currentEmail;
    private PhoneNumber currentPhone;
    private Address currentAddress;
    private DateOfBirth currentDob;

    private Mono<UserProfile> result;
    private Throwable error;

    @Given("a new user with id {string}, username {string}, email {string}, phone {string}, address {string}, and date of birth {string}")
    public void aNewUser(String id, String username, String email, String phone, String address, String dob) {
        currentId = new UserId(UUID.nameUUIDFromBytes(id.getBytes()));
        currentUsername = new Username(username);
        try {
            currentEmail = new EmailAddress(email); //, value -> value != null && value.contains("@"));
        } catch (Exception e) {
            error = e;
        }
        try {
            currentPhone = new PhoneNumber(phone);
        } catch (Exception e) {
            error = e;
        }
        currentAddress = new Address(address, "City", "State"); //, "12345", "Country");
        try {
            currentDob = new DateOfBirth(LocalDate.parse(dob));
        } catch (Exception e) {
            error = e;
        }
    }

    @When("I create the user profile")
    public void iCreateTheUserProfile() {
        if (error != null) return;
        Mockito.when(repository.save(Mockito.any(UserProfile.class)))
                .thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));
        result = inputPort.createUserProfile(currentId, currentUsername, currentEmail,
                currentPhone, currentAddress, currentDob);
    }

    @Then("the user profile should be created with the given details")
    public void profileShouldBeCreated() {
        UserProfile profile = result.block();
        Assertions.assertNotNull(profile);
        Assertions.assertEquals(currentUsername, profile.getUsername());
        Assertions.assertEquals(currentEmail, profile.getEmail());
    }

    @Then("the creation should fail with {string}")
    public void creationShouldFail(String message) {
        Assertions.assertNotNull(error);
        Assertions.assertTrue(error.getMessage().contains(message));
    }
}

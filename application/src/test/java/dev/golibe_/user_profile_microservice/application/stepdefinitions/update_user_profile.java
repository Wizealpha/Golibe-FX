// src/test/java/dev/golibe_fx/user_profile_microservice/application/stepsdefinitions/UpdateUserProfileSteps.java
package dev.golibe_.user_profile_microservice.application.stepdefinitions;

import dev.golibe_.user_profile_microservice.application.ApplicationTestData;
import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import dev.golibe_fx.user_profile_microservice.domain.vo.*;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;

public class update_user_profile extends ApplicationTestData {

    private UserId targetId;
    private EmailAddress newEmail;
    private PhoneNumber newPhone;
    private Address newAddress;
    private Username newUsername;
    private DateOfBirth newDob;

    private Mono<UserProfile> result;
    private Throwable error;

    @Given("an existing user with id {string}")
    public void existingUser(String id) {
        targetId = sampleUserId; // reuse sample profile
        mockFindById(targetId, sampleProfile);
    }

    @When("I update the user's email to {string} and phone to {string}")
    public void updateContact(String email, String phone) {
        try {
            newEmail = new EmailAddress(email); //, v -> v != null && v.contains("@"));
            newPhone = new PhoneNumber(phone);
            Mockito.when(repository.save(Mockito.any(UserProfile.class)))
                    .thenAnswer(inv -> Mono.just(inv.getArgument(0)));
            result = inputPort.updateContact(targetId, newEmail, newPhone);
        } catch (Exception e) {
            error = e;
        }
    }

    @When("I update the user's address to {string}")
    public void updateAddress(String address) {
        newAddress = new Address(address, "City", "State"); //, "Zip", "Country");
        Mockito.when(repository.save(Mockito.any(UserProfile.class)))
                .thenAnswer(inv -> Mono.just(inv.getArgument(0)));
        result = inputPort.updateAddress(targetId, newAddress);
    }

    @When("I update the user's username to {string}")
    public void updateUsername(String username) {
        newUsername = new Username(username);
        Mockito.when(repository.save(Mockito.any(UserProfile.class)))
                .thenAnswer(inv -> Mono.just(inv.getArgument(0)));
        result = inputPort.updateUsername(targetId, newUsername);
    }

    @When("I update the user's date of birth to {string}")
    public void updateDob(String dob) {
        newDob = new DateOfBirth(java.time.LocalDate.parse(dob));
        Mockito.when(repository.save(Mockito.any(UserProfile.class)))
                .thenAnswer(inv -> Mono.just(inv.getArgument(0)));
        result = inputPort.updateDateOfBirth(targetId, newDob);
    }

    @Then("the updated profile should reflect the new values")
    public void updatedProfileShouldReflectChanges() {
        UserProfile profile = result.block();
        Assertions.assertNotNull(profile);
        if (newEmail != null) Assertions.assertEquals(newEmail, profile.getEmail());
        if (newPhone != null) Assertions.assertEquals(newPhone, profile.getPhoneNumber());
        if (newAddress != null) Assertions.assertEquals(newAddress, profile.getAddress());
        if (newUsername != null) Assertions.assertEquals(newUsername, profile.getUsername());
        if (newDob != null) Assertions.assertEquals(newDob, profile.getDateOfBirth());
    }

    @Then("the update should fail with {string}")
    public void updateShouldFail(String message) {
        Assertions.assertNotNull(error);
        Assertions.assertTrue(error.getMessage().contains(message));
    }
}

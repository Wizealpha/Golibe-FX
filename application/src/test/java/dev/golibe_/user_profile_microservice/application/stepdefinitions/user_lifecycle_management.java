// src/test/java/dev/golibe_fx/user_profile_microservice/application/stepdefinitions/UserLifecycleSteps.java
package dev.golibe_.user_profile_microservice.application.stepdefinitions;

import dev.golibe_.user_profile_microservice.application.ApplicationTestData;
import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;

public class user_lifecycle_management extends ApplicationTestData {

    private Mono<UserProfile> result;

    @Given("a user profile is available for lifecycle management")
    public void userProfileAvailable() {
        mockFindById(sampleUserId, sampleProfile);
        Mockito.when(repository.save(Mockito.any(UserProfile.class)))
                .thenAnswer(inv -> Mono.just(inv.getArgument(0)));
    }

    @When("I soft delete the user with reason {string}")
    public void softDeleteUser(String reason) {
        result = inputPort.softDelete(sampleUserId, reason);
    }

    @When("I restore the user")
    public void restoreUser() {
        result = inputPort.restore(sampleUserId);
    }

    @When("I lock the user with reason {string}")
    public void lockUser(String reason) {
        result = inputPort.lock(sampleUserId, reason);
    }

    @When("I unlock the user")
    public void unlockUser() {
        result = inputPort.unlock(sampleUserId);
    }

    @When("I suspend the user with reason {string}")
    public void suspendUser(String reason) {
        result = inputPort.suspend(sampleUserId, reason);
    }

    @When("I reactivate the user")
    public void reactivateUser() {
        result = inputPort.reactivate(sampleUserId);
    }

    @When("I deactivate the user with reason {string}")
    public void deactivateUser(String reason) {
        result = inputPort.deactivate(sampleUserId, reason);
    }

    @Then("the lifecycle operation should succeed")
    public void lifecycleOperationShouldSucceed() {
        UserProfile profile = result.block();
        Assertions.assertNotNull(profile);
    }
}

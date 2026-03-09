// src/test/java/dev/golibe_fx/user_profile_microservice/application/stepdefinitions/UserSecuritySteps.java
package dev.golibe_.user_profile_microservice.application.stepdefinitions;

import dev.golibe_.user_profile_microservice.application.ApplicationTestData;
import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;

public class user_security_login_attempts extends ApplicationTestData {

    private Mono<UserProfile> result;

    @Given("a user profile is available for security testing")
    public void userAvailableForSecurity() {
        mockFindById(sampleUserId, sampleProfile);
        Mockito.when(repository.save(Mockito.any(UserProfile.class)))
                .thenAnswer(inv -> Mono.just(inv.getArgument(0)));
    }

    @When("I register a failed login attempt with threshold {int}")
    public void registerFailedLogin(int threshold) {
        result = inputPort.registerFailedLogin(sampleUserId, threshold);
    }

    @When("I reset failed logins for the user")
    public void resetFailedLogins() {
        result = inputPort.resetFailedLogins(sampleUserId);
    }

    @When("I force lock the user with reason {string}")
    public void forceLock(String reason) {
        result = inputPort.forceLock(sampleUserId, reason);
    }

    @When("I force unlock the user")
    public void forceUnlock() {
        result = inputPort.forceUnlock(sampleUserId);
    }

    @Then("the security operation should succeed")
    public void securityOperationShouldSucceed() {
        UserProfile profile = result.block();
        Assertions.assertNotNull(profile);
    }
}

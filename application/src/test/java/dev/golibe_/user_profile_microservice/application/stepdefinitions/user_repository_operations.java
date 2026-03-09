// src/test/java/dev/golibe_fx/user_profile_microservice/application/stepdefinitions/UserRepositorySteps.java
package dev.golibe_.user_profile_microservice.application.stepdefinitions;

import dev.golibe_.user_profile_microservice.application.ApplicationTestData;
import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;
import io.cucumber.java.en.*;
import org.junit.jupiter.api.Assertions;
import org.mockito.Mockito;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public class user_repository_operations extends ApplicationTestData {

    private Mono<UserProfile> resultMono;
    private Flux<UserProfile> resultFlux;

    @When("I search for the user by id")
    public void searchById() {
        mockFindById(sampleUserId, sampleProfile);
        resultMono = inputPort.findById(sampleUserId);
    }

    @When("I search for the user by email {string}")
    public void searchByEmail(String email) {
        Mockito.when(repository.findByEmail(email)).thenReturn(Mono.just(sampleProfile));
        resultMono = inputPort.findByEmail(email);
    }

    @When("I search for all users with status {string}")
    public void searchByStatus(String status) {
        UserProfile.Status st = UserProfile.Status.valueOf(status);
        Mockito.when(repository.findAllByStatus(st))
                .thenReturn(Flux.just(sampleProfile));
        resultFlux = inputPort.findAllByStatus(st);
    }

    @Then("the user should be returned")
    public void userShouldBeReturned() {
        UserProfile profile = resultMono.block();
        Assertions.assertNotNull(profile);
        Assertions.assertEquals(sampleUserId, profile.getUserId());
    }

    @Then("a list of users should be returned")
    public void listOfUsersShouldBeReturned() {
        List<UserProfile> profiles = resultFlux.collectList().block();
        Assertions.assertNotNull(profiles);
        Assertions.assertFalse(profiles.isEmpty());
    }
}

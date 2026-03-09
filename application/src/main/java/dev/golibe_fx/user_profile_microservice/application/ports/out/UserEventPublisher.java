package dev.golibe_fx.user_profile_microservice.application.ports.out;
// application/ports/out/UserEventPublisher.java


public interface UserEventPublisher {
    void publishUserCreatedEvent(String userId, String payload);
}

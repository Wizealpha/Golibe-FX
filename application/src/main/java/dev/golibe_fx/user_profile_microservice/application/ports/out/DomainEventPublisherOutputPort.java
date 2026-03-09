package dev.golibe_fx.user_profile_microservice.application.ports.out;

import dev.golibe_fx.user_profile_microservice.domain.event.DomainEvent;

public interface DomainEventPublisherOutputPort {
    void publish(DomainEvent event);
}


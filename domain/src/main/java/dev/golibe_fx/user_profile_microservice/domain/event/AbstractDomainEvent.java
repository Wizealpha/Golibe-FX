package dev.golibe_fx.user_profile_microservice.domain.event;


import dev.golibe_fx.user_profile_microservice.domain.vo.DomainEventType;

import java.time.Instant;

public abstract class AbstractDomainEvent implements DomainEvent {
    private final Instant occurredAt = Instant.now();

    @Override
    public Instant occurredAt() {
        return occurredAt;
    }

    // force subclasses to provide their type
    @Override
    public abstract DomainEventType eventType();
}


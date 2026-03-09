package dev.golibe_fx.user_profile_microservice.domain.event;

import dev.golibe_fx.user_profile_microservice.domain.vo.DomainEventType;

import java.time.Instant;

public interface DomainEvent {
    Instant occurredAt();
    DomainEventType eventType();  // new
}

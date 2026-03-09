package dev.golibe_fx.user_profile_microservice.domain.event;

import dev.golibe_fx.user_profile_microservice.domain.vo.DomainEventType;
import dev.golibe_fx.user_profile_microservice.domain.vo.UserId;
import java.time.Instant;
import java.util.Objects;

public class UserDeactivatedEvent extends AbstractDomainEvent {
    private final UserId userId;
    private final String reason;
    private final Instant occurredAt;

    public UserDeactivatedEvent(UserId userId, String reason) {
        this.userId = Objects.requireNonNull(userId);
        this.reason = Objects.requireNonNull(reason);
        this.occurredAt = Instant.now();
    }

    public UserId getUserId() {
        return userId;
    }

    public String getReason() {
        return reason;
    }

    @Override
    public Instant occurredAt() {
        return occurredAt;
    }

    @Override
    public DomainEventType eventType() {
        return DomainEventType.USER_CONTACT_UPDATED;
    }
}
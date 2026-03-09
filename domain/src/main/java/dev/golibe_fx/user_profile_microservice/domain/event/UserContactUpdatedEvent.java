

package dev.golibe_fx.user_profile_microservice.domain.event;

import dev.golibe_fx.user_profile_microservice.domain.vo.DomainEventType;
import dev.golibe_fx.user_profile_microservice.domain.vo.UserId;

import java.time.Instant;
import java.util.Objects;

public class UserContactUpdatedEvent extends AbstractDomainEvent {
    private final String userId;
    private final Instant occurredAt;

    public UserContactUpdatedEvent(UserId userId) {
        this.userId = String.valueOf(Objects.requireNonNull(userId));
        this.occurredAt = Instant.now();
    }

    public String getUserId() {
        return userId;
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

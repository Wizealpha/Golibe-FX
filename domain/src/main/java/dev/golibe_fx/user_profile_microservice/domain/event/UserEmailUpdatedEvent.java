package dev.golibe_fx.user_profile_microservice.domain.event;

import dev.golibe_fx.user_profile_microservice.domain.vo.DomainEventType;
import dev.golibe_fx.user_profile_microservice.domain.vo.UserId;
import dev.golibe_fx.user_profile_microservice.domain.vo.EmailAddress;
import java.time.Instant;
import java.util.Objects;

public class UserEmailUpdatedEvent extends AbstractDomainEvent {
    private final UserId userId;
    private final EmailAddress newEmail;
    private final Instant occurredAt;

    public UserEmailUpdatedEvent(UserId userId, EmailAddress newEmail) {
        this.userId = Objects.requireNonNull(userId);
        this.newEmail = Objects.requireNonNull(newEmail);
        this.occurredAt = Instant.now();
    }

    public UserId getUserId() {
        return userId;
    }

    public EmailAddress getNewEmail() {
        return newEmail;
    }

    @Override
    public Instant occurredAt() {
        return occurredAt;
    }

    @Override
    public DomainEventType eventType() {
        return DomainEventType.USER_EMAIL_UPDATED;
    }
}
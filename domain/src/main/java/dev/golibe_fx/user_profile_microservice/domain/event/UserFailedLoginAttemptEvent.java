package dev.golibe_fx.user_profile_microservice.domain.event;

import dev.golibe_fx.user_profile_microservice.domain.vo.DomainEventType;
import dev.golibe_fx.user_profile_microservice.domain.vo.UserId;
import java.time.Instant;
import java.util.Objects;

public class UserFailedLoginAttemptEvent extends AbstractDomainEvent {
    private final UserId userId;
    private final int failedAttempts;
    private final Instant occurredAt;

    public UserFailedLoginAttemptEvent(UserId userId, int failedAttempts) {
        this.userId = Objects.requireNonNull(userId);
        this.failedAttempts = failedAttempts;
        this.occurredAt = Instant.now();
    }

    public UserId getUserId() {
        return userId;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    @Override
    public Instant occurredAt() {
        return occurredAt;
    }

    @Override
    public DomainEventType eventType() {
        return DomainEventType.USER_FAILED_LOGIN_ATTEMPT;
    }
}
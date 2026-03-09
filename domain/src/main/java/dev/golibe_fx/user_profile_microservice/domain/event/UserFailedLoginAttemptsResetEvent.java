
package dev.golibe_fx.user_profile_microservice.domain.event;

import dev.golibe_fx.user_profile_microservice.domain.vo.DomainEventType;
import dev.golibe_fx.user_profile_microservice.domain.vo.UserId;
import java.time.Instant;
import java.util.Objects;

public class UserFailedLoginAttemptsResetEvent extends AbstractDomainEvent {
    private final UserId userId;
    private final Instant occurredAt;

    public UserFailedLoginAttemptsResetEvent(UserId userId) {
        this.userId = Objects.requireNonNull(userId);
        this.occurredAt = Instant.now();
    }

    public UserId getUserId() {
        return userId;
    }

    @Override
    public Instant occurredAt() {
        return occurredAt;
    }

    @Override
    public DomainEventType eventType() {
        return DomainEventType.USER_FAILED_LOGIN_ATTEMPTS_RESET;
    }
}
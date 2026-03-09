package dev.golibe_fx.user_profile_microservice.domain.event;

import dev.golibe_fx.user_profile_microservice.domain.vo.DomainEventType;
import dev.golibe_fx.user_profile_microservice.domain.vo.UserId;
import dev.golibe_fx.user_profile_microservice.domain.vo.PhoneNumber;
import java.time.Instant;
import java.util.Objects;

public class UserPhoneUpdatedEvent extends AbstractDomainEvent {
    private final UserId userId;
    private final PhoneNumber newPhoneNumber;
    private final Instant occurredAt;

    public UserPhoneUpdatedEvent(UserId userId, PhoneNumber newPhoneNumber) {
        this.userId = Objects.requireNonNull(userId);
        this.newPhoneNumber = Objects.requireNonNull(newPhoneNumber);
        this.occurredAt = Instant.now();
    }

    public UserId getUserId() {
        return userId;
    }

    public PhoneNumber getNewPhoneNumber() {
        return newPhoneNumber;
    }

    @Override
    public Instant occurredAt() {
        return occurredAt;
    }

    @Override
    public DomainEventType eventType() {
        return DomainEventType.USER_PHONE_UPDATED;
    }
}
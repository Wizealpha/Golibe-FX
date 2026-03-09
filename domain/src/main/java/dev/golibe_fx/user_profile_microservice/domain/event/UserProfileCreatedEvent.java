package dev.golibe_fx.user_profile_microservice.domain.event;


import  dev.golibe_fx.user_profile_microservice.domain.vo.DomainEventType;
import dev.golibe_fx.user_profile_microservice.domain.vo.UserId;


import dev.golibe_fx.user_profile_microservice.domain.vo.UserId;

public final class UserProfileCreatedEvent extends AbstractDomainEvent {

    private final UserId userId;

    public UserProfileCreatedEvent(UserId userId) {
        this.userId = userId;
    }

    public UserId userId() {
        return userId;
    }

    @Override
    public DomainEventType eventType() {
        return DomainEventType.USER_PROFILE_CREATED;
    }
}

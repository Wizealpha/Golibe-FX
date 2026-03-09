package dev.golibe_fx.user_profile_microservice.domain.event;

import dev.golibe_fx.user_profile_microservice.domain.vo.*;

public class DomainEventFactory {

    public static UserProfileCreatedEvent userProfileCreated(UserId userId) {
        return new UserProfileCreatedEvent(userId);
    }

    public static UserAddressUpdatedEvent userAddressUpdated(UserId userId) {
        return new UserAddressUpdatedEvent(userId);
    }

    public static UserEmailUpdatedEvent userEmailUpdated(UserId userId, EmailAddress newEmail) {
        return new UserEmailUpdatedEvent(userId, newEmail);
    }

    public static UserPhoneUpdatedEvent userPhoneUpdated(UserId userId, PhoneNumber newPhone) {
        return new UserPhoneUpdatedEvent(userId, newPhone);
    }

    // ... add other event factory methods as needed
}

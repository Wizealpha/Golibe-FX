package dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.messaging.kafka.EventMappers;

import dev.golibe_fx.user_profile_microservice.domain.event.UserProfileCreatedEvent;
import dev.golibe_fx.user_profile_microservice.avro.DomainEventType;
//import dev.golibe_fx.user_profile_microservice.avro.UserProfileCreatedEvent;
import org.apache.avro.specific.SpecificRecord;
import org.springframework.stereotype.Component;

/**
 * Manual mapper for UserProfileCreatedEvent.
 */
@Component
public class UserProfileCreatedEventAvroMapper implements AvroEventMapper<UserProfileCreatedEvent> {

    @Override
    public Class<UserProfileCreatedEvent> supports() {
        return UserProfileCreatedEvent.class;
    }

    @Override
    public SpecificRecord toAvro(UserProfileCreatedEvent domainEvent) {
        return dev.golibe_fx.user_profile_microservice.avro.UserProfileCreatedEvent.newBuilder()
                .setOccurredAt(domainEvent.occurredAt())
                .setEventType(DomainEventType.valueOf(domainEvent.eventType().name()))
                .setUserId(domainEvent.userId().getValue().toString())
                .build();
    }
}
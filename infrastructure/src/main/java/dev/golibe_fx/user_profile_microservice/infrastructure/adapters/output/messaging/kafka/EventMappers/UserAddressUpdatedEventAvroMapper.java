package dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.messaging.kafka.EventMappers;

import dev.golibe_fx.user_profile_microservice.domain.event.UserAddressUpdatedEvent;
import dev.golibe_fx.user_profile_microservice.avro.DomainEventType;
//import dev.golibe_fx.user_profile_microservice.avro.UserAddressUpdatedEvent;
import org.apache.avro.specific.SpecificRecord;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;

/**
 * Uses a MapStruct delegate (Spring component model) for compile-time generated mapping.
 */
@Component
public class UserAddressUpdatedEventAvroMapper implements AvroEventMapper<UserAddressUpdatedEvent> {

    private final Delegate delegate;

    public UserAddressUpdatedEventAvroMapper(Delegate delegate) {
        this.delegate = delegate;
    }

    @Override
    public Class<UserAddressUpdatedEvent> supports() {
        return UserAddressUpdatedEvent.class;
    }

    @Override
    public SpecificRecord toAvro(UserAddressUpdatedEvent domainEvent) {
        return delegate.toAvro(domainEvent);
    }

    //spring-aware MapStruct delegate
    @Mapper(componentModel = "spring", imports = dev.golibe_fx.user_profile_microservice.avro.DomainEventType.class)
    interface Delegate {
        @Mapping(target = "userId", expression = "java(domainEvent.getUserId().toString())")
        @Mapping(target = "occurredAt", expression = "java(domainEvent.occurredAt().truncatedTo(java.time.temporal.ChronoUnit.MILLIS))")
        @Mapping(target = "eventType", expression = "java(DomainEventType.valueOf(domainEvent.eventType().name()))")
        dev.golibe_fx.user_profile_microservice.avro.UserAddressUpdatedEvent  toAvro(UserAddressUpdatedEvent domainEvent);
    }
}
//////Registers Mappers at Startup
////
////package dev.golibe_fx.user_profile_microservice.infrastructure.config;
//package dev.golibe_fx.user_profile_microservice.infrastructure.config;
//
//import dev.golibe_fx.user_profile_microservice.domain.event.DomainEvent;
//import dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.messaging.kafka.EventMapperRegistry;
//import dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.messaging.kafka.EventMappers.AvroEventMapper;
//import dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.messaging.kafka.EventMappers.UserAddressUpdatedEventAvroMapper;
//import dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.messaging.kafka.EventMappers.UserProfileCreatedEventAvroMapper;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.util.List;
//import java.util.function.Function;
//
//@Configuration
//public class EventMapperConfig {
//
//    @Value("${kafka.topic.userProfileCreated:default-user-profile-created}")
//    private String userProfileCreatedTopic;
//
//    @Value("${kafka.topic.userAddressUpdated:default-user-address-updated}")
//    private String userAddressUpdatedTopic;
//
//    @Bean
//    public EventMapperRegistry eventMapperRegistry(
//            UserProfileCreatedEventAvroMapper userProfileCreatedMapper,
//            UserAddressUpdatedEventAvroMapper userAddressUpdatedMapper
//    ) {
//
//        List<AvroEventMapper<? extends DomainEvent>> mappers = List.of(
//                // Map domain event -> Avro event with topic
//                new AvroEventMapper<>(
//                        (Function<dev.golibe_fx.user_profile_microservice.domain.event.UserProfileCreatedEvent,
//                                dev.golibe_fx.user_profile_microservice.avro.UserProfileCreatedEvent>)
//                                userProfileCreatedMapper::toAvro,
//                        userProfileCreatedTopic
//                ),
//                new AvroEventMapper<>(
//                        (Function<dev.golibe_fx.user_profile_microservice.domain.event.UserAddressUpdatedEvent,
//                                dev.golibe_fx.user_profile_microservice.avro.UserAddressUpdatedEvent>)
//                                userAddressUpdatedMapper::toAvro,
//                        userAddressUpdatedTopic
//                )
//        );
//
//        return new EventMapperRegistry(mappers);
//    }
//}
//

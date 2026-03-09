package dev.golibe_fx.user_profile_microservice.infrastructure.adapters.input.messaging;


import dev.golibe_fx.api.event.Event;
import dev.golibe_fx.api.core.userprofile.dto.CreateUserProfileRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;

import java.util.function.Consumer;

/**
 * Reactive functional consumer for user-profile events.
 * Listens to the Kafka topic 'user-profile-events'
 * and dispatches domain logic based on Event.Type.
 */
@Configuration
public class UserProfileEventConsumer {

    private static final Logger LOG = LoggerFactory.getLogger(UserProfileEventConsumer.class);

    @Bean
    public Consumer<Message<Event<String, Object>>> userProfileConsumer() {
        return message -> {
            Event<String, Object> event = message.getPayload();

            LOG.info("Received event: type={}, key={}, createdAt={}",
                    event.getEventType(), event.getKey(), event.getEventCreatedAt());

            try {
                switch (event.getEventType()) {
                    case CREATE -> handleCreate(event);
                    case UPDATE -> handleUpdate(event);
                    case DELETE -> handleDelete(event);
                    default -> LOG.warn("Unknown event type: {}", event.getEventType());
                }
            } catch (Exception e) {
                LOG.error(" Error processing event: {}", event, e);
                throw e; // Let DLQ or retry mechanism handle it
            }
        };
    }

    private void handleCreate(Event<String, Object> event) {
        LOG.info("Handling CREATE user profile event for key={}", event.getKey());

        // Deserialize the data payload to CreateUserProfileRequest
        Object data = event.getData();
        if (data instanceof CreateUserProfileRequest createReq) {
            LOG.info("👤 Creating user profile for username={}, email={}",
                    createReq.username(), createReq.email());
            // TODO: call domain service / repository to persist
        } else {
            LOG.warn(" Invalid payload type for CREATE: {}", data.getClass());
        }
    }

    private void handleUpdate(Event<String, Object> event) {
        LOG.info("Handling UPDATE user profile event for key={}", event.getKey());
        // TODO: implement update logic
    }

    private void handleDelete(Event<String, Object> event) {
        LOG.info("Handling DELETE user profile event for key={}", event.getKey());
        // TODO: implement delete logic
    }
}



//Flexible Properties Loader

package dev.golibe_fx.user_profile_microservice.infrastructure.config;



import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
@ConfigurationProperties(prefix = "app.kafka")
public class KafkaTopicsProperties {

    private Map<String, String> topics;

    public Map<String, String> getTopics() {
        return topics;
    }

    public void setTopics(Map<String, String> topics) {
        this.topics = topics;
    }

    public String getTopicForEvent(Class<?> eventClass) {
        return topics.get(eventClass.getSimpleName());
    }
}

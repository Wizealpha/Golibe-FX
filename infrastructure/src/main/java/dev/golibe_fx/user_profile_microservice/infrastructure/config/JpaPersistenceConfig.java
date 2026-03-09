package dev.golibe_fx.user_profile_microservice.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@Profile({"local-jdbc", "docker-jdbc"})
@EnableJpaRepositories(
        basePackages = "dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.postgre.repository"
)
public class JpaPersistenceConfig {
    // Rely entirely on Spring Boot auto-config for DataSource & EntityManagerFactory.
}
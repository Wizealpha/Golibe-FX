//this configuation class is optional Enforce Build-Time Mode

package dev.golibe_fx.user_profile_microservice.infrastructure.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class BuildTimePersistenceModeVerifier {

    @Bean
    CommandLineRunner verifyPersistence(Environment env) {
        return args -> {
            boolean jdbcProfile = env.acceptsProfiles("docker-jdbc", "local-jdbc");
            boolean hasJpa = classExists("org.springframework.data.jpa.repository.JpaRepository");
            if (jdbcProfile && !hasJpa) {
                throw new IllegalStateException("Spring profile requires JPA, but JPA dependencies are missing. Rebuild with -Pjdbc-persistence.");
            }
        };
    }

    private boolean classExists(String name) {
        try { Class.forName(name); return true; } catch (ClassNotFoundException e) { return false; }
    }
}
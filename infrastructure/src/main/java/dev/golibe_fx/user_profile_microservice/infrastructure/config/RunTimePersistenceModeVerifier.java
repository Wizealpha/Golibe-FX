package dev.golibe_fx.user_profile_microservice.infrastructure.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class RunTimePersistenceModeVerifier implements CommandLineRunner {
    private final Environment env;
    public RunTimePersistenceModeVerifier(Environment env) { this.env = env; }
    @Override public void run(String... args) {
        boolean jdbcProfile = env.acceptsProfiles("docker-jdbc","local-jdbc");
        boolean hasJpa = classExists("org.springframework.data.jpa.repository.JpaRepository");
        if (jdbcProfile && !hasJpa) {
            throw new IllegalStateException("JDBC profile active but JPA classes not on classpath. Rebuild with -Pjdbc-persistence.");
        }
    }
    private boolean classExists(String name) {
        try { Class.forName(name); return true; } catch (ClassNotFoundException e) { return false; }
    }
}
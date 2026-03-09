package dev.golibe_fx.user_profile_microservice.application.ports.out;

import java.time.Instant;

public interface TimeProvider {
    Instant now();
}


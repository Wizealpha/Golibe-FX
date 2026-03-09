package dev.golibe_fx.user_profile_microservice.infrastructure.adapters.output.timeprovider;
import dev.golibe_fx.user_profile_microservice.application.ports.out.TimeProvider;

import java.time.Instant;

public class SystemTimeProvider implements TimeProvider {
    @Override public Instant now(){ return Instant.now(); }
}

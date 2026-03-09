package dev.golibe_fx.user_profile_microservice.domain.exception;

public class ProfileNotFoundException extends DomainException {
    public ProfileNotFoundException(String id) { super("UserProfile not found: " + id); }
}

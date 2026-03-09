package dev.golibe_fx.user_profile_microservice.domain.exception;

public class DuplicateEmailException extends DomainException {
    public DuplicateEmailException(String email) { super("Email already in use: " + email); }
}

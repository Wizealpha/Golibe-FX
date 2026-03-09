package dev.golibe_fx.user_profile_microservice.domain.vo;

import dev.golibe_fx.user_profile_microservice.domain.specification.PasswordStrengthSpecification;

import java.util.Objects;

public final class Password {

    private final String value;

    public Password(String value) {
        if (!new PasswordStrengthSpecification().isSatisfiedBy(value)) {
            throw new IllegalArgumentException("Weak password: " + value);
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "********"; // never expose raw password
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Password)) return false;
        Password password = (Password) o;
        return Objects.equals(value, password.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}

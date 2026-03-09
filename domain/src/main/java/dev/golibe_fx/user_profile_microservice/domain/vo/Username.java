package dev.golibe_fx.user_profile_microservice.domain.vo;

import dev.golibe_fx.user_profile_microservice.domain.exception.ValidationException;

import java.util.Objects;

public final class Username {
    private final String value;

    public Username(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationException("Username cannot be null or empty");
        }
        if (value.length() < 3 || value.length() > 30) {
            throw new ValidationException("Username must be between 3 and 30 characters");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Username)) return false;
        Username username = (Username) o;
        return Objects.equals(value, username.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}

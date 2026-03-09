package dev.golibe_fx.user_profile_microservice.domain.vo;

import dev.golibe_fx.user_profile_microservice.domain.exception.ValidationException;

import java.util.Objects;

public final class PhoneNumber {
    private final String value;

    public PhoneNumber(String value) {
        if (value == null || !value.matches("^\\+?[0-9]{7,15}$")) {
            throw new ValidationException("Invalid phone number: " + value);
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
        if (!(o instanceof PhoneNumber)) return false;
        PhoneNumber that = (PhoneNumber) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}

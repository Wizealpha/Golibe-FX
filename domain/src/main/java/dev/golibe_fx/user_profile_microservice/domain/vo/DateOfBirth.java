package dev.golibe_fx.user_profile_microservice.domain.vo;

import dev.golibe_fx.user_profile_microservice.domain.exception.ValidationException;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

public final class DateOfBirth {
    private final LocalDate value;

    public DateOfBirth(LocalDate dob) {
        if (dob == null) {
            throw new ValidationException("Date of birth cannot be null");
        }
        int age = Period.between(dob, LocalDate.now()).getYears();
        if (age < 18) {
            throw new ValidationException("User must be at least 18 years old.");
        }
        this.value = dob;
    }

    public LocalDate value() {
        return value;
    }

    @Override
    public String toString() {
        return value.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DateOfBirth)) return false;
        DateOfBirth that = (DateOfBirth) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}

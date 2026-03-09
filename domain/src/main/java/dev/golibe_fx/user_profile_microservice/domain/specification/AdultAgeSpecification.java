package dev.golibe_fx.user_profile_microservice.domain.specification;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

/**
 * Specification that ensures the user's date of birth corresponds
 * to an adult age (default: 18 years or configurable).
 */
public class AdultAgeSpecification extends BaseSpecification<LocalDate> {

    private final int minimumAge;

    /**
     * Default constructor assumes 18 years as the minimum adult age.
     */
    public AdultAgeSpecification() {
        this(18);
    }

    /**
     * Constructor to customize the minimum age if needed.
     *
     * @param minimumAge minimum age in years
     */
    public AdultAgeSpecification(int minimumAge) {
        if (minimumAge < 0) {
            throw new IllegalArgumentException("Minimum age cannot be negative");
        }
        this.minimumAge = minimumAge;
    }

    @Override
    public boolean isSatisfiedBy(LocalDate dateOfBirth) {
        Objects.requireNonNull(dateOfBirth, "Date of birth cannot be null");
        return Period.between(dateOfBirth, LocalDate.now()).getYears() >= minimumAge;
    }

    public int getMinimumAge() {
        return minimumAge;
    }
}

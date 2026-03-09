package dev.golibe_fx.user_profile_microservice.domain.specification;

import java.util.regex.Pattern;

public class EmailFormatSpecification extends BaseSpecification<String> {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    @Override
    public boolean isSatisfiedBy(String candidate) {
        return candidate != null && EMAIL_PATTERN.matcher(candidate).matches();
    }
}

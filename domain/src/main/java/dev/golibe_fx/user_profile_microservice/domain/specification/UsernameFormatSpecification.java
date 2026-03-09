package dev.golibe_fx.user_profile_microservice.domain.specification;

import java.util.regex.Pattern;

public class UsernameFormatSpecification extends BaseSpecification<String> {

    private static final Pattern USERNAME_PATTERN =
            Pattern.compile("^[A-Za-z0-9._-]{3,20}$");

    @Override
    public boolean isSatisfiedBy(String candidate) {
        return candidate != null && USERNAME_PATTERN.matcher(candidate).matches();
    }
}

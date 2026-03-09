package dev.golibe_fx.user_profile_microservice.domain.specification;

import java.util.regex.Pattern;

public class PasswordStrengthSpecification extends BaseSpecification<String> {

    private static final Pattern PASSWORD_PATTERN =
            Pattern.compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$");

    @Override
    public boolean isSatisfiedBy(String candidate) {
        return candidate != null && PASSWORD_PATTERN.matcher(candidate).matches();
    }
}

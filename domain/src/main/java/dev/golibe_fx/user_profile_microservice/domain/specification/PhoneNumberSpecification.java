package dev.golibe_fx.user_profile_microservice.domain.specification;

import java.util.regex.Pattern;

public class PhoneNumberSpecification extends BaseSpecification<String> {

    private static final Pattern PHONE_PATTERN =
            Pattern.compile("^\\+?[1-9]\\d{9,14}$");

    @Override
    public boolean isSatisfiedBy(String candidate) {
        return candidate != null && PHONE_PATTERN.matcher(candidate).matches();
    }
}

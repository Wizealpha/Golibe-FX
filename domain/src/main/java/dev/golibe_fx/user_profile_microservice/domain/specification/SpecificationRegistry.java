//this help  reuse specifications across bounded contexts without tying to Spring:


package dev.golibe_fx.user_profile_microservice.domain.specification;

import java.util.HashMap;
import java.util.Map;

public class SpecificationRegistry {

    private static final Map<String, Specification<?>> REGISTRY = new HashMap<>();

    static {
        REGISTRY.put("emailFormat", new EmailFormatSpecification());
        REGISTRY.put("phoneFormat", new PhoneNumberSpecification());
        REGISTRY.put("usernameFormat", new UsernameFormatSpecification());
        REGISTRY.put("passwordStrength", new PasswordStrengthSpecification());

    }

    @SuppressWarnings("unchecked")
    public static <T> Specification<T> get(String key) {
        return (Specification<T>) REGISTRY.get(key);
    }
}

package dev.golibe_fx.user_profile_microservice.domain.service;

public interface UserProfileDomainService
        extends UserProfileManagementService,
        UserProfileSecurityService,
        UserProfileValidationService {
    // no additional methods — acts as a consolidated contract
}

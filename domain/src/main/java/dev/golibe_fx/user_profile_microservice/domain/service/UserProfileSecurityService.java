package dev.golibe_fx.user_profile_microservice.domain.service;

import dev.golibe_fx.user_profile_microservice.domain.entity.UserProfile;

public interface UserProfileSecurityService {

    // ---------------- Security / login domain operations ----------------

    UserProfile registerFailedLogin(UserProfile profile, int lockAfterAttempts);

    UserProfile resetFailedLogins(UserProfile profile);

    UserProfile forceLock(UserProfile profile, String reason);

    UserProfile forceUnlock(UserProfile profile);
}

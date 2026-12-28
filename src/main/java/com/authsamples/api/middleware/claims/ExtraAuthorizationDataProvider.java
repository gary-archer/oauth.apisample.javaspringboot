package com.authsamples.api.middleware.claims;

import org.jose4j.jwt.JwtClaims;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import com.authsamples.api.logic.repositories.UserRepository;

/*
 * Add extra authorization values that you cannot, or do not want to, manage in the authorization server
 */
@Component
@Scope(value = ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public final class ExtraAuthorizationDataProvider {

    private final UserRepository userRepository;

    public ExtraAuthorizationDataProvider(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /*
     * Get extra values from the API's own data
     */
    public ExtraAuthorizationData get(JwtClaims jwtClaims) {

        var managerId = ClaimsReader.getStringClaim(jwtClaims, CustomClaimNames.ManagerId);
        return this.userRepository.getUserInfoForManagerId(managerId);
    }
}

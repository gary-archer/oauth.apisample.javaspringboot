package com.authsamples.api.middleware.claims;

import org.jose4j.jwt.JwtClaims;
import lombok.Getter;

/*
 * The claims for this API
 */
public class ClaimsPrincipal {

    /*
     * Verifiable claims from the access token
     */
    @Getter
    private final JwtClaims jwt;

    /*
     * Additional authorization values that the API's business logic also treats like claims
     */
    @Getter
    private final ExtraAuthorizationData extraData;

    /*
     * The OAuth filter constructs the claims principal
     */
    public ClaimsPrincipal(JwtClaims jwtClaims, ExtraAuthorizationData extraData) {
        this.jwt = jwtClaims;
        this.extraData = extraData;
    }

    /*
     * Return the subject claim as an anonymous user identifier
     */
    public String getSubject() {
        return ClaimsReader.getStringClaim(this.jwt, "sub");
    }
}

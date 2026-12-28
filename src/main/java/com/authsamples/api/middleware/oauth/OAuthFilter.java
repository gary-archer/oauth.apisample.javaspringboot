package com.authsamples.api.middleware.oauth;

import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import com.authsamples.api.dependencies.CustomRequestScope;
import com.authsamples.api.middleware.claims.AuthorizationCache;
import com.authsamples.api.middleware.claims.ClaimsPrincipal;
import com.authsamples.api.middleware.claims.ClaimsReader;
import com.authsamples.api.middleware.claims.ExtraAuthorizationData;
import com.authsamples.api.middleware.claims.ExtraAuthorizationDataProvider;
import com.authsamples.api.middleware.errors.ErrorFactory;

/*
 * A class to create the claims principal at the start of every API request
 */
@Component
@Scope(value = CustomRequestScope.NAME)
public final class OAuthFilter {

    private final AuthorizationCache cache;
    private final AccessTokenValidator tokenValidator;
    private final ExtraAuthorizationDataProvider authorizationDataProvider;

    public OAuthFilter(
            AuthorizationCache cache,
            AccessTokenValidator tokenValidator,
            ExtraAuthorizationDataProvider authorizationDataProvider) {

        this.cache = cache;
        this.tokenValidator = tokenValidator;
        this.authorizationDataProvider = authorizationDataProvider;
    }

    /*
     * Validate the OAuth access token and then look up other values
     */
    public ClaimsPrincipal execute(HttpServletRequest request) {

        // First read the access token
        String accessToken = BearerToken.read(request);
        if (accessToken == null) {
            throw ErrorFactory.createClient401Error("No access token was supplied in the bearer header");
        }

        // Validate the JWT access token on every API request, in a zero trust manner
        var jwtClaims = this.tokenValidator.execute(accessToken);

        // Look up cached authorization values
        String accessTokenHash = DigestUtils.sha256Hex(accessToken);
        var extraData = this.cache.getUserAttributes(accessTokenHash);
        if (extraData != null) {
            return new ClaimsPrincipal(jwtClaims, extraData);
        }

        // On the first request with a particular access token, look up extra authorization values
        extraData = this.authorizationDataProvider.get(jwtClaims);
        this.cache.setUserAttributes(accessTokenHash, extraData, ClaimsReader.getExpiryClaim(jwtClaims));

        // Return a useful claims principal for the API's authorization logic
        return new ClaimsPrincipal(jwtClaims, extraData);
    }
}

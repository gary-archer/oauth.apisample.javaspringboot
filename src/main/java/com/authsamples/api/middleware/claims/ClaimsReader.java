package com.authsamples.api.middleware.claims;

import org.jose4j.jwt.JwtClaims;
import org.jose4j.jwt.MalformedClaimException;
import org.springframework.util.StringUtils;
import com.authsamples.api.middleware.errors.ErrorUtils;

/*
 * A utility to read claims defensively
 */
public final class ClaimsReader {

    private ClaimsReader() {
    }

    /*
     * Get a mandatory string claim from the claims payload
     */
    public static String getStringClaim(JwtClaims data, String name) {
        return ClaimsReader.getStringClaim(data, name, true);
    }

    /*
     * Get a string claim from the claims payload
     */
    public static String getStringClaim(JwtClaims data, String name, boolean required) {

        try {
            var value = data.getClaimValue(name, String.class);
            if (!StringUtils.hasLength(value)) {
                if (required) {
                    throw ErrorUtils.fromMissingClaim(name);
                } else {
                    return "";
                }
            }

            return value;

        } catch (MalformedClaimException ex) {
            throw ErrorUtils.fromMissingClaim(name);
        }
    }

    /*
     * All API requests after a user authenticates use written to API logs with the same session ID
     */
    public static String getSessionId(JwtClaims data) {

        var claimNames = new String[]{"delegation_id", "delegationId", "sid"};
        for (String claimName : claimNames) {

            var result = ClaimsReader.getStringClaim(data, claimName, false);
            if (!result.isEmpty()) {
                return result;
            }
        }

        return "";
    }

    /*
     * Get an integer claim from the claims payload
     */
    public static int getExpiryClaim(JwtClaims data) {

        try {
            return (int) data.getExpirationTime().getValue();

        } catch (MalformedClaimException ex) {
            throw ErrorUtils.fromMissingClaim("exp");
        }
    }
}

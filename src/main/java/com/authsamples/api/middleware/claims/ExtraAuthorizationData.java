package com.authsamples.api.middleware.claims;

import lombok.Getter;

/*
 * Represents extra authorization values not received in access tokens
 */
public final class ExtraAuthorizationData {

    @Getter
    private final String title;

    @Getter
    private final String[] regions;

    /*
     * A default constructor for Jackson deserialization
     */
    public ExtraAuthorizationData() {
        title = "";
        regions = new String[0];
    }

    /*
     * Construct with values from the API's own data
     */
    public ExtraAuthorizationData(String title, String[] regions) {
        this.title = title;
        this.regions = regions;
    }
}

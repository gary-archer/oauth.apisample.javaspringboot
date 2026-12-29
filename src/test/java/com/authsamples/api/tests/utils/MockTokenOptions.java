package com.authsamples.api.tests.utils;

import lombok.Getter;
import lombok.Setter;

public class MockTokenOptions {

    @Getter
    @Setter
    private String issuer;

    @Getter
    @Setter
    private String audience;

    @Getter
    @Setter
    private String scope;

    @Getter
    @Setter
    public String sessionId;

    @Getter
    @Setter
    private int expiryMinutes;

    @Getter
    private String subject;

    @Getter
    private String managerId;

    @Getter
    private String role;

    public MockTokenOptions(String sessionId) {

        this.issuer = "https://login.authsamples-dev.com";
        this.audience = "https://api.authsamples.com";
        this.scope = "openid profile investments";
        this.sessionId = sessionId;
        this.expiryMinutes = 15;
        this.subject = "";
        this.managerId = "";
        this.role = "";
    }

    /*
     * Test with the user identities for the standard user
     */
    public void useStandardUser() {
        this.subject = "a6b404b1-98af-41a2-8e7f-e4061dc0bf86";
        this.managerId = "10345";
        this.role = "user";

    }

    /*
     * Test with the user identities for the admin user
     */
    public void useAdminUser() {
        this.subject = "77a97e5b-b748-45e5-bb6f-658e85b2df91";
        this.managerId = "20116";
        this.role = "admin";
    }
}

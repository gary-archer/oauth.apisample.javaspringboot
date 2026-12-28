package com.authsamples.api.logic.repositories;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Repository;
import com.authsamples.api.middleware.claims.ExtraAuthorizationData;

/*
 * A repository that returns hard coded data, whereas a real implementation would use a database lookup
 */
@Repository
@Scope(value = ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public final class UserRepository {

    /*
     * Receive the manager ID in the access token, as a useful API identity, then look up extra authorization values
     */
    public ExtraAuthorizationData getUserInfoForManagerId(String managerId) {

        if (managerId.equals("20116")) {

            // These values are used for the guestadmin@example.com user account
            return new ExtraAuthorizationData("Global Manager", new String[]{"Europe", "USA", "Asia"});

        } else if (managerId.equals("10345")) {

            // These values are used for the guestuser@example.com user account
            return new ExtraAuthorizationData("Regional Manager", new String[]{"USA"});

        } else {

            // Use empty values for unrecognized users
            return new ExtraAuthorizationData();
        }
    }
}

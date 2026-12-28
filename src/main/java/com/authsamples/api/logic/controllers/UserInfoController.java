package com.authsamples.api.logic.controllers;

import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.authsamples.api.dependencies.CustomRequestScope;
import com.authsamples.api.logic.entities.ClientUserInfo;
import com.authsamples.api.utilities.ClaimsPrincipalHolder;

/*
 * This user info is separate to the OpenID Connect user info that returns core user attributes
 */
@RestController
@Scope(value = CustomRequestScope.NAME)
@RequestMapping(value = "userinfo")
public class UserInfoController {

    private final ClaimsPrincipalHolder claimsHolder;

    /*
     * The claims holder may be injected into the controller before the OAuth filter runs
     * The OAuth filter then runs before any methods are called
     */
    public UserInfoController(ClaimsPrincipalHolder claimsHolder) {
        this.claimsHolder = claimsHolder;
    }

    /*
     * Return product specific user info from the API to clients
     */
    @GetMapping(value = "")
    public ClientUserInfo getUserInfo() {

        var extraData = this.claimsHolder.getClaims().getExtraData();

        var userInfo = new ClientUserInfo();
        userInfo.setTitle(extraData.getTitle());
        userInfo.setRegions(extraData.getRegions());
        return userInfo;
    }
}

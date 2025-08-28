package com.mysite.core.models;

import com.day.cq.wcm.api.Page;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import javax.annotation.PostConstruct;
import javax.inject.Inject;

import org.apache.jackrabbit.api.security.user.UserManager;
import org.apache.jackrabbit.api.security.user.Authorizable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Model(adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class UserCheckerBean {

    private static final Logger log = LoggerFactory.getLogger(UserCheckerBean.class);

    @Inject
    private Resource resource;

    @Inject
    private ResourceResolver resourceResolver;

    @ValueMapValue
    private String username;

    public boolean userExists;

    @PostConstruct
    protected void init() {
        try {
            UserManager userManager = resourceResolver.adaptTo(UserManager.class);

            if (username != null && userManager != null) {
                Authorizable user = userManager.getAuthorizable(username);
                userExists = user != null;
            } else {
                userExists = false;
            }
        } catch (Exception e) {
            log.error("Error while checking user existence: ", e);
            userExists = false;
        }
    }

    public boolean isUserExists() {
        return userExists;
    }

    public String getUsername() {
        return username;
    }
}


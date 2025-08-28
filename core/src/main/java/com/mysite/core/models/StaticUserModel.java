package com.mysite.core.models;

import org.apache.commons.logging.Log;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;

@Model(adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class StaticUserModel {

    private static final Logger LOG = LoggerFactory.getLogger(StaticUserModel.class);
    public String getFirstname() {
        LOG.info(firstname);
        return firstname;
    }



    @ValueMapValue
    private String firstname;
    // Holds the static username
 // Flag to simulate data status

    // This method runs after all injections are done


    // Getter to be used in HTL: ${model.username}

}

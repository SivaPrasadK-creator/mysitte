package com.mysite.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Model(
        adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class MultiField {
    private static final Logger LOG = LoggerFactory.getLogger(MultiField.class);

    @ValueMapValue
    private String nameofEMP;

    public String getName() {
        LOG.info("getName: {}", nameofEMP);

        return nameofEMP;
    }
}

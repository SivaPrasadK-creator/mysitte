package com.mysite.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class TitleModel {

    @ValueMapValue
    private String firstName;

    @ValueMapValue
    private String type;

    @ValueMapValue
    private String link;

    @ValueMapValue
    private boolean openInNewTab;

    @ValueMapValue
    private String id;

    public String getFirstName() {
        return firstName;
    }

    public String getType() {
        return type;
    }

    public String getLink() {
        return link;
    }

    public boolean isOpenInNewTab() {
        return openInNewTab;
    }

    public String getId() {
        return id;
    }
}

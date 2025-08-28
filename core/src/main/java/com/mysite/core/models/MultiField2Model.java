package com.mysite.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Model(
        adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class MultiField2Model {

    private static final Logger LOG = LoggerFactory.getLogger(MultiField2Model.class);

    @ChildResource(name = "multifield") // make sure node name is 'multifield'
    private List<MultiField> multifield;

    public List<String> getUserMultifield() {
        LOG.info("getMultifield called: {}", multifield);
        List<String> ls=new ArrayList<>();
        for (MultiField item : multifield) {
            LOG.info("MultiField value -> Name: {}", item.getName());
            ls.add(item.getName());
        }
        return ls;
    }
}

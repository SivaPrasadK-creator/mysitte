/*
package com.mysite.core.models;


import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ValueMap;
import org.apache.sling.models.annotations.*;
import org.apache.sling.models.annotations.injectorspecific.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Model(adaptables = Resource.class,
        resourceType = "mysite/components/navbar",
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class NavBarModel {
    private static final Logger log = LoggerFactory.getLogger(NavBarModel.class);

    @ChildResource(name = "navitems")
    private Resource navItems;

    @ChildResource(name="navbuttons")
    private Resource navButtons;

    public List<String> getNavButton() {

        List<String> ls=new ArrayList<>();
        for(Resource resource:navButtons.getChildren()){
            ValueMap vm=resource.getValueMap();
            log.info("valuemap of the button {}",vm);
            ls.add((String) vm.get("buttonvalue"));

        }
        return ls;

    }


    public String getImages() {

        return images;
    }

    @ValueMapValue
    private String images;

    public List<String> getNavItem() {
        List<String> ls=new ArrayList<>();
        for(Resource resource:navItems.getChildren()){
            ValueMap vm=resource.getValueMap();
            log.info("valueMap {}",vm);
            ls.add((String) vm.get("value"));

        }
        return ls;
    }

}
*/
package com.mysite.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ValueMap;
import org.apache.sling.models.annotations.*;
import org.apache.sling.models.annotations.injectorspecific.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

@Model(adaptables = Resource.class,
        resourceType = "mysite/components/navbar",
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class NavBarModel22 {

    private static final Logger log = LoggerFactory.getLogger(NavBarModel22.class);

    @ValueMapValue
    private String images;

    @ChildResource(name = "navitems")
    private Resource navItems;

    @ChildResource(name = "navbuttons")
    private Resource navButtons;

    public String getImages() {
        return images;
    }

    public List<String> getNavItem() {
        List<String> items = new ArrayList<>();
        if (navItems != null) {
            for (Resource item : navItems.getChildren()) {
                ValueMap vm = item.getValueMap();
                items.add(vm.get("value", ""));
            }
        }
        return items;
    }

    public List<String> getNavButton() {
        List<String> buttons = new ArrayList<>();
        if (navButtons != null) {
            for (Resource btn : navButtons.getChildren()) {
                ValueMap vm = btn.getValueMap();
                buttons.add(vm.get("buttonvalue", ""));
            }
        }
        return buttons;
    }
}

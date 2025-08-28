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

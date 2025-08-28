//package com.mysite.core.models;
//
//import org.apache.sling.api.resource.Resource;
//import org.apache.sling.models.annotations.DefaultInjectionStrategy;
//import org.apache.sling.models.annotations.Model;
//import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
//
//import javax.inject.Inject;
//
//@Model(
//        adaptables = Resource.class,
//        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
//)
//public class NameModel  {
//
//    @ValueMapValue
//    private String firstname;
//
//    @ValueMapValue
//    private String lastname;
//
//    @ValueMapValue
//    private String Fullname;
//
//    @Inject
//    private MyInterface impl;
//
//
//
//    public String getFirstname() {
//        return impl.getfirstName();
//    }
//
//    public String getLastname() {
//        return impl.getlastName();
//    }
//
//    public String getFullname() {
//        return impl.getFullname();
//    }
//}


package com.mysite.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;

@Model(
        adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class NameModel {

    @ValueMapValue
    private String firstname;

    @ValueMapValue
    private String lastname;

    @OSGiService
    private MyInterface impl;

    public String getFirstname() {
        return (firstname != null && !firstname.isEmpty()) ? firstname : impl.getFirstName();
    }

    public String getLastname() {
        return (lastname != null && !lastname.isEmpty()) ? lastname : impl.getLastName();
    }

    public String getFullname() {
        return getFirstname() + " " + getLastname();
    }
}






//package com.mysite.core.models;
//
//import org.osgi.service.component.annotations.Component;
//
//@Component(service = MyInterface.class)
//public class Impl implements MyInterface
//{
//    @Override
//    public String getfirstName() {
//        return "siva";
//    }
//
//    @Override
//    public String getlastName() {
//        return "prasad";
//    }
//
//    @Override
//    public String getFullname() {
//        return "kaviti";
//    }
//}

package com.mysite.core.models;

import org.osgi.service.component.annotations.Component;

/**
 * This OSGi service provides static fallback values or processing logic.
 */
@Component(service = MyInterface.class)
public class Impl implements MyInterface {

    private String firstName = "DefaultFirst";
    private String lastName = "DefaultLast";

    @Override
    public String getFirstName() {
        return firstName;
    }

    @Override
    public String getLastName() {
        return lastName;
    }

    @Override
    public String getFullName() {
        return firstName + " " + lastName;
    }


}

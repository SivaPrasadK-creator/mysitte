package com.mysite.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(
        adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class EmployeeModel {

    @ValueMapValue
    private String empName;

    @ValueMapValue
    private String empSalary;

    @ValueMapValue
    private String empFullname;

    @ValueMapValue(name = "jcr:primaryType") // Optional, in case you want to show node info
    private String nodeType;

    public String getEmpName() {
        return empName;
    }

    public String getEmpSalary() {
        return empSalary;
    }

    public String getEmpFullname() {
        return empFullname;
    }

    public String getNodeType() {
        return nodeType;
    }
}

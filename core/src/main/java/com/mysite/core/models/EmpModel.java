package com.mysite.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Default;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.Via;
import org.apache.sling.models.annotations.injectorspecific.Self;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;
import javax.inject.Named;

@Model(
        adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class EmpModel {

    private static final Logger log = LoggerFactory.getLogger(EmpModel.class);

    @ValueMapValue
    private String empName;

    @ValueMapValue(name = "empSalary")
    private String empSalary;

    @ValueMapValue
    @Default(values = "kaviti siva prasad")
    private String empFullname;

    @Self
    private Resource currentResource;

    public String getName() {
        return currentResource != null ? currentResource.getName() : "unknown";
    }

    public String getEmpName() {
        return empName;
    }

    public String getEmpSalary() {
        return empSalary;
    }

    public String getEmpFullname() {
        return empFullname;
    }

    public String getUserloginfun() {
        log.info("This is new log: {}, salary: {}, fullname: {}", empName, empSalary, empFullname);
        log.info("This is new log2: {}, salary: {}, fullname: {}", empName, empSalary, empFullname);
        log.info("This is new log3: {}, salary: {}, fullname: {}", empName, empSalary, empFullname);
        log.info("This is new log4: {}, salary: {}, fullname: {}", empName, empSalary, empFullname);
        log.info("This is new log5: {}, salary: {}, fullname: {}", empName, empSalary, empFullname);
        log.info("EmpModel initialized with name: {}, salary: {}, fullname: {}", empName, empSalary, empFullname); log.info("EmpModel initialized with name: {}, salary: {}, fullname: {}", empName, empSalary, empFullname);
        log.info("EmpModel initialized with name: {}, salary: {}, fullname: {}", empName, empSalary, empFullname);
        log.info("EmpModel initialized with name: {}, salary: {}, fullname: {}", empName, empSalary, empFullname);
        log.info("EmpModel initialized with name: {}, salary: {}, fullname: {}", empName, empSalary, empFullname);
        log.error("EmpModel initialized with name: {}, salary: {}, fullname: {}", empName, empSalary, empFullname);
        log.warn("im warning");
        log.debug("im debugged");
        log.trace("im tracing");


        return empSalary;
    }

//    @Self
//    @Via("resource")
//    @Named("empName")
//    private Resource empNameResource;
//
//    public String getButtonTitle() {
//        return empNameResource != null ? empNameResource.getValueMap().get("title", "Not Set") : "Resource Missing";
//        log.info("check the info: {}",empNameResource );
//    }
@Self
@Via("resource")
@Named("empName")
private Resource empNameResource;

    public String getButtonTitle() {
        if (empNameResource != null) {
            String title = empNameResource.getValueMap().get("title", "Not Set");
            log.info("check the info: {}", empNameResource.getPath());
            return title;
        } else {
            log.warn("empNameResource is null");
            return "Resource Missing";
        }
    }



    @PostConstruct
    protected void init() {
        log.info("Inside @PostConstruct - empName: {}, empSalary: {}, empFullname: {}", empName, empSalary, empFullname);

        if (empName == null || empSalary == null) {
            log.warn("Some values are missing in the resource: {}", currentResource != null ? currentResource.getPath() : "null");
        }
    }
}

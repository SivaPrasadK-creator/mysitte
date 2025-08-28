package com.mysite.core.schedulers;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.AttributeType;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

    @ObjectClassDefinition(
            name = "Tab method",
            description = "fill the details to create the job"
    )
    public  @interface TabSchedular {


        @AttributeDefinition(
                name = "Emp Name",
                description = "enter the name of the Emp",
                type = AttributeType.STRING

        )
        String name();

        @AttributeDefinition(
                name = "cron",
                description = "write the corn expression",
                type = AttributeType.STRING
        )
        String cron();

        @AttributeDefinition(
                name = "isenabled",
                description = "check the box if u want to enable the scheduler",
                type = AttributeType.BOOLEAN
        )
        boolean enabled();

        @AttributeDefinition(
                name = "enter special id",
                description = "enter id to trigger specific logic",
                type = AttributeType.STRING
        )
        String report();

    }



package com.mysite.core.schedulers;

import org.apache.sling.commons.scheduler.ScheduleOptions;
import org.apache.sling.commons.scheduler.Scheduler;
import org.osgi.framework.ServiceReference;
import org.osgi.service.component.annotations.*;
import org.osgi.service.metatype.annotations.Designate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.module.Configuration;

@Component(service = Runnable.class,
        immediate = true

)
@Designate(ocd = TabSchedular.class, factory = true)
public class TabSchedularImp  implements Runnable{
    Logger logger = LoggerFactory.getLogger(TabSchedular.class);

    @Reference
    private Scheduler scheduler;

    private String instanceId;
    private  String report;

    private void schedule(final TabSchedular config){
        ScheduleOptions options = scheduler.EXPR(config.cron());
        options.name(this.instanceId);
        options.canRunConcurrently(true);

        scheduler.schedule(this, options);
    }

    private void unschedule(){
        if (this.instanceId != null){
            scheduler.unschedule(this.instanceId);
        }
    }

    @Activate @Modified
    public void configure(final TabSchedular config){
        this.instanceId = config.name();
        this.report = config.report();

        unschedule();

        if(config.enabled()){
            schedule(config);
            logger.info("scheduled");
            logger.info("scheduled"+instanceId);
        }
    }

    @Deactivate
    public void kill(){
        unschedule();
    }

    public void run() {
        if("s".equals(this.report)){
            logger.info("hii siva ur job is running successfully"+this.instanceId);
        }

    }
}



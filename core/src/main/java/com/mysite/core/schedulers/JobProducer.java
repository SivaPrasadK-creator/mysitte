package com.mysite.core.schedulers;

import org.apache.sling.event.jobs.Job;
import org.apache.sling.event.jobs.consumer.JobConsumer;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

    @Component(immediate = true, service = JobConsumer.class, property = {
            JobConsumer.PROPERTY_TOPICS + "=myJob"
    })
    public class JobProducer implements JobConsumer {
        Logger log = LoggerFactory.getLogger(JobConsumer.class);
        @Override
        public JobResult process(Job job) {
            String time = job.getProperty("time",String.class);
            String msg = job.getProperty("msg",String.class);
            String topic = job.getTopic();

            log.info(time + " siva prasad time and messages" + msg);
            log.info(topic);

            return JobResult.OK;
        }
    }



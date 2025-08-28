package com.mysite.core.schedulers;

import org.apache.sling.event.jobs.Job;
import org.apache.sling.event.jobs.consumer.JobConsumer;
import org.osgi.service.component.annotations.Component;

@Component(
        service = JobConsumer.class,
        property = {
                JobConsumer.PROPERTY_TOPICS + "=com/example/jobs/sample"
        }
)
public class SampleJobConsumer implements JobConsumer {

    @Override
    public JobResult process(Job job) {
        String message = job.getProperty("message", String.class);

        if (message != null) {
            System.out.println(" Processing job with message: " + message);
            return JobResult.OK; // processed successfully
        } else {
            return JobResult.FAILED; // job failed
        }
    }
}


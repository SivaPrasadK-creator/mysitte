package com.mysite.core.schedulers;

import org.apache.sling.event.jobs.Job;
import org.apache.sling.event.jobs.JobManager;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import java.util.HashMap;
import java.util.Map;

@Component(service = JobPostingService.class)
public class JobPostingService {
    @Reference
    private JobManager jobManager;

    public void createJob(String message) {
        Map<String, Object> properties = new HashMap<>();
        properties.put("message", message);

        Job job = jobManager.addJob("com/example/jobs/sample", properties);

        if (job != null) {
            System.out.println(" Job successfully posted with ID: " + job.getId());
        } else {
            System.out.println(" Failed to post the job.");
        }
    }
}


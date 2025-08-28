////package com.mysite.core.schedulers;
//
////import org.apache.sling.event.jobs.ScheduledJobInfo;
////import org.apache.sling.jobs.JobManager;
////import org.apache.sling.event.jobs.JobBuilder.ScheduleBuilder;
////import org.osgi.service.component.annotations.Component;
////import org.osgi.service.component.annotations.Reference;
//
////    @Component(immediate=true)
////    public class JobScheduler {
////
////        private static final String TOPIC = "midnight/job/topic";
////
////        @Reference
////        private JobManager jobManager;
////
////        public void startScheduledJob() {
////            Collection<ScheduledJobInfo> myJobs = jobManager.getScheduledJobs(TOPIC, 1, null);
////            if (myJobs.empty()) {
////                // daily invocation not yet scheduled
////                ScheduleBuilder scheduleBuilder = jobManager.createJob(TOPIC).schedule();
////                scheduleBuilder.daily(0,0); // execute daily at midnight
////                if (scheduleBuilder.add() == null) {
////                    // something went wrong here, use scheduleBuilder.add(List<String>) instead to get further information about the error
////                }
////            }
////        }
////    }
//
////import org.apache.sling.event.jobs.Job;
////import org.apache.sling.event.jobs.consumer.JobConsumer;
////import org.osgi.service.component.annotations.Component;
////
////@Component(service = JobConsumer.class,
////        property = JobConsumer.PROPERTY_TOPICS + "=com/mysite/jobs/sendEmail")
////public class EmailJobConsumer implements JobConsumer {
////    @Override
////    public JobResult process(Job job) {
////        // logic to send email
////        return JobConsumer.JobResult.OK;
////    }
////}
//
//
//package com.mysite.core.schedulers;
//
//import org.apache.sling.commons.scheduler.Scheduler;
//import org.osgi.service.component.annotations.Component;
//import org.osgi.service.component.annotations.Activate;
//import org.osgi.service.component.annotations.Deactivate;
//import org.osgi.service.component.annotations.Reference;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//@Component(service = Runnable.class, immediate = true)
//public class JobScheduler implements Runnable {
//
//    private static final Logger log = LoggerFactory.getLogger(JobScheduler.class);
//    private static final String JOB_NAME = "com.mysite.core.schedulers.simpleJob";
//
//    @Reference
//    private Scheduler scheduler;
//
//    @Activate
//    protected void activate() {
//        try {
//            scheduler.addJob(JOB_NAME, this, null, "*/10 * * * * ?", true);
//            log.info(" Job scheduled: {}", JOB_NAME);
//        } catch (Exception e) {
//            log.error(" Failed to scheduler job", e);
//        }
//    }
//
//    @Deactivate
//    protected void deactivate() {
//        scheduler.removeJob(JOB_NAME);
//        log.info(" Job removed: {}", JOB_NAME);
//    }
//
//    @Override
//    public void run() {
//        log.info(" Job executed at {}", System.currentTimeMillis());
//        // You can call a service, update a node, send email
//    }
//
//
//}
//
//
//

//package com.mysite.core.schedulers;
//
//import org.apache.sling.event.jobs.Job;
//import org.apache.sling.event.jobs.consumer.JobConsumer;
//import org.osgi.service.component.annotations.Component;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import java.io.BufferedReader;
//import java.io.InputStreamReader;
//import java.net.HttpURLConnection;
//import java.net.URL;
//
//@Component(
//        immediate = true,
//        service = JobConsumer.class,
//        property = {
//                JobConsumer.PROPERTY_TOPICS + "=dogImageJob"
//        }
//)
//public class DogImageJobConsumer implements JobConsumer {
//
//    private static final Logger log = LoggerFactory.getLogger(DogImageJobConsumer.class);
//
//    @Override
//    public JobResult process(Job job) {
//        String triggeredAt = job.getProperty("triggeredAt", String.class);
//        String requestNote = job.getProperty("requestNote", String.class);
//        String topic = job.getTopic();
//
//        log.info(" Dog Image Job triggered at: {} | Note: {}", triggeredAt, requestNote);
//        log.info(" Job Topic: {}", topic);
//
//        try {
//            URL url = new URL("https://dog.ceo/api/breeds/image/random");
//
//            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//            conn.setRequestMethod("GET");
//            conn.setConnectTimeout(5000);
//            conn.setReadTimeout(5000);
//
//            int statusCode = conn.getResponseCode();
//            log.info(" Dog API Response Code: {}", statusCode);
//
//            if (statusCode == 200) {
//                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
//                StringBuilder jsonResponse = new StringBuilder();
//                String line;
//
//                while ((line = in.readLine()) != null) {
//                    jsonResponse.append(line);
//                }
//
//                in.close();
//                log.info("Dog API Response JSON: {}", jsonResponse.toString());
//
//            } else {
//                log.warn(" Dog API call failed with status: {}", statusCode);
//            }
//
//            conn.disconnect();
//            return JobResult.OK;
//
//        } catch (Exception e) {
//            log.error(" Exception while calling Dog API", e);
//            return JobResult.FAILED;
//        }
//    }
//}


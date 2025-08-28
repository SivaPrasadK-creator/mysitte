package com.mysite.core.schedulers;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.event.jobs.JobManager;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component(
        service = Servlet.class,
        immediate = true,
        property = {
                "sling.servlet.paths=/bin/dogjob/trigger",
                "sling.servlet.methods=GET"
        }
)
public class DogJobServlet extends SlingAllMethodsServlet {

    private static final Logger log = LoggerFactory.getLogger(DogJobServlet.class);

    @Reference
    private JobManager jobManager;

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        // 1. Simulate job producer
        Map<String, Object> payload = new HashMap<>();
        String currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        payload.put("triggeredAt", currentTime);
        payload.put("requestNote", "Triggered from same servlet");

        jobManager.addJob("dogImageJob", payload);
        log.info("Job added with payload: {}", payload);

        // 2. Simulate consumer logic immediately (same class)
        log.info("Simulating consumer logic...");

        String triggeredAt = payload.get("triggeredAt").toString();
//        String note = payload.get("requestNote");

        log.info("Consumed Job - triggeredAt: {}, note: {}", triggeredAt);

        // Respond
        response.setContentType("application/json");
        response.setStatus(200);
        response.getWriter().write("{\"status\":\"Job created and processed successfully\",\"triggeredAt\":\"" +
                triggeredAt + "\",\"note\":\""  + "\"}");
    }
}

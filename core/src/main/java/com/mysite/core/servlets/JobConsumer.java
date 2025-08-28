package com.mysite.core.servlets;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.event.jobs.JobManager;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

    @Component(service = Servlet.class, immediate = true, property = {
            "sling.servlet.paths=/bin/hit/me",
            "sling.servlet.methods=GET"
    })
    public class JobConsumer extends SlingAllMethodsServlet {

        @Reference
        private JobManager jobManager;

        @Override
        protected void doGet( SlingHttpServletRequest request,  SlingHttpServletResponse response) throws ServletException, IOException {
            String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            String msg = "I am your manual sling job";
            Map<String, Object> payload = new HashMap<>();
            payload.put("time", time);
            payload.put("msg", msg);

            jobManager.addJob("myJob", payload);

            response.setContentType("application/json");
            response.setStatus(200);
            response.getWriter().write("we had triggered jobs manually ");
        }
    }



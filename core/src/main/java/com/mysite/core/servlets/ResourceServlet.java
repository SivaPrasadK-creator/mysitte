package com.mysite.core.servlets;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.ModifiableValueMap;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component(service = Servlet.class,
        property = {
                "sling.servlet.resourceTypes=mysite/components/Dell",
                "sling.servlet.methods=POST"
        })
public class ResourceServlet extends SlingAllMethodsServlet {

    @Override
    protected void doPost(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        String first = request.getParameter("tit");

        Resource resource = request.getResource();
        ModifiableValueMap map = resource.adaptTo(ModifiableValueMap.class);

        if (map != null) {
            map.put("tit", first);
            resource.getResourceResolver().commit();
        }

        // Set response
        response.setContentType("application/json");
//        response.setCharacterEncoding("UTF-8");
        response.setStatus(HttpServletResponse.SC_EXPECTATION_FAILED); // Set 200 status

        response.getWriter().write("{\"message\":\"Servlet registered successfully\"}");

    }
}


package com.mysite.core.servlets;


import org.apache.sling.api.servlets.HttpConstants;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.osgi.service.component.annotations.Component;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.IOException;

import static org.apache.sling.api.servlets.ServletResolverConstants.SLING_SERVLET_PATHS;

@Component(
        service = Servlet.class,
        property = {
                SLING_SERVLET_PATHS + "=/bin/siva",
                "sling.servlet.methods=" + HttpConstants.METHOD_GET
        }
)
public class PageServlet extends SlingAllMethodsServlet {

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        String userId = request.getResourceResolver().getUserID();
        String remoteAddr = request.getRemoteAddr();



        if (!"sivaprasad".equals(userId)) {
            response.setStatus(403);
            response.getWriter().write("User not found");
            return;
        }

        response.setContentType("text/plain");
        response.getWriter().write("User Id " + userId + "!\n");
        response.getWriter().write("IP Address: " + remoteAddr + "\n");
    }
}
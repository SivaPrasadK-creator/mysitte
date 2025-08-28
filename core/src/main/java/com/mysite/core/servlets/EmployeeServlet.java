package com.mysite.core.servlets;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.ModifiableValueMap;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;

import javax.servlet.Servlet;
import java.io.IOException;

@Component(
        service = Servlet.class,
        property = {
                "sling.servlet.methods=POST",
                "sling.servlet.resourceTypes=mysite/components/emp"
        }
)
public class EmployeeServlet extends SlingAllMethodsServlet {
    @Override
    protected void doPost(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws IOException {

        String empName = request.getParameter("empName2");
        String empSalary = request.getParameter("empSalary2");
        String empFullname = request.getParameter("empFullname");

        Resource resource = request.getResource();

        if (resource != null) {
            ModifiableValueMap map = resource.adaptTo(ModifiableValueMap.class);
            if (map != null) {
                map.put("empName", empName);
                map.put("empSalary", empSalary);
                map.put("empFullname", empFullname);
                resource.getResourceResolver().commit();
            }
        }

        response.setContentType("text/plain");
        response.getWriter().write(" Data Saved Successfully!");
    }
}

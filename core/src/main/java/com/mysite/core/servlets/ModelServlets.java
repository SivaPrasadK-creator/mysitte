package com.mysite.core.servlets;

import javax.servlet.Servlet;

import com.mysite.core.models.EmployeeModel;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.ModifiableValueMap;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component(service = Servlet.class, property = {
        "sling.servlet.resourceTypes=mysite/components/LogInFunction",
        "sling.servlet.methods=GET",
        "sling.servlet.methods=POST",
        "sling.servlet.methods=PUT",
        "sling.servlet.methods=DELETE"
})


public class ModelServlets extends SlingAllMethodsServlet {
    private static final Logger log= LoggerFactory.getLogger(ModelServlets.class);

    @Override
    public void doPost(SlingHttpServletRequest request,
                          SlingHttpServletResponse response) throws ServletException,
            IOException {
//        EmployeeModel employee = request.getResource().adaptTo(EmployeeModel.class);
//        if (employee != null) {
//            String name = employee.getEmpName();
//            String salary = employee.getEmpSalary();
//
//        }


        String name = request.getParameter("empName2");  //given the data in postman
        String salary = request.getParameter("empSalary2");


        Resource resource = request.getResource();  //getting the data from above path
        ModifiableValueMap map = resource.adaptTo(ModifiableValueMap.class);

        if (map == null) {
            response.setStatus(HttpServletResponse.SC_OK);
            return;
        }

        if (name == null || salary == null) {
            response.setStatus(HttpServletResponse.SC_GATEWAY_TIMEOUT);
            return;
        }

        map.put("empName", name);     //getting the data from jcr (or)  ./
        map.put("empSalary", salary);

        try {
            resource.getResourceResolver().commit();
            response.setStatus(HttpServletResponse.SC_OK);
            response.setContentType("text/html");
            response.getWriter().write("Data saved\n" + map.get("empName") + "\n" + map.get("empSalary"));
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("Error: " + e.getMessage());
        }
    }

    @Override
    protected void doGet(SlingHttpServletRequest request,
                         SlingHttpServletResponse response) throws ServletException, IOException {

        Resource resource = request.getResource();
        ModifiableValueMap map = resource.adaptTo(ModifiableValueMap.class);

        if (map == null) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().write("{\"error\": \"Resource not found or not modifiable\"}");
            return;
        }

        String name = map.get("empName", String.class);
        String salary = map.get("empSalary", String.class);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setStatus(HttpServletResponse.SC_OK);

        response.getWriter().write("{");
        response.getWriter().write("\"empName\": \"" + (name != null ? name : "") + "\", ");
        response.getWriter().write("\"empSalary\": \"" + (salary != null ? salary : "") + "\"");
        response.getWriter().write("}");
    }

    @Override
    protected void doPut(SlingHttpServletRequest request,
                         SlingHttpServletResponse response) throws ServletException, IOException {

        String name = request.getParameter("empName2");
        String salary = request.getParameter("empSalary2");


        Resource resource = request.getResource();
        ModifiableValueMap map = resource.adaptTo(ModifiableValueMap.class);

        if (map == null) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            response.getWriter().write("{\"error\": \"Resource not modifiable\"}");
            return;
        }

        if (name != null) {
            map.put("empName", name);
        }
        if (salary != null) {
            map.put("empSalary", salary);
        }

        try {
            resource.getResourceResolver().commit();
            response.setStatus(HttpServletResponse.SC_OK);
            response.setContentType("application/json");
            response.getWriter().write("{\"message\": \"Data updated successfully\"}");
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doDelete(SlingHttpServletRequest request,
                            SlingHttpServletResponse response) throws ServletException, IOException {

        try {
            ResourceResolver resourceResolver = request.getResourceResolver();

            Resource resource = resourceResolver.getResource(request.getResource().getPath());

            log.info("Resource Obtained: {}",resource);

            // if to check resource empty or not

            ModifiableValueMap map = resource.adaptTo(ModifiableValueMap.class);

            if (map == null) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                response.getWriter().write("{\"error\": \"Resource not modifiable\"}");
                return;
            }

            log.info("printing resource props");

            for (String key: map.keySet()){
                log.info("key: {}, value: {}",key,map.get(key));
            }

            map.remove("empSalary");

            resourceResolver.commit();
            log.info("Commit success");
            response.setStatus(HttpServletResponse.SC_OK);
            response.setContentType("application/json");
            response.getWriter().write("{\"message\": \"Employee data deleted successfully\"}");
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }


}



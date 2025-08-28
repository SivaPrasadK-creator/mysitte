/*
package com.mysite.core.servlets;

import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@Component(
        service = Servlet.class,
        immediate = true,
        property = {
                "sling.servlet.paths=/bin/consume/dogjob",
                "sling.servlet.methods=GET"
        }
)
public class DogImageServlet extends SlingAllMethodsServlet {

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        try {
            // Call Dog API
            URL apiUrl = new URL("https://dog.ceo/api/breeds/image/random");
            HttpURLConnection conn = (HttpURLConnection) apiUrl.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            int statusCode = conn.getResponseCode();

            if (statusCode == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder jsonResponse = new StringBuilder();
                String line;

                while ((line = in.readLine()) != null) {
                    jsonResponse.append(line);
                }

                in.close();

                response.setContentType("application/json");
                response.getWriter().write("{\"message\": \"Dog API job processed successfully.\", \"response\": " + jsonResponse + "}");

            } else {
                response.setStatus(500);
                response.getWriter().write("{\"error\":\"Dog API call failed with status: " + statusCode + "\"}");
            }

            conn.disconnect();

        } catch (Exception e) {
            response.setStatus(500);
            response.getWriter().write("{\"error\":\"Exception while processing dog job.\"}");
        }
    }
}
*/

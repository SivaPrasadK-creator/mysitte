package com.mysite.core.servlets;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.sling.api.resource.*;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.osgi.framework.Constants;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.jcr.Node;
import javax.jcr.RepositoryException;
import javax.jcr.Session;
import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.IOException;
import java.util.Collections;

import static org.apache.sling.api.servlets.ServletResolverConstants.SLING_SERVLET_PATHS;

@Component(
        service = Servlet.class,
        property = {
                Constants.SERVICE_DESCRIPTION + "=Create Node using System User",
                SLING_SERVLET_PATHS + "=/bin/secureSaveStock",
                "sling.servlet.methods=GET",
                "sling.servlet.methods=POST"
        }
)
public class SecureStockSaveServlet extends SlingAllMethodsServlet {

    private static final Logger LOG = LoggerFactory.getLogger(SecureStockSaveServlet.class);

    private static final String SERVICE_USER = "mysite-system-user";
    private static final String BASE_PATH = "/content/mysite";

    @Reference
    private ResourceResolverFactory resolverFactory;

    //  Simple GET method to read and return stock data
    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        LOG.info("Received GET request to /bin/secureSaveStock");

        String symbol = request.getParameter("symbol");

        if (symbol == null || symbol.isEmpty()) {
            LOG.warn("Missing 'symbol' parameter in GET request");
            response.setStatus(400);
            response.getWriter().write("{\"error\":\"Missing 'symbol' parameter\"}");
            return;
        }

        try (ResourceResolver resolver = resolverFactory.getServiceResourceResolver(
                Collections.singletonMap(ResourceResolverFactory.SUBSERVICE, SERVICE_USER))) {

            String stockPath = BASE_PATH + "/" + symbol.toLowerCase();
            Resource stockResource = resolver.getResource(stockPath);

            if (stockResource != null) {
                ValueMap map = stockResource.adaptTo(ValueMap.class);
                String json = new ObjectMapper().writeValueAsString(map);

                LOG.info("Returning stock data for '{}'", symbol);
                response.setContentType("application/json");
                response.getWriter().write(json);
            } else {
                LOG.warn("No node found for symbol '{}'", symbol);
                response.setStatus(404);
                response.getWriter().write("{\"error\":\"Stock not found\"}");
            }

        } catch (LoginException e) {
            LOG.error("LoginException during GET: {}", e.getMessage(), e);
            response.setStatus(500);
            response.getWriter().write("{\"error\":\"System user login failed\"}");
        } catch (Exception e) {
            LOG.error("Error during GET: {}", e.getMessage(), e);
            response.setStatus(500);
            response.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    //  Existing POST method (unchanged)
    @Override
    protected void doPost(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        LOG.info("Received POST request to /bin/secureSaveStock");

        try (ResourceResolver resolver = resolverFactory.getServiceResourceResolver(
                Collections.singletonMap(ResourceResolverFactory.SUBSERVICE, SERVICE_USER))) {

            ObjectMapper mapper = new ObjectMapper();
            JsonNode stockNode = mapper.readTree(request.getReader());

            String symbol = stockNode.path("symbol").asText(null);
            String date = stockNode.path("date").asText(null);

            if (symbol == null || date == null) {
                response.setStatus(400);
                response.getWriter().write("{\"error\":\"Missing 'symbol' or 'date' in request\"}");
                return;
            }

            LOG.info("Parsed stock data: symbol='{}', date='{}'", symbol, date);

            Resource parent = resolver.getResource(BASE_PATH);
            if (parent == null) {
                LOG.warn("Base path '{}' does not exist. Creating it...", BASE_PATH);

                Session session = resolver.adaptTo(Session.class);
                if (session != null) {
                    Node rootNode = session.getRootNode();
                    Node contentNode = rootNode.hasNode("content") ? rootNode.getNode("content") : rootNode.addNode("content");
                    contentNode.addNode("mysite");
                    session.save();
                    LOG.info("Created missing base path: {}", BASE_PATH);
                } else {
                    throw new RepositoryException("Session adaptation failed");
                }
            }

            String stockPath = BASE_PATH + "/" + symbol.toLowerCase();
            Resource stockResource = resolver.getResource(stockPath);

            if (stockResource == null) {
                LOG.info("Creating new node for '{}'", symbol);
                parent = resolver.getResource(BASE_PATH);
                stockResource = resolver.create(parent, symbol.toLowerCase(), null);
            } else {
                LOG.info("Updating existing node at '{}'", stockPath);
            }

            ModifiableValueMap props = stockResource.adaptTo(ModifiableValueMap.class);
            if (props != null) {
                props.put("symbol", symbol);
                props.put("date", date);
                props.put("createdBy", "system-user");

                resolver.commit();
                LOG.info("Saved stock data for '{}'", symbol);
            } else {
                LOG.warn("Could not update properties at '{}'", stockPath);
                response.setStatus(500);
                response.getWriter().write("{\"error\":\"Could not write properties\"}");
                return;
            }

            response.setContentType("application/json");
            response.getWriter().write("{\"status\":\"success\"}");

        } catch (LoginException e) {
            LOG.error("LoginException (System user issue): {}", e.getMessage(), e);
            response.setStatus(500);
            response.getWriter().write("{\"error\":\"System user login failed\"}");
        } catch (Exception e) {
            LOG.error("Exception occurred: {}", e.getMessage(), e);
            response.setStatus(500);
            response.getWriter().write("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}

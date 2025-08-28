package com.mysite.core.servlets;

import com.day.cq.tagging.Tag;
import com.day.cq.tagging.TagManager;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.commons.json.JSONArray;
import org.apache.sling.commons.json.JSONException;
import org.apache.sling.commons.json.JSONObject;
import org.osgi.service.component.annotations.Component;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.IOException;
import java.util.Iterator;

@Component(service = Servlet.class,
        property = {
                "sling.servlet.methods=GET",
                "sling.servlet.resourcetypes=/apps/mysite/components/Tags"
        })
public class TagServlet extends SlingAllMethodsServlet {

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        try {
            ResourceResolver resourceResolver = request.getResourceResolver();
            TagManager tagManager = resourceResolver.adaptTo(TagManager.class);


            Tag[] namespaces = tagManager.getNamespaces();
            JSONArray tagArray = new JSONArray();

            for (Tag tag : namespaces) {
                tagArray.put(buildJson(tag));
            }

            response.getWriter().write(tagArray.toString());

        } catch (Exception e) {
            response.setStatus(500);
            response.getWriter().write("Error: " + e.getMessage());
        }
    }

    private JSONObject buildJson(Tag tag) throws JSONException {
        JSONObject obj = new JSONObject();
        obj.put("name", tag.getName());
        obj.put("title", tag.getTitle());

        Iterator<Tag> children = tag.listChildren();

        JSONArray childrenArray = new JSONArray();
        while (children.hasNext()){
            Tag child = children.next();
            childrenArray.put(buildJson(child));
        }
        obj.put("children", childrenArray);


        return obj;
    }
}

package com.mysite.core.servlets;
import com.day.cq.replication.ReplicationActionType;
import com.day.cq.replication.ReplicationException;
import com.day.cq.replication.ReplicationOptions;
import com.day.cq.replication.Replicator;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.LoginException;

import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceResolverFactory;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.jcr.Session;
import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.IOException;
import java.util.Collections;

@Component(
        service = Servlet.class,
        property = {
                "sling.servlet.paths=/bin/replicatePage",
                "sling.servlet.methods=POST"
        }
)
public class PublishThePageServlet extends SlingAllMethodsServlet {

    private static final Logger log = LoggerFactory.getLogger(PublishThePageServlet.class);
    @Reference
    ResourceResolverFactory resourceResolverFactory;

    @Reference
    Replicator replicator;
    @Override
    protected void doPost(SlingHttpServletRequest request,SlingHttpServletResponse response) throws ServletException, IOException {
        String path=request.getParameter("path");

        try(ResourceResolver resolver=resourceResolverFactory.getServiceResourceResolver(Collections.singletonMap(ResourceResolverFactory.SUBSERVICE,"mysite-datawrite"))) {

            log.info("the res {}",resolver.getPropertyMap());
            log.info("the resolver {}",resolver);

            ReplicationOptions options = new ReplicationOptions();
            options.setSuppressStatusUpdate(false); // ensure cq:lastReplicated gets updated
            options.setSynchronous(true);
            // Resource resource=resolver.getResource(path);

            replicator.replicate(resolver.adaptTo(Session.class), ReplicationActionType.ACTIVATE,path,options);
            log.info("the resolver {}",replicator);
            response.getWriter().write("Page Replicated: " + path);

        } catch (LoginException | ReplicationException e) {
            log.info("the error is {}",e.getMessage());
        }

    }

}
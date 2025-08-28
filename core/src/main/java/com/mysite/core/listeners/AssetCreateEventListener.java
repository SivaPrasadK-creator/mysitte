package com.mysite.core.listeners;

import com.day.cq.workflow.WorkflowService;
import com.day.cq.workflow.WorkflowSession;
import com.day.cq.workflow.exec.WorkflowData;
import com.day.cq.workflow.model.WorkflowModel;
import org.apache.sling.api.resource.*;
import org.apache.sling.api.resource.observation.ResourceChange;
import org.apache.sling.api.resource.observation.ResourceChangeListener;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.jcr.Session;
import java.util.*;

@Component(
        service = ResourceChangeListener.class,
        immediate = true,
        property = {
                ResourceChangeListener.PATHS + "=/content/dam/mysite",
                ResourceChangeListener.CHANGES + "=ADDED"
        }
)
public class AssetCreateEventListener implements ResourceChangeListener {

    private static final Logger log = LoggerFactory.getLogger(AssetCreateEventListener.class);

    @Reference
    private ResourceResolverFactory resolverFactory;

    @Reference
    private WorkflowService workflowService;

    @Override
    public void onChange(List<ResourceChange> changes) {
        log.info("AssetCreateEventListener triggered with {} changes", changes.size());

        for (ResourceChange change : changes) {
            String changedPath = change.getPath();
            log.info("Detected resource addition at: {}", changedPath);

            Map<String, Object> authMap = new HashMap<>();
            authMap.put(ResourceResolverFactory.SUBSERVICE, "mysite-datawrite");

            // Catch resolver-specific exceptions separately for clearer logging
            try (ResourceResolver resolver = resolverFactory.getServiceResourceResolver(authMap)) {

                log.info("Successfully obtained ServiceResourceResolver");

                Session session = resolver.adaptTo(Session.class);
                if (session == null) {
                    log.error("Session is null. Unable to adapt resolver to JCR session.");
                    return;
                }

                WorkflowSession workflowSession = workflowService.getWorkflowSession(session);
                WorkflowModel workflowModel = workflowSession.getModel("/var/workflow/models/huwehfuwrbfuiwfe");

                WorkflowData workflowData = workflowSession.newWorkflowData("JCR_PATH", changedPath);
                workflowSession.startWorkflow(workflowModel, workflowData);

                log.info("Workflow started for asset at: {}", changedPath);

                Resource parent = resolver.getResource(changedPath);
                if (parent != null && parent.isResourceType("dam:Asset")) {
                    Resource contentNode = parent.getChild("jcr:content");
                    if (contentNode != null) {
                        ModifiableValueMap properties = contentNode.adaptTo(ModifiableValueMap.class);
                        properties.put("customNodeCreated", true);
                        log.info("Set property 'customNodeCreated' at {}", contentNode.getPath());

                        Resource newNode = resolver.create(contentNode, "myCustomNode", Collections.singletonMap("jcr:primaryType", "nt:unstructured"));
                        log.info("Custom node created at: {}", newNode.getPath());

                        resolver.commit();
                        log.info("Changes committed to repository.");
                    } else {
                        log.warn("jcr:content node not found under asset: {}", changedPath);
                    }
                } else {
                    log.warn("Not a dam:Asset or resource not found at path: {}", changedPath);
                }

            } catch (LoginException le) {
                log.error("LoginException while getting ServiceResourceResolver. Check subservice mapping: {}", le.getMessage(), le);
            } catch (Exception e) {
                log.error("General exception while processing resource change: {}", e.getMessage(), e);
            }
        }
    }
}



/*

package com.mysite.core.listeners;

import com.day.cq.workflow.WorkflowService;
import com.day.cq.workflow.WorkflowSession;
import com.day.cq.workflow.exec.WorkflowData;
import com.day.cq.workflow.model.WorkflowModel;
import org.apache.sling.api.resource.*;
import org.apache.sling.api.resource.observation.ResourceChange;
import org.apache.sling.api.resource.observation.ResourceChangeListener;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.jcr.Session;
import java.util.*;

@Component(
        service = ResourceChangeListener.class,
        immediate = true,
        property = {
                ResourceChangeListener.PATHS + "=/content/dam/mysite",
                ResourceChangeListener.CHANGES + "=ADDED"
        }
)
public class AssetCreateEventListener implements ResourceChangeListener {

    private static final Logger log = LoggerFactory.getLogger(AssetCreateEventListener.class);

    @Reference
    private ResourceResolverFactory resolverFactory;

    @Reference
    private WorkflowService workflowService;

    @Override
    public void onChange(List<ResourceChange> changes) {
        log.info("AssetCreateEventListener triggered with {} changes", changes.size());

        for (ResourceChange change : changes) {
            String changedPath = change.getPath();
            log.info("Detected resource addition at: {}", changedPath);

            Map<String, Object> authMap = new HashMap<>();
            authMap.put(ResourceResolverFactory.SUBSERVICE, "mysite-datawrite");

            try (ResourceResolver resolver = resolverFactory.getServiceResourceResolver(authMap)) {

                log.info("Successfully obtained ServiceResourceResolver");

                Session session = resolver.adaptTo(Session.class);
                if (session == null) {
                    log.error("Session is null. Unable to adapt resolver to JCR session.");
                    return;
                }

                // Start workflow first (optional: you can also move this after custom logic)
                WorkflowSession workflowSession = workflowService.getWorkflowSession(session);
                WorkflowModel workflowModel = workflowSession.getModel("/var/workflow/models/huwehfuwrbfuiwfe");

                WorkflowData workflowData = workflowSession.newWorkflowData("JCR_PATH", changedPath);
                workflowSession.startWorkflow(workflowModel, workflowData);

                log.info("Workflow started for asset at: {}", changedPath);

                Resource parent = resolver.getResource(changedPath);
                if (parent != null && parent.isResourceType("dam:Asset")) {
                    Resource contentNode = parent.getChild("jcr:content");
                    if (contentNode != null) {
                        ModifiableValueMap properties = contentNode.adaptTo(ModifiableValueMap.class);

                        // TRY TO SKIP DAM RENDITIONS
                        properties.put("dam:skipDamUpdate", true);
                        log.info("Set 'dam:skipDamUpdate=true' at {}", contentNode.getPath());

                        // Create a custom node
                        properties.put("customNodeCreated", true);
                        Resource newNode = resolver.create(contentNode, "myCustomNode", Collections.singletonMap("jcr:primaryType", "nt:unstructured"));
                        log.info("Custom node created at: {}", newNode.getPath());

                        resolver.commit();
                        log.info("Changes committed to repository.");
                    } else {
                        log.warn("jcr:content node not found under asset: {}", changedPath);
                    }
                } else {
                    log.warn("Not a dam:Asset or resource not found at path: {}", changedPath);
                }

            } catch (LoginException le) {
                log.error("LoginException while getting ServiceResourceResolver. Check subservice mapping: {}", le.getMessage(), le);
            } catch (Exception e) {
                log.error("General exception while processing resource change: {}", e.getMessage(), e);
            }
        }
    }
}

*/


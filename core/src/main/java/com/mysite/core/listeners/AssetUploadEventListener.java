package com.mysite.core.listeners;

import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceResolverFactory;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.jcr.*;
import javax.jcr.observation.Event;
import javax.jcr.observation.EventIterator;
import javax.jcr.observation.EventListener;
import javax.jcr.observation.ObservationManager;
import java.util.HashMap;
import java.util.Map;

@Component(immediate = true, service = EventListener.class)
public class AssetUploadEventListener implements EventListener {

    private final Logger log = LoggerFactory.getLogger(getClass().getSimpleName());

    @Reference
    private ResourceResolverFactory resolverFactory;

    private Session session;

    @Activate
    public void activate() {
        log.info("Activating {}", getClass().getSimpleName());

        try {
            Map<String, Object> authMap = new HashMap<>();
            authMap.put(ResourceResolverFactory.SUBSERVICE, "mysite-dataread");

            ResourceResolver resolver = resolverFactory.getServiceResourceResolver(authMap);
            session = resolver.adaptTo(Session.class);

            if (session != null) {
                ObservationManager observationManager = session.getWorkspace().getObservationManager();

                observationManager.addEventListener(
                        this,
                        Event.NODE_ADDED, // Listen for new nodes
                        "/content/dam",   // Path to observe
                        true,             // Recursive
                        null,             // UUIDs (all)
                        null,             // Node types (all)
                        false             // local events
                );

                log.info("{} registered for NODE_ADDED events at /content/dam", getClass().getSimpleName());
            } else {
                log.warn("Session is null. Listener not registered.");
            }

        } catch (Exception e) {
            log.error("Error during {} activation: {}", getClass().getSimpleName(), e.getMessage(), e);
        }
    }

    @Deactivate
    public void deactivate() {
        log.info("Deactivating {}", getClass().getSimpleName());
        if (session != null) {
            session.logout();
        }
    }

    @Override
    public void onEvent(EventIterator events) {
        while (events.hasNext()) {
            try {
                Event event = events.nextEvent();
                String path = event.getPath();
                log.info("{} detected node added at: {}", getClass().getSimpleName(), path);
            } catch (RepositoryException e) {
                log.error("Error handling event in {}: {}", getClass().getSimpleName(), e.getMessage(), e);
            }
        }
    }
}

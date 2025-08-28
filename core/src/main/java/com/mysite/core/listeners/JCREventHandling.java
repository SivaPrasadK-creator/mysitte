package com.mysite.core.listeners;

import org.apache.sling.jcr.api.SlingRepository;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.component.annotations.Activate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.jcr.Session;
import javax.jcr.observation.Event;
import javax.jcr.observation.EventIterator;
import javax.jcr.observation.EventListener;

@Component(
        immediate = true,
        service = EventListener.class
)
public class JCREventHandling implements EventListener {

    private static final Logger log = LoggerFactory.getLogger(JCREventHandling.class);

    private Session session;

    @Reference
    private SlingRepository slingRepository;


    @Activate
    public void activate() throws Exception {
        // Login using system user (ensure mapping in /system/console/configMgr)
        log.info("JCR Event Listener registered  /content/mysite/us/en");

        session = slingRepository.loginService("mysite-datawrite", null);

        // Register event listener
        session.getWorkspace().getObservationManager().addEventListener(
                this,                            // Event handler
                Event.NODE_ADDED | Event.PROPERTY_ADDED,  // Event types to listen for
                "/content/mysite/us/en",      // Path to monitor
                true,                           // Is deep?
                null,                           // UUIDs filter
                null,                           // NodeTypes filter
                false                           // NoLocal (false means include local session changes)
        );

        log.info("JCR Event Listener registered under /content/mysite/us/en");
    }

    @Override
    public void onEvent(EventIterator eventIterator) {
        log.debug("i am siva");
        try {
            while (eventIterator.hasNext()) {
                Event event = eventIterator.nextEvent();

                log.info("\n Event Type: {}, \n Path: {}, \n Node ID: {}",
                        event.getType(),
                        event.getPath(),
                        event.getIdentifier());
            }
        } catch (Exception e) {
            log.error(" Error while processing JCR events: {}", e.getMessage());
        }
    }
}


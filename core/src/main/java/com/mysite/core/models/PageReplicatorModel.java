/*
package com.mysite.core.models;

import com.day.cq.replication.*;
import com.day.cq.wcm.api.Page;
import com.day.cq.wcm.api.PageManager;
import org.apache.sling.api.resource.*;
import org.apache.sling.models.annotations.*;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.jcr.Session;
import java.util.Iterator;
import java.util.Map;

@Model(adaptables = Resource.class)
public class PageReplicatorModel {

    private static final Logger log = LoggerFactory.getLogger(PageReplicatorModel.class);

    @Inject
    private Replicator replicator;

    @Inject
    private ResourceResolverFactory resolverFactory;

    @Inject
    @ValueMapValue
    private String parentPage;

    @PostConstruct
    protected void init() {
        if (parentPage == null || parentPage.isEmpty()) {
            log.warn("No parentPage path configured.");
            return;
        }

        try (ResourceResolver resolver = resolverFactory.getServiceResourceResolver(
                Map.of(ResourceResolverFactory.SUBSERVICE, "mysite-datawrite"))) {

            replicatePageAndChildren(resolver, parentPage);
            log.info("Replication triggered successfully for: {}", parentPage);

        } catch (Exception e) {
            log.error("Error replicating page: {}", parentPage, e);
        }
    }

    private void replicatePageAndChildren(ResourceResolver resolver, String path) throws ReplicationException {
        Session session = resolver.adaptTo(Session.class);
        PageManager pageManager = resolver.adaptTo(PageManager.class);
        Page page = pageManager.getPage(path);

        if (page != null) {
            replicateRecursive(page, session);
        } else {
            log.warn("Page not found at: {}", path);
        }
    }

    private void replicateRecursive(Page page, Session session) throws ReplicationException {
        String path = page.getPath();
        log.info("Replicating page: {}", path);
        replicator.replicate(session, ReplicationActionType.ACTIVATE, path);

        Iterator<Page> children = page.listChildren();
        while (children.hasNext()) {
            replicateRecursive(children.next(), session);
        }
    }
}
*/

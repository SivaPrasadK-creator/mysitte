package com.mysite.core.models;


import com.adobe.cq.dam.cfm.ContentFragment;
import com.adobe.cq.dam.cfm.ContentElement;
import com.day.cq.search.PredicateGroup;
import com.day.cq.search.Query;
import com.day.cq.search.QueryBuilder;
import com.day.cq.search.result.Hit;
import com.day.cq.search.result.SearchResult;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.Self;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.jcr.Session;
import java.util.*;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class DynamicCFModel {

    private static final Logger log = LoggerFactory.getLogger(DynamicCFModel.class);

    @Self
    private Resource currentResource;

    @Inject
    private QueryBuilder queryBuilder;

    @ValueMapValue
    private String cfpath;

    private final List<Map<String, String>> products = new ArrayList<>();

    @PostConstruct
    protected void init() {
        log.info("DynamicCFModel initialized with cfpath: {}", cfpath);

        if (cfpath == null || cfpath.isEmpty()) {
            log.warn("No cfpath provided. Skipping CF processing.");
            return;
        }

        ResourceResolver resolver = currentResource.getResourceResolver();
        Session session = resolver.adaptTo(Session.class);

        if (session == null) {
            log.error("Session is null. Cannot perform query.");
            return;
        }

        Map<String, String> queryMap = new HashMap<>();
        queryMap.put("path", "/content/dam");
        queryMap.put("type", "dam:Asset");
        queryMap.put("property", "jcr:content/data/cq:model");
        queryMap.put("property.value", cfpath);
        queryMap.put("p.limit", "-1");

        try {
            Query query = queryBuilder.createQuery(PredicateGroup.create(queryMap), session);
            SearchResult result = query.getResult();
            log.info("Found {} results for content fragments.", result.getTotalMatches());

            for (Hit hit : result.getHits()) {
                try {
                    Resource assetRes = hit.getResource();
                    ContentFragment cf = assetRes.adaptTo(ContentFragment.class);

                    if (cf != null) {
                        Map<String, String> product = new LinkedHashMap<>();
                        Iterator<ContentElement> elements = cf.getElements();

                        while (elements.hasNext()) {
                            ContentElement element = elements.next();
                            String name     = element.getName();
                            String value = element.getContent();
                            log.info("Element name: {}, value: {}", name, value);


                            if ((value.endsWith(".jpg") || value.endsWith(".jpeg") ||
                                    value.endsWith(".png") || value.endsWith(".gif") ||
                                    value.endsWith(".webp"))) {


                                product.put("image", value);
                            } else {

                                product.put(name, value);
                            }
                        }

                        products.add(product);
                    }

                } catch (Exception e) {
                    log.error("Error processing CF hit: {}", e.getMessage(), e);
                }
            }
        } catch (Exception e) {
            log.error("Error executing query: {}", e.getMessage(), e);
        }
    }


    public List<Map<String, String>> getProducts() {
        return products;
    }
}

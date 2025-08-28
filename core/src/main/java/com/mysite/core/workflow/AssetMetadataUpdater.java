package com.mysite.core.workflow;

import com.adobe.granite.workflow.WorkflowException;
import com.adobe.granite.workflow.WorkflowSession;
import com.adobe.granite.workflow.exec.WorkItem;
import com.adobe.granite.workflow.exec.WorkflowProcess;
import com.adobe.granite.workflow.metadata.MetaDataMap;

import com.mysite.core.models.StaticUserModel;
import org.apache.sling.api.resource.*;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import java.util.HashMap;
import java.util.Map;
//
//@Component(service = WorkflowProcess.class, property = {
//        "process.label=Update"
//})
//public class AssetMetadataUpdater implements WorkflowProcess {
//
//    private static final Logger log = LoggerFactory.getLogger(AssetMetadataUpdater.class);
//
//    @Reference
//    private ResourceResolverFactory resolverFactory;
//
//    @Override
//    public void execute(WorkItem item, WorkflowSession session, MetaDataMap args) throws WorkflowException {
//
//        String payloadPath = item.getWorkflowData().getPayload().toString();
//        log.info("Original payload path: {}", payloadPath);
//
//
//        if (payloadPath.contains("/jcr:content")) {
//            payloadPath = payloadPath.substring(0, payloadPath.indexOf("/jcr:content"));
//        }
//
//        log.info("Sanitized payload path: {}", payloadPath);
//
//        try (ResourceResolver resolver = session.adaptTo(ResourceResolver.class)) {
//
//            if (resolver == null) {
//                log.error("Failed to adapt WorkflowSession to ResourceResolver");
//                return;
//            }
//
//            Resource resource = resolver.getResource(payloadPath);
//
//            if (resource != null) {
//                Resource metadataResource = resource.getChild("jcr:content/metadata");
//
//                if (metadataResource != null) {
//                    ModifiableValueMap metadata = metadataResource.adaptTo(ModifiableValueMap.class);
//
//                    if (metadata != null) {
//                        metadata.put("dc:title", "Auto-Updated Title");
//                        metadata.put("customTag", "Uploaded");
//                        metadata.put("updatedBy", "workflow");
//
//                        resolver.commit();
//                        log.info("Metadata successfully updated for asset: {}", payloadPath);
//                    } else {
//                        log.warn("ModifiableValueMap is null for metadata of asset: {}", payloadPath);
//                    }
//                } else {
//                    log.warn("Metadata node not found under jcr:content for asset: {}", payloadPath);
//                }
//            } else {
//                log.warn("Asset resource not found at path: {}", payloadPath);
//            }
//
//        } catch (PersistenceException e) {
//            log.error("Failed to commit metadata changes: {}", e.getMessage(), e);
//        } catch (Exception e) {
//            log.error("Unexpected error during metadata update: {}", e.getMessage(), e);
//        }
//    }
//}

/*

  @Component(service = WorkflowProcess.class, property = {
        "process.label=Dynamic"
})
public class AssetMetadataUpdater implements WorkflowProcess {

    private static final Logger log = LoggerFactory.getLogger(AssetMetadataUpdater.class);

    @Reference
    private ResourceResolverFactory resolverFactory;

    @Override
    public void execute(WorkItem item, WorkflowSession session, MetaDataMap args) throws WorkflowException {

        String payloadPath = item.getWorkflowData().getPayload().toString();
        log.info("Original payload path: {}", payloadPath);

        // Replace with your authored component path
        String componentPath = "/content/mysite/us/en/hiii/jcr:content/root/container/container/workflowtext";

        try {
            Map<String, Object> authMap = new HashMap<>();
            authMap.put(ResourceResolverFactory.SUBSERVICE, "mysite-datawrite");

            try (ResourceResolver resolver = resolverFactory.getServiceResourceResolver(authMap)) {

                // Get the component resource
                Resource compRes = resolver.getResource(componentPath);
                String firstname = "Unknown";

                if (compRes != null) {
                    ValueMap vm = compRes.adaptTo(ValueMap.class);
                    firstname = vm.get("firstname", "Unknown");
                    log.info("Fetched firstname from authored component: {}", firstname);
                } else {
                    log.warn("Component not found at path: {}", componentPath);
                }

                // Now update metadata in the asset
                Resource assetRes = resolver.getResource(payloadPath);
                if (assetRes != null) {
                    Resource metadataRes = assetRes.getChild("jcr:content/metadata");
                    if (metadataRes != null) {
                        ModifiableValueMap meta = metadataRes.adaptTo(ModifiableValueMap.class);
                        if (meta != null) {
                            meta.put("dc:title", firstname);
                            resolver.commit();
                            log.info(" Metadata updated successfully with firstname: {}", firstname);

                            // Re-fetch and log updated metadata
                            metadataRes = resolver.getResource(metadataRes.getPath());
                            ValueMap updatedMeta = metadataRes.adaptTo(ValueMap.class);
                            if (updatedMeta != null) {
                                String savedTitle = updatedMeta.get("dc:title", "Not Found");
                                log.info("  Confirmed: dc:title saved in metadata is: {}", savedTitle);

                                // Optional: log all metadata properties
                                log.info("  Listing all metadata properties:");
                                for (Map.Entry<String, Object> entry : updatedMeta.entrySet()) {
                                    log.info("{} = {}", entry.getKey(), entry.getValue());
                                }
                            }

                        } else {
                            log.warn("ModifiableValueMap is null for metadata.");
                        }
                    } else {
                        log.warn("Metadata node not found at: {}/jcr:content/metadata", payloadPath);
                    }
                } else {
                    log.warn("Asset not found at path: {}", payloadPath);
                }

            }

        } catch (Exception e) {
            log.error("Exception during workflow execution: {}", e.getMessage(), e);
        }
    }
}
*/




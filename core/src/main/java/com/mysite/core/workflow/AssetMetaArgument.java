package com.mysite.core.workflow;

import com.adobe.granite.workflow.WorkflowException;
import com.adobe.granite.workflow.WorkflowSession;
import com.adobe.granite.workflow.exec.WorkItem;
import com.adobe.granite.workflow.exec.WorkflowProcess;
import com.adobe.granite.workflow.metadata.MetaDataMap;
import org.apache.sling.api.resource.ModifiableValueMap;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceResolverFactory;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

@Component(service = WorkflowProcess.class, property = {
        "process.label=Dynamic Metadata Updater"
})
public class AssetMetaArgument implements WorkflowProcess {

    private static final Logger log = LoggerFactory.getLogger(AssetMetaArgument.class);

    @Reference
    private ResourceResolverFactory resolverFactory;

    @Override
    public void execute(WorkItem item, WorkflowSession session, MetaDataMap args) throws WorkflowException {

        String payloadPath = item.getWorkflowData().getPayload().toString();
        log.info("Original payload path: {}", payloadPath);

        // Remove /jcr:content if included in path
        if (payloadPath.contains("/jcr:content")) {
            payloadPath = payloadPath.substring(0, payloadPath.indexOf("/jcr:content"));
        }

        // Extract process arguments
        Map<String, String> arguments = new HashMap<>();
        String processArgs = args.get("PROCESS_ARGS", String.class);

        if (processArgs != null) {
            String[] argPairs = processArgs.split(",");
            for (String pair : argPairs) {
                String[] entry = pair.split("=");
                if (entry.length == 2) {
                    String key = entry[0].trim();
                    String value = entry[1].trim();
                    arguments.put(key, value);
                    log.info("Parsed argument - Key: {}, Value: {}", key, value);
                }
            }
        }

        // Update metadata
        try {
            Map<String, Object> authMap = new HashMap<>();
            authMap.put(ResourceResolverFactory.SUBSERVICE, "mysite-datawrite");

            try (ResourceResolver resolver = resolverFactory.getServiceResourceResolver(authMap)) {

                Resource assetRes = resolver.getResource(payloadPath);
                if (assetRes != null) {
                    Resource metadataRes = assetRes.getChild("jcr:content/metadata");
                    if (metadataRes != null) {
                        ModifiableValueMap meta = metadataRes.adaptTo(ModifiableValueMap.class);
                        if (meta != null) {
                            for (Map.Entry<String, String> entry : arguments.entrySet()) {
                                meta.put(entry.getKey(), entry.getValue());
                                log.info("Updated metadata: {} = {}", entry.getKey(), entry.getValue());
                            }
                            meta.put("customArgUpdated", true); // Optional flag
                            resolver.commit();
                            log.info("Metadata updated successfully for: {}", payloadPath);
                        } else {
                            log.warn("ModifiableValueMap is null for metadata.");
                        }
                    } else {
                        log.warn("Metadata node not found under jcr:content for asset: {}", payloadPath);
                    }
                } else {
                    log.warn("Asset not found at path: {}", payloadPath);
                }
            }

        } catch (Exception e) {
            log.error("Exception while updating asset metadata: {}", e.getMessage(), e);
        }
    }
}

package com.mysite.core.workflow;

import com.adobe.granite.workflow.WorkflowException;
import com.adobe.granite.workflow.WorkflowSession;
import com.adobe.granite.workflow.exec.WorkItem;
import com.adobe.granite.workflow.exec.WorkflowProcess;
import com.adobe.granite.workflow.metadata.MetaDataMap;

import org.apache.sling.api.resource.ResourceResolverFactory;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(
        service = WorkflowProcess.class,
        property = {
                "process.label=My Custom Workflow Step",
                "workflow.step.name=Example Custom Step",
                "workflow.step.description=Logs payload and configured properties",
                "workflow.step.version=1.0.0",
                "workflow.step.author=Siva",
                "workflow.step.active=true"
        }
)
public class WorkFlowModel1 implements WorkflowProcess {
    private static final Logger log = LoggerFactory.getLogger(WorkFlowModel.class);

    @Reference
    private ResourceResolverFactory resolverFactory;

    @Override
    public void execute(WorkItem item, WorkflowSession session, MetaDataMap args) throws WorkflowException {
        String payloadPath = item.getWorkflowData().getPayload().toString();
        log.info(" Payload path: {}", payloadPath);

        // Reading custom properties from workflow step configuration
        String stepName = args.get("workflow.step.name", "Not Provided");
        String description = args.get("workflow.step.description", "Not Provided");
        String version = args.get("workflow.step.version", "Not Provided");
        String author = args.get("workflow.step.author", "Not Provided");
        boolean active = args.get("workflow.step.active", false);

        // Logging all custom properties
        log.info("⚙ Step Name: {}", stepName);
        log.info(" Description: {}", description);
        log.info(" Version: {}", version);
        log.info(" Author: {}", author);
        log.info(" Active: {}", active);
    }
}


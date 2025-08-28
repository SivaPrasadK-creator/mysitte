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

    @Component(service = WorkflowProcess.class,
            property = {"process.label=My Custom Workflow Step",

    }
        )
    public class WorkFlowModel implements WorkflowProcess {

        private static final Logger log = LoggerFactory.getLogger(WorkFlowModel.class);

        @Reference
        private ResourceResolverFactory resolverFactory;

        @Override
        public void execute(WorkItem item, WorkflowSession session, MetaDataMap args) throws WorkflowException {

                String payloadPath = item.getWorkflowData().getPayload().toString();
                log.info("My custom step for payload: {}", payloadPath);

        }
    }



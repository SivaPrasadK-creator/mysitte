package com.mysite.core.models;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ValueMap;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;

import org.apache.sling.models.annotations.injectorspecific.ChildResource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Model(
        adaptables = Resource.class,
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class OrganizationModel {

    private static final Logger LOG = LoggerFactory.getLogger(OrganizationModel.class);

    // Inject outer multifield "multifield"
    @ChildResource(name = "organization")
    private Resource teams;

    public List<Map<String, Object>> getUserTeams() {
        List<Map<String, Object>> teamList = new ArrayList<>();
        LOG.info("the list data is {}", teams);//organization

        if (teams != null) {
            for (Resource teamRes : teams.getChildren()) {
                LOG.info("the childs are {}", teamRes);//items node of the organization
                ValueMap vm = teamRes.getValueMap();

                List<Map<String, String>> employeeList = new ArrayList<>();
                if (teamRes.hasChildren()) {
                    for (Resource subchild : teamRes.getChildren()) {
                        LOG.info("this sub loop"); //details node
                        if (subchild.hasChildren()) {
                            for (Resource child : subchild.getChildren()) {

                                ValueMap vm1 = child.getValueMap();

                                Map<String, String> empMap = Map.of(
                                        "employeename", vm1.get("employeename", ""),
                                        "employeerole", vm1.get("employeerole", ""),
                                        "workmode", vm1.get("workmode", "")
                                );
                                employeeList.add(empMap);
                                LOG.info("this sub vm{}", vm1);

                                LOG.info("the name of the department {}", vm1.get("employeename", String.class));
                                LOG.info("the roles of the employee {}", vm1.get("employeerole", String.class));

                                LOG.info("the name of the work mode {}", vm1.get("workmode", String.class));
                            }

                        }
                    }
                    Map<String, Object> teamMap = Map.of(
                            "teamname", vm.get("teamname"),
                            "employees", employeeList
                    );

                    teamList.add(teamMap);

                    LOG.info("the entire list is {}",teamList);

                }

            }
        }
        else{
            LOG.info("the multifeild is null ");
        }

        return teamList;
    }
}


// Inner POJO for Team




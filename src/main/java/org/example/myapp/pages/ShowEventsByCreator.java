package org.example.myapp.pages;

import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.example.myapp.entities.Employee;
import org.example.myapp.model.ShowEventsRq;
import org.example.myapp.services.AdminServices;
import org.example.myapp.services.EmployeeService;

import java.util.List;

@Import(stylesheet = "context:css/ShowEvents.css")
public class ShowEventsByCreator {

    @Property
    private String creator;

    @Property
    private List<ShowEventsRq> eventsList;

    @Property
    private ShowEventsRq event;

    @Inject
    private AdminServices adminServices;

    @Inject
    private EmployeeService employeeService;

    public void onActivate(String creator) {
        this.creator = creator;
        loadEvents();
    }

    public void loadEvents() {
        Employee employee = employeeService.findByName(creator).orElse(null);
        if (employee != null) {
            Long creatorId = employee.getEmployeeId();
            eventsList = adminServices.fetchEventsByCreatedBy(creatorId);
        }
    }

}

package org.example.myapp.pages;

import org.apache.tapestry5.annotations.ActivationRequestParameter;
import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.Persist;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.http.services.Response;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.services.PageRenderLinkSource;
import org.example.myapp.entities.CompanyEvent;
import org.example.myapp.model.CreateEventRQ;
import org.example.myapp.model.ShowEventsRq;
import org.example.myapp.services.AdminServices;
import org.example.myapp.services.EmployeeService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Import(stylesheet = "context:css/ShowEvents.css")
public class ShowEvents {

    @Inject
    private AdminServices adminServices;

    @Property
    private List<CompanyEvent> eventsList;

    @Property
    private List<ShowEventsRq> showEventsList;

    @Property
    private ShowEventsRq event;

    @Inject
    private Response response;

    @Inject
    private PageRenderLinkSource pageRenderLinkSource;

    @Inject
    private EmployeeService employeeService;

    public void onActivate() {
        loadEvents();
        if (eventsList != null) {
            setupRender();
        }else {
            try {
                response.sendRedirect(pageRenderLinkSource.createPageRenderLinkWithContext(FailurePage.class));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void setupRender() {

    }

    public void loadEvents() {
        eventsList = adminServices.fetchEventsList().orElse(null);
        showEventsList = new ArrayList<>();
        if (eventsList != null) {
            buildEventsList(eventsList);
        }
    }

    public void buildEventsList(List<CompanyEvent> events) {
        events.forEach(event -> {
            ShowEventsRq eventsRq = new ShowEventsRq();
            eventsRq.setTitle(event.getTitle());
            eventsRq.setDescription(event.getDescription());
            eventsRq.setLocation(event.getLocation());
            eventsRq.setStartDate(event.getStartDate());
            eventsRq.setEndDate(event.getEndDate());
            if (event.getId() != null) {
                eventsRq.setCreatedBy(createdBy(event.getCreatedBY()));
            }
            showEventsList.add(eventsRq);
        });
    }

    public String createdBy(Long id) {
        return employeeService.findEmployeeById(id).getEmployeeName();

    }
}

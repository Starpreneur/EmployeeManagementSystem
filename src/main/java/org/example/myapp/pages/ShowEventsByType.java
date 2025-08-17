package org.example.myapp.pages;

import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.example.myapp.model.ShowEventsRq;
import org.example.myapp.services.AdminServices;

import java.util.List;

@Import(stylesheet = "context:css/ShowEvents.css")
public class ShowEventsByType {

    @Property
    private String type;

    @Inject
    private AdminServices adminServices;

    @Property
    private List<ShowEventsRq> eventsList;

    @Property
    private ShowEventsRq event;

    public void onActivate(String eventType) {
        this.type = eventType;
        loadEvents();
    }

    public void loadEvents() {
        eventsList = adminServices.fetchEventsByType(type);
    }

}

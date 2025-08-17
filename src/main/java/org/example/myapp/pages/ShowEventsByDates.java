package org.example.myapp.pages;

import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.Persist;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.example.myapp.model.ShowEventsRq;
import org.example.myapp.services.AdminServices;

import java.util.List;

@Import(stylesheet = "context:css/ShowEvents.css")
public class ShowEventsByDates {

    @Property
    private List<ShowEventsRq> eventList;

    @Property
    private ShowEventsRq event;

    @Property
    private String fromDate;

    @Property
    private String toDate;

    @Inject
    private AdminServices adminServices;

    public void onActivate(String fromDate, String toDate) {
        this.fromDate = fromDate;
        this.toDate = toDate;
        loadEvents();
    }

    public void loadEvents() {
        eventList = adminServices.fetchEventsBetweenDates(fromDate,toDate);
    }


}

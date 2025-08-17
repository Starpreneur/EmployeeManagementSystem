package org.example.myapp.components;

import org.apache.tapestry5.annotations.*;
import org.apache.tapestry5.corelib.components.Form;
import org.apache.tapestry5.http.services.Response;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.services.PageRenderLinkSource;
import org.example.myapp.model.ShowEventsRq;
import org.example.myapp.pages.ShowEvents;
import org.example.myapp.pages.ShowEventsByDates;
import org.example.myapp.services.AdminServices;
import org.example.myapp.util.DateUtil;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Import(stylesheet = "context:css/SearchEventsBy.css")
public class SearchEventsByDates {

    @Property
    private Date fromDate;

    @Property
    private Date toDate;

    @InjectComponent
    private Form eventsByDateForm;

    @Inject
    private AdminServices adminServices;

    @Inject
    private Response response;

    @Inject
    private PageRenderLinkSource pageRenderLinkSource;

    @Property
    @Persist
    private List<ShowEventsRq> list;

    public void onValidationFromEventsByDateForm() {
        if (fromDate == null) {
            eventsByDateForm.recordError("From date cannot be null");
        } else if (toDate == null) {
            eventsByDateForm.recordError("To date cannot be null");
        } else if (toDate.before(fromDate)) {
            eventsByDateForm.recordError("To date cannot be before From date");
        }
    }

    public void onSuccessFromEventsByDateForm() {
        String from = DateUtil.formatDateToString(fromDate);
        String to = DateUtil.formatDateToString(toDate);
        try {
            response.sendRedirect(pageRenderLinkSource.createPageRenderLinkWithContext(ShowEventsByDates.class,from,to));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

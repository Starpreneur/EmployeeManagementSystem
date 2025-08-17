package org.example.myapp.pages;

import org.apache.tapestry5.OptionModel;
import org.apache.tapestry5.SelectModel;
import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.InjectComponent;
import org.apache.tapestry5.annotations.Persist;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.corelib.components.Form;
import org.apache.tapestry5.corelib.components.LocalDate;
import org.apache.tapestry5.http.services.Request;
import org.apache.tapestry5.http.services.Response;
import org.apache.tapestry5.http.services.Session;
import org.apache.tapestry5.internal.OptionModelImpl;
import org.apache.tapestry5.internal.SelectModelImpl;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.services.PageRenderLinkSource;
import org.example.myapp.Enums.EventType;
import org.example.myapp.Enums.TypeOfLeave;
import org.example.myapp.model.CreateEventRQ;
import org.example.myapp.services.AdminServices;

import java.io.IOException;
import java.text.Normalizer;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Import(stylesheet = "context:css/CreateEvent.css")
public class CreateEvent {

    @Property
    private String title;

    @Property
    private String description;

    @Property
    private Date startDate;

    @Property
    private Date endDate;

    @Property
    private String location;

    @Property
    private String type;

    @InjectComponent
    private Form createEvent;

    private Long employeeId = 1L;

    @Inject
    private Request request;

    @Inject
    private Response response;

    @Inject
    private PageRenderLinkSource pageRenderLinkSource;

    @Inject
    private AdminServices adminServices;

    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

//    public void onActivate() {
//        Session session = request.getSession(false);
//        employeeId =(Long)session.getAttribute("loggedInUser");
//    }

    public void onValidationFromCreateEvent() {
        if (title == null || title.isEmpty()) {
            createEvent.recordError("Title cannot be empty");
        } else if (description == null || description.isEmpty()) {
            createEvent.recordError("Title description is required");
        } else if (startDate == null || startDate.before(new Date())) {
            createEvent.recordError("Start date cannot be null or should be after today");
        } else if (endDate == null || endDate.before(new Date())) {
            createEvent.recordError("End date cannot be null or should be after today");
        } else if (location == null) {
            createEvent.recordError("Location cannot be empty");
        }
    }

    public void onSuccessFromCreateEvent() {
        CreateEventRQ createEventRQ = new CreateEventRQ();
        buildEventReq(createEventRQ);
        try {
            if (adminServices.createEvent(createEventRQ)) {
                response.sendRedirect(pageRenderLinkSource.createPageRenderLinkWithContext(AdminHomePage.class));
            } else {
                response.sendRedirect(pageRenderLinkSource.createPageRenderLinkWithContext(FailurePage.class));
            }
        }catch (Exception e) {
            System.out.println("Exception occurred : "+e.getMessage());
        }
    }

    public void buildEventReq(CreateEventRQ createEventRQ) {
        createEventRQ.setTitle(this.title);
        createEventRQ.setDescription(this.description);
        createEventRQ.setLocation(this.location);
        createEventRQ.setType(this.type);
        createEventRQ.setStartDate(this.startDate);
        createEventRQ.setEndDate(this.endDate);
        createEventRQ.setCreatedBY(employeeId);
    }

    public SelectModel getEventModel() {
        List<OptionModel> options = Arrays.asList(
                new OptionModelImpl(EventType.EVENT.getName()),
                new OptionModelImpl(EventType.NOTICE.getName()),
                new OptionModelImpl(EventType.MEETING.getName())
        );
        return new SelectModelImpl(null, options);
    }

}

package org.example.myapp.components;

import org.apache.tapestry5.OptionModel;
import org.apache.tapestry5.SelectModel;
import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.InjectComponent;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.corelib.components.Form;
import org.apache.tapestry5.http.services.Response;
import org.apache.tapestry5.internal.OptionModelImpl;
import org.apache.tapestry5.internal.SelectModelImpl;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.services.PageRenderLinkSource;
import org.example.myapp.Enums.EventType;
import org.example.myapp.pages.ShowEventsByType;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Import(stylesheet = "context:css/SearchEventsBy.css")
public class SearchEventByType {

    @Property
    private String eventType;

    @Inject
    private Response response;

    @Inject
    private PageRenderLinkSource pageRenderLinkSource;

    @InjectComponent
    private Form eventByTypeForm;

    public void onValidateFromEventByTypeForm() {
        if (eventType == null) {
            eventByTypeForm.recordError("Event Type is null");
        }
    }

    public void onSuccessFromEventByTypeForm() {
        try {
            response.sendRedirect(pageRenderLinkSource.createPageRenderLinkWithContext(ShowEventsByType.class,eventType));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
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

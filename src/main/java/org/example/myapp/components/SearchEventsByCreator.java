package org.example.myapp.components;

import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.InjectComponent;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.corelib.components.Form;
import org.apache.tapestry5.http.services.Response;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.services.PageRenderLinkSource;
import org.example.myapp.pages.ShowEventsByCreator;

import java.io.IOException;

@Import(stylesheet = "context:css/SearchEventsBy.css")
public class SearchEventsByCreator {

    @Property
    private String creator;

    @InjectComponent
    private Form eventsByCreatorForm;

    @Inject
    private Response response;

    @Inject
    private PageRenderLinkSource pageRenderLinkSource;

    public void onValidateFromEventsByCreatorForm() {
        if (creator == null) {
            eventsByCreatorForm.recordError("Creator is null");
        }
    }

    public void onSuccessFromEventsByCreatorForm() {
        try {
            response.sendRedirect(pageRenderLinkSource.createPageRenderLinkWithContext(ShowEventsByCreator.class,creator));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}

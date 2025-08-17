package org.example.myapp.mixins;

import org.apache.tapestry5.annotations.AfterRender;
import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.Parameter;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.services.javascript.JavaScriptSupport;

@Import(library = "context:js/autoCompleteSearch.js")
public class AutoCompleteMixin {

    @Parameter(required = true)
    private String clientId;

    @Parameter(required = true)
    private String searchUrl;

    @Inject
    private JavaScriptSupport javaScriptSupport;

    @AfterRender
    void initJS(){
        javaScriptSupport.addScript("setUpAutoComplete('%s','%s');",clientId,searchUrl);
    }

}

package org.example.myapp.pages;


import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.Property;

@Import(stylesheet = "context:css/UploadMessage.css")
public class DocUploadMessage {

    @Property
    private String uploadMessage;

    @Property
    private String docViewPdfUrl;

    public void onActivate(String uploadMessage,String docViewPdfUrl) {
        this.uploadMessage = uploadMessage;
        this.docViewPdfUrl = docViewPdfUrl;
    }
}

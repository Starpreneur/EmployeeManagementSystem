package org.example.myapp.pages;

import org.apache.tapestry5.EventConstants;
import org.apache.tapestry5.OptionModel;
import org.apache.tapestry5.SelectModel;
import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.OnEvent;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.http.services.Request;
import org.apache.tapestry5.http.services.Session;
import org.apache.tapestry5.internal.OptionModelImpl;
import org.apache.tapestry5.internal.SelectModelImpl;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.services.PageRenderLinkSource;
import org.apache.tapestry5.upload.services.UploadedFile;
import org.example.myapp.entities.Employee;
import org.example.myapp.model.UploadedDocRq;
import org.example.myapp.services.AdminServices;

import java.util.Arrays;
import java.util.List;

@Import(stylesheet = "context:css/DocUpload.css")
public class DocumentUpload {

    @Property
    private UploadedFile docUpload;

    @Property
    private String uploadMessage;

    @Property
    private String docPreviewUrl;

    @Property
    private String description;

    @Property
    private boolean isConfidential;

    @Property
    private String documentType;

    @Inject
    private Request request;

    @Property
    private Long employeeId;

    @Inject
    private PageRenderLinkSource linkSource;

    @Inject
    private AdminServices adminServices;

    @Property
    private boolean isDocUploaded;

    @OnEvent(value = EventConstants.SUCCESS,component = "uploadForm")
    public Object onUploadSuccess() {
        if (docUpload != null) {
             Session session = request.getSession(false);
             Employee loggedInUser = (Employee) session.getAttribute("loggedInUser");
             UploadedDocRq uploadedDocRq = new UploadedDocRq();
             buildUploadDocRq(uploadedDocRq,loggedInUser.getEmployeeId());
             isDocUploaded = adminServices.uploadDocument(uploadedDocRq);
             if (isDocUploaded) {
                 uploadMessage = "Document uploaded Successfully!!!";
                 docPreviewUrl = "employee-docs/"+this.docUpload.getFileName();
             }else {
                 uploadMessage = "Document upload failed!!!";
             }
        }
        return  linkSource.createPageRenderLinkWithContext("DocUploadMessage",uploadMessage,docPreviewUrl);
    }

    public void buildUploadDocRq(UploadedDocRq uploadedDocRq,Long uploadedBy) {
        uploadedDocRq.setUploadedBy(uploadedBy);
        uploadedDocRq.setFile(this.docUpload);
        uploadedDocRq.setDocumentType(this.documentType);
        uploadedDocRq.setDescription(this.description);
        uploadedDocRq.setEmployeeId(this.employeeId);
        uploadedDocRq.setConfidential(this.isConfidential);
        uploadedDocRq.setDocumentType(this.documentType);
    }

    public SelectModel getDocTypeModel() {
        List<OptionModel> options = Arrays.asList(
                new OptionModelImpl("pdf", "pdf"),
                new OptionModelImpl("text", "text"),
                new OptionModelImpl("doc", "doc")
        );
        return new SelectModelImpl(null, options);
    }
}

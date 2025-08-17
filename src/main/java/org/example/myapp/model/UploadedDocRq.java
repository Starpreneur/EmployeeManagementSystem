package org.example.myapp.model;

import org.apache.tapestry5.upload.services.UploadedFile;

public class UploadedDocRq {

    public UploadedFile file;

    public String description;

    public boolean isConfidential;

    public String documentType;

    public Long employeeId;

    public Long uploadedBy;

    public String fileName;

    public UploadedFile getFile() {
        return file;
    }

    public String getDescription() {
        return description;
    }

    public boolean isConfidential() {
        return isConfidential;
    }

    public String getDocumentType() {
        return documentType;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public Long getUploadedBy() {
        return uploadedBy;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFile(UploadedFile file) {
        this.file = file;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setConfidential(boolean confidential) {
        isConfidential = confidential;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setUploadedBy(Long uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }
}

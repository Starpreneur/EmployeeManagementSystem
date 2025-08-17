package org.example.myapp.entities;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "employee_docs")
public class EmployeeDocuments {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="doc_id")
    private Long id;

    @Column(name = "document_type")
    private String docType;

    @Column(name = "description")
    private String description;

    @Column(name = "uploaded_by")
    private Long uploadedBy;

    @Column(name = "file_path")
    private String filePath;

    @Column(name="isConfidential")
    private boolean confidential;

    @Column(name="upload_time")
    private LocalDateTime uploadTime;

    @Column(name = "file_name")
    private String fileName;

    @Column(name = "employee")
    private Long employeeId;

    public Long getId() {
        return id;
    }

    public String getDocType() {
        return docType;
    }

    public String getDescription() {
        return description;
    }

    public Long getUploadedBy() {
        return uploadedBy;
    }

    public String getFilePath() {
        return filePath;
    }

    public boolean isConfidential() {
        return confidential;
    }

    public LocalDateTime getUploadTime() {
        return uploadTime;
    }

    public String getFileName() {
        return fileName;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setDocType(String docType) {
        this.docType = docType;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setUploadedBy(Long uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void setConfidential(boolean confidential) {
        this.confidential = confidential;
    }

    public void setUploadTime(LocalDateTime uploadTime) {
        this.uploadTime = uploadTime;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }
}

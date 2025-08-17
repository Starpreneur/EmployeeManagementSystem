package org.example.myapp.model;

import javax.persistence.Column;
import java.util.Date;

public class CreateEventRQ {

    private String title;

    private String description;

    private Date startDate;

    private Date endDate;

    private String type;

    private String location;

    private Long createdBY;

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public String getType() {
        return type;
    }

    public String getLocation() {
        return location;
    }

    public Long getCreatedBY() {
        return createdBY;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setCreatedBY(Long createdBY) {
        this.createdBY = createdBY;
    }
}

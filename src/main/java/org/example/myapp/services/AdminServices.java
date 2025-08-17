package org.example.myapp.services;


import org.apache.tapestry5.upload.services.UploadedFile;
import org.example.myapp.entities.CompanyEvent;
import org.example.myapp.entities.EmployeesHolidays;
import org.example.myapp.entities.LeaveApplication;
import org.example.myapp.model.CreateEventRQ;
import org.example.myapp.model.ShowEventsRq;
import org.example.myapp.model.UploadedDocRq;

import java.util.List;
import java.util.Optional;

public interface AdminServices {

    public boolean createLeaveBalancesForEmployeesForYearAndLeaveType(int year,String leaveType);

    public List<LeaveApplication> fetchLeaveApplications();

    public int getNumberOfEmployees();

    public int countPendingLeaves();

    public boolean createEvent(CreateEventRQ createEventRQ);

    public Optional<List<CompanyEvent>> fetchEventsList();

    public List<ShowEventsRq> fetchEventsByType(String type);

    public List<ShowEventsRq> fetchEventsBetweenDates(String start,String end);

    public List<ShowEventsRq> fetchEventsByCreatedBy(Long createdBy);

    public boolean uploadDocument(UploadedDocRq uploadedDocRq);

    public List<EmployeesHolidays> downloadHolidayCalendar(int year);
}

package org.example.myapp.dao.AdminRep;

import org.example.myapp.entities.*;
import org.example.myapp.model.CreateEventRQ;
import org.example.myapp.model.UploadedDocRq;

import java.util.List;
import java.util.Optional;

public interface AdminDao {

    public boolean createLeaveBalanceForEmployeesYearAndType(List<LeaveBalance> leaveBalanceList);

    public Optional<List<LeaveApplication>> fetchLeaveApplications();

    public int getNumberOfEmployees();

    public int countPendingLeaveRequests();

    public boolean createEvent(CompanyEvent companyEvent);

    public List<CompanyEvent> fetchAllCompanyEvents();

    public List<CompanyEvent> fetchEventsByType(String type);

    public List<CompanyEvent> fetchEventsBetweenDates(String start,String end);

    public List<CompanyEvent> fetchEventsByCreatedBy(Long createdBy);

    public Long uploadDocument(EmployeeDocuments uploadedDocRq);

    public boolean saveHolidayCalendar(List<EmployeesHolidays> holidaysList,int year);

    public boolean isCalendarSaved(int year);

    public List<EmployeesHolidays> fetchCalendar(int year);

}

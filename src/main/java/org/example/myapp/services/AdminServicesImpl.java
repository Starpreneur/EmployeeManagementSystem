package org.example.myapp.services;

import com.fasterxml.jackson.databind.JsonNode;
import org.example.myapp.Enums.TypeOfLeave;
import org.example.myapp.dao.AdminRep.AdminDao;
import org.example.myapp.entities.*;
import org.example.myapp.model.CreateEventRQ;
import org.example.myapp.model.ShowEventsRq;
import org.example.myapp.model.UploadedDocRq;
import org.example.myapp.util.CommonUtil;
import org.example.myapp.util.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminServicesImpl implements AdminServices {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private RestTemplate restTemplate;


    public static final String HOLIDAY_CALENDAR_URL = "https://calendarific.com/api/v2/holidays";

    public static final String CALENDARIFIC_API_KEY = "LvcCAWomzBBPDw8mmxUl5hvdlcQarPk6";

    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    @Autowired
    private AdminDao adminDao;

    public LeaveBalance buildLeaveBalance(int year,String leaveType,Long employeeId) {
          LeaveBalance leaveBalance = new LeaveBalance();
          leaveBalance.setLeaveTypeId(CommonUtil.getLeaveTypeId(leaveType));
          leaveBalance.setBalance(getBalance(CommonUtil.getLeaveTypeId(leaveType)));
          leaveBalance.setYear(year);
          leaveBalance.setEmployeeId(employeeId);
          return leaveBalance;
    }

    public Long getBalance(Long leaveTypeId) {
        if (leaveTypeId.equals(TypeOfLeave.CASUAL_LEAVE.getId())) {
            return 12L;
        } else if (leaveTypeId.equals(TypeOfLeave.EARNED_LEAVE.getId())) {
            return 15L;
        } else if (leaveTypeId.equals(TypeOfLeave.SICK_LEAVE.getId())) {
            return 8L;
        } else {
            return 2L;
        }

    }

    @Override
    public boolean createLeaveBalancesForEmployeesForYearAndLeaveType(int year, String leaveType) {
        List<Employee> employeeList = employeeService.findAllEmployees();
        List<LeaveBalance> leaveBalanceList = new ArrayList<>();
        employeeList
                .forEach(employee -> {
                    LeaveBalance leaveBalance  =  buildLeaveBalance(year,leaveType,employee.getEmployeeId());
                    leaveBalanceList.add(leaveBalance);
                });
       return adminDao.createLeaveBalanceForEmployeesYearAndType(leaveBalanceList);
    }

    @Override
    public List<LeaveApplication> fetchLeaveApplications() {
        Optional<List<LeaveApplication>> optionalLeaveApplications = adminDao.fetchLeaveApplications();
        return optionalLeaveApplications.orElse(new ArrayList<>());
    }

    @Override
    public int getNumberOfEmployees() {
        return adminDao.getNumberOfEmployees();
    }

    @Override
    public int countPendingLeaves() {
        return adminDao.countPendingLeaveRequests();
    }

    @Override
    public boolean createEvent(CreateEventRQ createEventRQ) {
        CompanyEvent companyEvent = buildEvent(createEventRQ);
        return adminDao.createEvent(companyEvent);
    }

    public CompanyEvent buildEvent(CreateEventRQ createEventRQ) {
        CompanyEvent companyEvent = new CompanyEvent();
        companyEvent.setTitle(createEventRQ.getTitle());
        companyEvent.setDescription(createEventRQ.getDescription());
        companyEvent.setLocation(createEventRQ.getLocation());
        companyEvent.setStartDate(sdf.format(createEventRQ.getStartDate()));
        companyEvent.setEndDate(sdf.format(createEventRQ.getEndDate()));
        companyEvent.setCreatedBY(createEventRQ.getCreatedBY());
        companyEvent.setType(createEventRQ.getType());
        return companyEvent;
    }

    @Override
    public Optional<List<CompanyEvent>> fetchEventsList() {
        List<CompanyEvent> eventsList = adminDao.fetchAllCompanyEvents();
        if (!eventsList.isEmpty()) {
            return Optional.of(eventsList);
        }
        return Optional.ofNullable(eventsList);
    }

    @Override
    public List<ShowEventsRq> fetchEventsByType(String type) {
        List<CompanyEvent> eventList = adminDao.fetchEventsByType(type);
        List<ShowEventsRq> showEventsList = new ArrayList<>();
        if (!eventList.isEmpty())  {
            buildEventsList(eventList,showEventsList);
        }
        return showEventsList;
    }

    @Override
    public List<ShowEventsRq> fetchEventsBetweenDates(String start, String end) {
        List<CompanyEvent> companyEventList = adminDao.fetchEventsBetweenDates(start,end);
        List<ShowEventsRq> showEventsRqList = new ArrayList<>();
        if (!companyEventList.isEmpty()) {
            buildEventsList(companyEventList,showEventsRqList);
        }
        return showEventsRqList;
    }

    @Override
    public List<ShowEventsRq> fetchEventsByCreatedBy(Long createdBy) {
        List<CompanyEvent> companyEventList = adminDao.fetchEventsByCreatedBy(createdBy);
        List<ShowEventsRq> showEventsRqList = new ArrayList<>();
        if (!companyEventList.isEmpty()) {
            buildEventsList(companyEventList,showEventsRqList);
        }
        return showEventsRqList;
    }

    @Override
    public boolean uploadDocument(UploadedDocRq uploadedDocRq) {
        String fileName = uploadedDocRq.getFile().getFileName();
        boolean uploaded = false;
        File dir = new File("employee-docs");
        if (!dir.exists()) {
            dir.mkdir();
        }
        File file1 = new File(dir,fileName);
        uploadedDocRq.getFile().write(file1);
        EmployeeDocuments employeeDocuments = new EmployeeDocuments();
        uploadedDocRq.setFileName(fileName);
        buildEmployeeDocUpload(employeeDocuments,uploadedDocRq);
        if (adminDao.uploadDocument(employeeDocuments) != null) {
            uploaded = true;
        }
        return uploaded;
    }

    @Override
    public List<EmployeesHolidays> downloadHolidayCalendar(int year) {
        if (adminDao.isCalendarSaved(year)) {
            return adminDao.fetchCalendar(year);
        }else {
            String url = HOLIDAY_CALENDAR_URL + "?api_key=" + CALENDARIFIC_API_KEY + "&country=IN" + "&year=" + year;
            JsonNode response = null;
            try {
                response = restTemplate.getForObject(url, JsonNode.class);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            JsonNode holidays = response.path("response").path("holidays");
            List<EmployeesHolidays> employeesHolidays = new ArrayList<>();
            buildHolidaysList(employeesHolidays, holidays);
            if (adminDao.saveHolidayCalendar(employeesHolidays, year)) {
                return adminDao.fetchCalendar(year);
            }
        }
        return new ArrayList<>();
    }

    public void buildHolidaysList(List<EmployeesHolidays> employeesHolidaysList,JsonNode holidays) {
        for (JsonNode node : holidays) {
            EmployeesHolidays employeesHoliday = new EmployeesHolidays();
            employeesHoliday.setHoliday(node.get("name").asText());
            employeesHoliday.setDescription(node.get("description").asText());
            employeesHoliday.setType(node.get("primary_type").asText());
            employeesHoliday.setYear(node.get("date").get("datetime").get("year").asInt());
            employeesHoliday.setDay(node.get("date").get("datetime").get("day").asInt());
            employeesHoliday.setMonth(node.get("date").get("datetime").get("month").asInt());
           // employeesHoliday.setDate(DateUtil.formatStringToDate(node.get("date").get("iso").asText()));
            employeesHolidaysList.add(employeesHoliday);
        }
    }

    public void buildEventsList(List<CompanyEvent> list,List<ShowEventsRq> showEventsList) {
        list.forEach(event -> {
            ShowEventsRq showEventsRq = new ShowEventsRq();
            showEventsRq.setTitle(event.getTitle());
            showEventsRq.setDescription(event.getDescription());
            showEventsRq.setStartDate(event.getStartDate());
            showEventsRq.setEndDate(event.getEndDate());
            showEventsRq.setCreatedBy(createdBy(event.getCreatedBY()));
            showEventsRq.setLocation(event.getLocation());
            showEventsList.add(showEventsRq);
        });
    }

    public String createdBy(Long id) {
        return employeeService.findEmployeeById(id).getEmployeeName();
    }

    public void buildEmployeeDocUpload(EmployeeDocuments employeeDocuments,UploadedDocRq uploadedDocRq) {
        employeeDocuments.setDescription(uploadedDocRq.getDescription());
        employeeDocuments.setUploadedBy(uploadedDocRq.getUploadedBy());
        employeeDocuments.setConfidential(uploadedDocRq.isConfidential());
        employeeDocuments.setDocType(uploadedDocRq.getDocumentType());
        employeeDocuments.setFileName(uploadedDocRq.getFileName());
        employeeDocuments.setEmployeeId(uploadedDocRq.getEmployeeId());
        employeeDocuments.setUploadedBy(uploadedDocRq.getUploadedBy());
        employeeDocuments.setFilePath("employee-docs/" + uploadedDocRq.getFileName());
        employeeDocuments.setUploadTime(LocalDateTime.now(ZoneId.of("Asia/Kolkata")));
    }
}

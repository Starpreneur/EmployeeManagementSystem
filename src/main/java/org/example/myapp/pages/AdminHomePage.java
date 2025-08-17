package org.example.myapp.pages;

import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.Persist;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.http.services.Request;
import org.apache.tapestry5.http.services.Response;
import org.apache.tapestry5.http.services.Session;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.services.PageRenderLinkSource;
import org.example.myapp.entities.Employee;
import org.example.myapp.model.SummaryCardRQ;
import org.example.myapp.services.AdminServices;
import org.example.myapp.services.EmployeeService;
import org.example.myapp.util.DateUtil;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Import(stylesheet = "context:css/AdminHomePage.css")
public class AdminHomePage {

    @Property
    private List<SummaryCardRQ> summaryCardRQList;

    @Inject
    private AdminServices adminServices;

    @Inject
    private EmployeeService employeeService;

    @Property
    private SummaryCardRQ currentCard;

    @Inject
    private Request request;

    @Persist
    @Property
    private Employee loggedInUser;

    @Inject
    private Response response;

    @Inject
    private PageRenderLinkSource linkSource;

    private List<Employee> employeeList;


    public Object onActivate()  {
        Session session = request.getSession(false);
        if (session == null) {
           return Login.class;
        }
        loggedInUser = (Employee) session.getAttribute("loggedInUser");
        employeeList = employeeService.findAllEmployees();
        summaryCardRQList = getSummaryCardsList();
        return null;
    }

    public List<SummaryCardRQ> getSummaryCardsList() {
        List<SummaryCardRQ> list = Arrays.asList(new SummaryCardRQ("Total Employees","\uD83D\uDC65",employeeList.size(),"EmployeeList"),
                                                  new SummaryCardRQ("Birthdays","\uD83C\uDF82",countBirthdays()),
                                                   new SummaryCardRQ("On Leave Today","\uD83D\uDCC6",onLeaveToday()));
        return list;
    }

    public int getNumberOfEmployees() {
        return adminServices.getNumberOfEmployees();
    }

    public int countBirthdays() {
        return (int) employeeList.stream()
                .filter(employee -> (employee.getBirthDay() != null && DateUtil.formatStringToDate(employee.getBirthDay()).equals(LocalDate.now()))).count();
    }

    public int onLeaveToday() {
        return adminServices.countPendingLeaves();
    }

}

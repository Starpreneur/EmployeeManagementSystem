package org.example.myapp.pages;

import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.InjectComponent;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.corelib.components.Form;
import org.apache.tapestry5.corelib.components.Zone;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.example.myapp.entities.EmployeesHolidays;
import org.example.myapp.services.AdminServices;

import java.util.List;

@Import(stylesheet = "context:css/DownloadCalendar.css")
public class DownloadCalendar {

    @Property
    private int year;

    @Property
    private List<EmployeesHolidays> employeeHolidays;

    @Property
    private EmployeesHolidays employeeHoliday;

    @Inject
    private AdminServices adminServices;

    @InjectComponent
    private Form calendarForm;

    @InjectComponent
    private Zone calendarZone;

   public void onActivate() {

   }

   public Object onSuccessFromCalendarForm() {
       employeeHolidays = adminServices.downloadHolidayCalendar(year);
       return calendarZone.getBody();
   }
}

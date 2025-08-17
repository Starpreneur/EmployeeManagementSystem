package org.example.myapp.pages;

import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.example.myapp.entities.Employee;
import org.example.myapp.services.EmployeeService;

import java.util.List;

@Import(stylesheet = "context:css/NewEmployeeListStyle.css")
public class EmployeeList {

    @Inject
    private EmployeeService employeeService;

    @Property
    private List<Employee> employees;

    @Property
    private Employee employee;

    void setupRender(){
        employees = employeeService.findAllEmployees();
    }

}

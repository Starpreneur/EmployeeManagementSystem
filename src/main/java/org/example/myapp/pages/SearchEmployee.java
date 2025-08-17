package org.example.myapp.pages;

import org.apache.tapestry5.annotations.*;
import org.apache.tapestry5.corelib.components.Form;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.example.myapp.entities.Employee;
import org.example.myapp.services.EmployeeService;


import java.util.ArrayList;
import java.util.List;

@Import(stylesheet = "context:css/loginStyling.css")
public class SearchEmployee {

    @Inject
    private EmployeeService employeeService;

    @Property
    private String query;

    @Property
    @Persist
    private List<Employee> employees ;

    @InjectComponent
    private Form searchForm;

    void setupRender() {
        if (employees == null) {
            employees = new ArrayList<>();
        }
    }

    public void onSuccessFromSearchForm(){
        if(query != null && !query.isEmpty()){
            employees = employeeService.searchEmployees(query);
        }else{
            employees = new ArrayList<>();
        }
    }

    @OnEvent("employee-autocomplete")
    public Object getAutoComplete(@RequestParameter("query") String input) {
        return employeeService.findEmployeeNamesStartingWith(input);
    }
}

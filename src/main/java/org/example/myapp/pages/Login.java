package org.example.myapp.pages;

import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.InjectComponent;
import org.apache.tapestry5.annotations.InjectPage;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.corelib.components.Form;
import org.apache.tapestry5.corelib.components.If;
import org.apache.tapestry5.http.services.Request;
import org.apache.tapestry5.http.services.Session;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.example.myapp.entities.Employee;
import org.example.myapp.services.EmployeeService;

import java.util.concurrent.atomic.AtomicReference;

@Import(stylesheet = "context:css/NewLoginStyling.css")
public class Login {

    @InjectComponent
    private Form login;

    @Property
    private String email;

    @Property
    private String password;

    @Inject
    private EmployeeService employeeService;

    @InjectPage
    private EmployeeDetails employeeDetails;

    @Inject
    private Request request;

    Object onSuccessFromLogin(){
        System.out.println("In success from login method");

        AtomicReference<Employee> retrievedEmployee = new AtomicReference<>();
        if (employeeService.authenticate(email,password,retrievedEmployee)){
            Session session =  request.getSession(true);
            session.setAttribute("loggedInUser",retrievedEmployee.get());
            if (retrievedEmployee.get().getRoleId() != 0 &&retrievedEmployee.get().getRoleId() == 1){
                return AdminHomePage.class;
            }
            return EmployeeList.class;
        }
        return FailurePage.class;
    }

    Object onFailureFromLogin(){
        if (password.equals("aa")){
            System.out.println("Password wrong");
        }
        return FailurePage.class;
    }

}

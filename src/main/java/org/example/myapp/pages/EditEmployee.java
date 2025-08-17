package org.example.myapp.pages;

import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.InjectComponent;
import org.apache.tapestry5.annotations.Persist;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.corelib.components.Form;
import org.apache.tapestry5.http.services.Request;
import org.apache.tapestry5.http.services.Response;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.services.PageRenderLinkSource;
import org.example.myapp.entities.Employee;
import org.example.myapp.services.EmployeeService;

@Import(stylesheet = "context:css/EditPageStyle.css")
public class EditEmployee {

    @Property
    private String employeeName;

    @Property
    private int employeeId;

    @Property
    private String email;

    @Property
    private int age;

    @Property
    private String employeeRole;

    @Property
    private String designation;

    @Inject
    private Request request;

    @InjectComponent
    private Form editEmployeeForm;

    @Inject
    private EmployeeService employeeService;

    @Persist
    private Employee existingEmployee;

    private Employee loggedInUser;

    @Inject
    private Response response;

    @Inject
    private PageRenderLinkSource pageRenderLinkSource;

    public void onActivate(int employeeId){
        this.employeeId = employeeId;
    }

    public void setUpRender(){
        loggedInUser = (Employee) request.getSession(false).getAttribute("loggedInUser");
        existingEmployee = employeeService.findEmployeeById((long)employeeId);
        if (existingEmployee != null){
            this.employeeName = existingEmployee.getEmployeeName();
            this.email = existingEmployee.getEmail();
            this.age = existingEmployee.getAge();
            this.employeeRole = employeeService.getRoleName(existingEmployee).orElse(null);
            this.designation = existingEmployee.getDesignation();
        }else{
            throw new RuntimeException();
        }
    }

    public void onSuccessFromEditEmployeeForm(){
        if (existingEmployee != null) {
            if (employeeName != null && !employeeName.equals(existingEmployee.getEmployeeName())) {
                existingEmployee.setEmployeeName(employeeName);
            }
            if (age != existingEmployee.getAge()) {
                existingEmployee.setAge(age);
            }
            if (email != null && !email.equals(existingEmployee.getEmail())) {
                existingEmployee.setEmail(email);
            }
            if (employeeRole != null) {
                int roleId = employeeService.getRoleId(employeeRole);
                if (roleId != existingEmployee.getRoleId()) {
                    existingEmployee.setRoleId(roleId);
                }
            }
            if (designation != null){
                existingEmployee.setDesignation(designation);
            }
            employeeService.updateEmployee(existingEmployee);
            try {
                response.sendRedirect(pageRenderLinkSource.createPageRenderLinkWithContext(EmployeeDetails.class, existingEmployee.getEmployeeId()));
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }


    }

    public boolean getIsAdmin() {
        return loggedInUser != null && "Admin".equals(employeeService.getRoleName(loggedInUser).orElse(null));
    }

}

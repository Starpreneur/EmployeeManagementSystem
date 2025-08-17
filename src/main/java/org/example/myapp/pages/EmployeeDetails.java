package org.example.myapp.pages;

import org.apache.tapestry5.annotations.*;
import org.apache.tapestry5.corelib.components.Zone;
import org.apache.tapestry5.http.services.Request;
import org.apache.tapestry5.http.services.Session;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.services.ajax.AjaxResponseRenderer;
import org.example.myapp.entities.BankDetails;
import org.example.myapp.entities.Employee;
import org.example.myapp.model.BankDetailsReq;
import org.example.myapp.services.EmployeeService;

import java.util.Optional;

@Import(stylesheet = "context:css/EmployeeDetails.css")
public class EmployeeDetails {


    @Property
    private String employeeName;

    @Property
    private String email;

    @Property
    private int age;

    @Property
    @Persist
    private Long employeeId;

    @Property
    private String designation;

    @Property
    private String birthday;

    @Property
    private String gender;

    @Inject
    private Request request;

    @Inject
    private EmployeeService employeeService;

    @Inject
    private AjaxResponseRenderer ajaxResponseRenderer;

    @Property
    private String employeeImage;

    @Component
    private Zone designationZone;

    @Property
    private BankDetailsReq bankDetailsReq;

    private Employee loggedInUser;

    public void onActivate(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setupRender() {
        Session session = request.getSession(false);
        loggedInUser = (Employee) session.getAttribute("loggedInUser");
        Employee employee = employeeService.findEmployeeById(employeeId);
        if (employee == null) {
            throw new RuntimeException("Employee not found");
        }
        this.employeeName = employee.getEmployeeName();
        this.email = employee.getEmail();
        this.age = employee.getAge();
        this.employeeId = employee.getEmployeeId();
        this.designation = employee.getDesignation();
        this.birthday = employee.getBirthDay();
        this.gender = employee.getGender();
        this.bankDetailsReq = fetchEmployeeBankDetails(this.employeeId);
    }

    public BankDetailsReq fetchEmployeeBankDetails(Long employeeId) {
        Optional<BankDetails> bankDetails = employeeService.fetchBankDetails(employeeId);
        BankDetailsReq bankDetailsReq = new BankDetailsReq();
        if (bankDetails.isPresent()) {
            bankDetailsReq.setBankName(bankDetails.get().getBankName());
            bankDetailsReq.setCity(bankDetails.get().getCity());
            bankDetailsReq.setIBAN(bankDetails.get().getIban());
            bankDetailsReq.setCountry(bankDetails.get().getCountry());
            bankDetailsReq.setBranchName(bankDetails.get().getBranchName());
            bankDetailsReq.setAccountNumber(bankDetails.get().getAccountNumber());
            bankDetailsReq.setIFSCCode(bankDetails.get().getIFSCCode());
        }
        return bankDetailsReq;
    }

    public boolean getIsAdmin() {
        return loggedInUser != null && "Admin".equals(employeeService.getRoleName(loggedInUser).orElse(null));
    }

    public void onActionFromShowEmployeeImage(){
        employeeImage = employeeService.getEmployeeImage(employeeId);
    }

    public void onEmployeePromoted(String newDesignation){
        this.designation = newDesignation;
        ajaxResponseRenderer.addRender(designationZone);
    }

}

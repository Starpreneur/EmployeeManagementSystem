package org.example.myapp.components;

import org.apache.tapestry5.annotations.Parameter;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.http.services.Request;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.example.myapp.entities.Employee;
import org.example.myapp.model.BankDetailsReq;
import org.example.myapp.services.EmployeeService;

public class showEmployeeBankDetails {

    @Property
    private String bankName;

    @Property
    private String ifscCode;

    @Property
    private String iban;

    @Property
    private String accountNumber;

    @Property
    private String country;

    @Property
    private String city;

    @Property
    private String branchName;

    @Inject
    private EmployeeService employeeService;

    @Inject
    private Request request;

    @Parameter
    private BankDetailsReq bankDetailsReq;

    public void setUpRender() {
        Employee employee = (Employee)request.getSession(false).getAttribute("loggedInUser");
        populateBankDetails();
    }

    public void populateBankDetails() {
        this.bankName = bankDetailsReq.getBankName();
        this.accountNumber = bankDetailsReq.getAccountNumber();
        this.iban = bankDetailsReq.getIBAN();
        this.ifscCode = bankDetailsReq.getIFSCCode();
        this.branchName = bankDetailsReq.getBranchName();
        this.city = bankDetailsReq.getCity();
        this.country = bankDetailsReq.getCountry();
    }
}

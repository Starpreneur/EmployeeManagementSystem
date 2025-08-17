package org.example.myapp.pages;

import org.apache.tapestry5.annotations.*;
import org.apache.tapestry5.corelib.components.DateField;
import org.apache.tapestry5.corelib.components.Form;
import org.apache.tapestry5.corelib.components.PasswordField;
import org.apache.tapestry5.corelib.components.TextField;
import org.apache.tapestry5.http.services.Response;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.services.PageRenderLinkSource;
import org.example.myapp.entities.Employee;
import org.example.myapp.model.BankDetailsReq;
import org.example.myapp.model.EmployeeReq;
import org.example.myapp.services.EmployeeService;

import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Optional;


@Import(stylesheet = "context:css/saveEmployeeStyle.css")
public class SaveEmployee {

    @InjectComponent
    private Form saveEmployee;

    @Property
    private String employeeName;

//    @InjectService(value = "employeeService")
    @Inject
    private EmployeeService employeeService;

    @Property
    private String email;

    @Property
    private String password;

    @Property
    private int age;

    @Property
    private String designation;

    @Property
    private Date birthday;

    @Property
    private String gender;

    @Component
    private TextField emailField;

    @Component
    private TextField nameField;

    @Component
    private PasswordField passwordField;

    @Component
    private TextField ageField;

    @Component
    private TextField designationField;

    @Component
    private DateField birthdayField;

    @Component
    private TextField genderField;

    @Inject
    private Response response;

    @Inject
    private PageRenderLinkSource linkSource;

    @Parameter
    @Property
    private String bankName;

    @Property
    private String IFSCCode;

    @Property
    private String accountNumber;

    @Property
    private String IBAN;

    @Property
    private String country;

    @Property
    private String city;

    @Property
    private String branchName;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");



    public void onValidateFromSaveEmployee() {
        if (email == null || email.isEmpty()) {
            saveEmployee.recordError(emailField, "Email is Empty");
        }
        if (password == null || password.isEmpty()) {
            saveEmployee.recordError(passwordField, "Password is Empty");
        }
        if (employeeName == null || employeeName.isEmpty()) {
            saveEmployee.recordError(nameField, "Name is Empty");
        }
        if (age < 18 || age > 65) {
            saveEmployee.recordError(ageField, "Age must be between 18 and 65");
        }
        if (designation == null || designation.isEmpty()){
            saveEmployee.recordError(designationField,"Designation cannot be null");
        }
        if (gender == null || gender.isEmpty()){
            saveEmployee.recordError(genderField,"Gender cannot be null");
        }
        validateBankDetails();
        if (!saveEmployee.getHasErrors()) {
            System.out.println("Save Employee called");
            EmployeeReq eDetails = new EmployeeReq();
            BankDetailsReq bankDetailsReq = new BankDetailsReq();
            populateDetails(eDetails);
            populateBankDetails(bankDetailsReq);
            Optional<Long> empId  = employeeService.saveEmployeeAndBankDetails(eDetails,bankDetailsReq);
            Long id = empId.orElse(null);
            Employee employeeSaved = employeeService.findEmployeeById(id);
            if (employeeSaved == null){
                System.out.println("Employee Id null");
                try {
                    response.sendRedirect(linkSource.createPageRenderLinkWithContext(FailurePage.class));
                    return;
                }catch (Exception e){
                    System.out.println(e.getMessage());
                }
            }
            try {
                response.sendRedirect(linkSource.createPageRenderLinkWithContext(EmployeeDetails.class, employeeSaved.getEmployeeId()));
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

    }

    public void validateBankDetails() {
        if (accountNumber == null || accountNumber.isEmpty()) {
            saveEmployee.recordError("Account Number cannot be empty");
        }
        if (country.equals("India")) {
            if (IFSCCode == null || IFSCCode.isEmpty()) {
                saveEmployee.recordError("IFSC Code cannot be null for Indian Employees");
            }
        }
        if (!country.equals("India")) {
            if (IBAN == null || IBAN.isEmpty()) {
                saveEmployee.recordError("IBAN cannot be null");
            }
        }
    }

    public Long saveEmployeeBankDetails() {
        BankDetailsReq bankDetailsReq = new BankDetailsReq();
        populateBankDetails(bankDetailsReq);
        return employeeService.saveEmployeeBankDetails(bankDetailsReq).orElse(null);
    }

    public void populateDetails(EmployeeReq employeeDetails){
        employeeDetails.setEmployeeName(employeeName);
        employeeDetails.setEmail(email);
        employeeDetails.setDesignation(designation);
        employeeDetails.setAge(age);
        employeeDetails.setPassword(password);
        employeeDetails.setBirthDay(birthday);
        employeeDetails.setGender(gender);
    }

    public void populateBankDetails(BankDetailsReq bankDetailsReq) {
        bankDetailsReq.setBankName(bankName);
        bankDetailsReq.setCity(city);
        bankDetailsReq.setIBAN(IBAN);
        bankDetailsReq.setCountry(country);
        bankDetailsReq.setBranchName(branchName);
        bankDetailsReq.setAccountNumber(accountNumber);
        bankDetailsReq.setIFSCCode(IFSCCode);
    }


}

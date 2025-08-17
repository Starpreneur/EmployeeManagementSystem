package org.example.myapp.pages;

import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.InjectComponent;
import org.apache.tapestry5.annotations.Persist;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.corelib.components.Form;
import org.apache.tapestry5.http.services.Request;
import org.apache.tapestry5.http.services.Response;
import org.apache.tapestry5.http.services.Session;
import org.apache.tapestry5.services.PageRenderLinkSource;
import org.example.myapp.entities.BankDetails;
import org.example.myapp.entities.Employee;
import org.example.myapp.services.EmployeeService;

import javax.inject.Inject;
import java.util.Optional;

@Import(stylesheet = "context:css/EditBankDetails.css")
public class EditBankDetails {

    @Property
    private String bankName;

    @Property
    private String accountNumber;

    @Property
    private String ifscCode;

    @Property
    private String iban;

    @Property
    private String country;

    @Property
    private String city;

    @Property
    private String branch;

    @Inject
    private Request request;

    @Inject
    private EmployeeService employeeService;

    @InjectComponent
    private Form editBankDetailsForm;

    @Persist
    private BankDetails existingBankDetails;

    @Inject
    private Response response;

    @Inject
    private PageRenderLinkSource pageRenderLinkSource;

    @Property
    @Persist
    private Long employeeId;

    public void onActivate(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setUpRender() {
        Session session = request.getSession(false);
        Employee employee = (Employee)session.getAttribute("loggedInUser");
        Optional<BankDetails> bankDetails = employeeService.fetchBankDetails(employeeId);
        if (bankDetails.isPresent()) {
            populateValues(bankDetails.get());
            existingBankDetails = bankDetails.get();
        }else {
            System.out.println("Bank details for Employee are not present");
        }
    }

    public void populateValues(BankDetails bankDetails) {
            this.bankName = bankDetails.getBankName();
            this.city = bankDetails.getCity();
            this.country = bankDetails.getCountry();
            this.ifscCode = bankDetails.getIFSCCode();
            this.iban = bankDetails.getIban();
            this.branch = bankDetails.getBranchName();
    }

    public void onSuccessFromEditBankDetailsForm() {
        if (this.bankName != null && !this.bankName.equals(existingBankDetails.getBankName())) {
            existingBankDetails.setBankName(this.bankName);
        }
        if (this.branch != null && !this.bankName.equals(existingBankDetails.getBranchName())) {
            existingBankDetails.setBranchName(this.branch);
        }
        if (this.accountNumber != null && !this.accountNumber.equals(existingBankDetails.getAccountNumber())) {
            existingBankDetails.setAccountNumber(this.accountNumber);
        }
        if (this.ifscCode != null && !this.ifscCode.equals(existingBankDetails.getIFSCCode())) {
            existingBankDetails.setIFSCCode(this.ifscCode);
        }
        if (this.iban != null && !this.iban.equals(existingBankDetails.getIban())) {
            existingBankDetails.setIban(this.iban);
        }
        if (this.country != null && !this.country.equals(existingBankDetails.getCountry())) {
            existingBankDetails.setCountry(this.country);
        }
        if (this.city != null && !this.city.equals(existingBankDetails.getCity())) {
            existingBankDetails.setCity(this.city);
        }
        employeeService.updateBankDetails(existingBankDetails);
        try {
            response.sendRedirect(pageRenderLinkSource.createPageRenderLinkWithContext(EmployeeDetails.class, employeeId));
        }catch (Exception e) {
            System.out.println("Exception occurred : "+e.getMessage());
        }
    }
}

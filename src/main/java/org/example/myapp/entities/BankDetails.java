package org.example.myapp.entities;

import javax.persistence.*;

@Entity
@Table(name = "employee_bank_details")
public class BankDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,name = "bank_name")
    private String bankName;

    @Column(nullable = false,unique = true,name = "ifsc_code")
    private String IFSCCode;

    @Column(nullable = false,unique = true,name = "account_number")
    private String accountNumber;

    @Column(name = "iban")
    private String iban;

    @Column(name = "country")
    private String country;

    @Column(name = "city")
    private String city;

    @Column(name = "branch_name")
    private String branchName;

    public Long getId() {
        return id;
    }

    public String getBankName() {
        return bankName;
    }

    public String getIFSCCode() {
        return IFSCCode;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getIban() {
        return iban;
    }

    public String getCountry() {
        return country;
    }

    public String getCity() {
        return city;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public void setIFSCCode(String IFSCCode) {
        this.IFSCCode = IFSCCode;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }
}

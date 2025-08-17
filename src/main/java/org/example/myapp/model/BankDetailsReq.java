package org.example.myapp.model;

public class BankDetailsReq {

    private String bankName;

    private String IFSCCode;

    private String accountNumber;

    private String IBAN;

    private String country;

    private String city;

    private String branchName;

    public String getBankName() {
        return bankName;
    }

    public String getIFSCCode() {
        return IFSCCode;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getIBAN() {
        return IBAN;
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

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public void setIFSCCode(String IFSCCode) {
        this.IFSCCode = IFSCCode;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setIBAN(String IBAN) {
        this.IBAN = IBAN;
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

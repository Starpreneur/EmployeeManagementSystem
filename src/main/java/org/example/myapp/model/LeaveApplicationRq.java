package org.example.myapp.model;

import javax.persistence.Column;
import java.time.LocalDate;

public class LeaveApplicationRq {

    private Long employeeId;

    private LocalDate fromDate;

    private LocalDate toDate;

    private Integer numOfLeaves;

    private int leaveStatus;

    private String reason;

    private Long typeOfLeave;

    private boolean isHalfDay;

    public Long getEmployeeId() {
        return employeeId;
    }

    public LocalDate getFromDate() {
        return fromDate;
    }

    public LocalDate getToDate() {
        return toDate;
    }

    public Integer getNumOfLeaves() {
        return numOfLeaves;
    }

    public int getLeaveStatus() {
        return leaveStatus;
    }

    public String getReason() {
        return reason;
    }

    public Long getTypeOfLeave() {
        return typeOfLeave;
    }

    public boolean isHalfDay() {
        return isHalfDay;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setFromDate(LocalDate fromDate) {
        this.fromDate = fromDate;
    }

    public void setToDate(LocalDate toDate) {
        this.toDate = toDate;
    }

    public void setNumOfLeaves(Integer numOfLeaves) {
        this.numOfLeaves = numOfLeaves;
    }

    public void setLeaveStatus(int leaveStatus) {
        this.leaveStatus = leaveStatus;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setTypeOfLeave(Long typeOfLeave) {
        this.typeOfLeave = typeOfLeave;
    }

    public void setHalfDay(boolean halfDay) {
        isHalfDay = halfDay;
    }
}

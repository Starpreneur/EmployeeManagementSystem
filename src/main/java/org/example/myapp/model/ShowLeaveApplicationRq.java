package org.example.myapp.model;

public class ShowLeaveApplicationRq {

    private Long employeeId;
    private String name;
    private String leaveType;
    private String appliedOn;
    private String from;
    private String to;
    private int numOfLeaves;
    private String manager;
    private String status;
    private String reason;

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public String getAppliedOn() {
        return appliedOn;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public int getNumOfLeaves() {
        return numOfLeaves;
    }

    public String getManager() {
        return manager;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setLeaveType(String leaveType) {
        this.leaveType = leaveType;
    }

    public void setAppliedOn(String appliedOn) {
        this.appliedOn = appliedOn;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public void setNumOfLeaves(int numOfLeaves) {
        this.numOfLeaves = numOfLeaves;
    }

    public void setManager(String manager) {
        this.manager = manager;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

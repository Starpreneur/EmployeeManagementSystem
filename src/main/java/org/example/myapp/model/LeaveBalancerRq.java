package org.example.myapp.model;

public class LeaveBalancerRq {

    public int year;
    public String leaveType;

    public int getYear() {
        return year;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setLeaveType(String leaveType) {
        this.leaveType = leaveType;
    }
}

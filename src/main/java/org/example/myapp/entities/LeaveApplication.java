package org.example.myapp.entities;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name = "leave_application")
public class LeaveApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_id")
    private Long employeeId;

    @Column(name = "from_date")
    private LocalDate fromDate;

    @Column(name = "to_date")
    private LocalDate toDate;

    @Column(name = "number_of_leaves")
    private Integer numOfLeaves;

    @Column(name = "leave_status")
    private int leaveStatus;

    @Column(name = "leave_reason")
    private String reason;

    @Column(name = "type_of_leave")
    private Long typeOfLeave;

    @Column(name = "half_day")
    private boolean isHalfDay;

    @Column(name = "leave_application_date")
    private LocalDateTime appliedOn = LocalDateTime.now() ;

    @Column(name = "manager_id")
    private Long managerId;

    @Column(name = "manager_comment")
    private String managerComment;


    public Long getId() {
        return id;
    }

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

    public LocalDateTime getAppliedOn() {
        return appliedOn;
    }

    public Long getManagerId() {
        return managerId;
    }

    public String getManagerComment() {
        return managerComment;
    }

    public void setId(Long id) {
        this.id = id;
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

    public void setAppliedOn(LocalDateTime appliedOn) {
        this.appliedOn = appliedOn;
    }

    public void setManagerId(Long managerId) {
        this.managerId = managerId;
    }

    public void setManagerComment(String managerComment) {
        this.managerComment = managerComment;
    }
}

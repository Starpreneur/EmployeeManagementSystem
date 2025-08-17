package org.example.myapp.entities;

import javax.persistence.*;

@Entity
@Table(name = "leave_balance",uniqueConstraints = @UniqueConstraint(columnNames = {"employee_id","leave_type_id","year"}))
public class LeaveBalance {

    //Contains Leave balance for every Employee per year per Leave Type
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_id")
    private Long employeeId;

    @Column(name = "leave_type_id")
    private Long leaveTypeId;

    @Column(name = "year")
    private Integer year;

    @Column(name = "leave_balance")
    private Long balance;

    public Long getId() {
        return id;
    }

    public Integer getYear() {
        return year;
    }

    public Long getBalance() {
        return balance;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public Long getLeaveTypeId() {
        return leaveTypeId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public void setBalance(Long balance) {
        this.balance = balance;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setLeaveTypeId(Long leaveTypeId) {
        this.leaveTypeId = leaveTypeId;
    }
}

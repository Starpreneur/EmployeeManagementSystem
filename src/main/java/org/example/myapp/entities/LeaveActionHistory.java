package org.example.myapp.entities;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "leave_action_history")
public class LeaveActionHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "action_by")
    private Long employeeId;

    @Column(name = "leave_application_id")
    private Long leaveApplicationId;

    @Column(name = "comment")
    private String comment;

    @Column(name = "action",nullable = false)
    private String action;

    @Column(name = "last_action_time",nullable = false)
    private LocalDateTime lastActionTime;

    public Long getId() {
        return id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public Long getLeaveApplicationId() {
        return leaveApplicationId;
    }

    public String getComment() {
        return comment;
    }

    public String getAction() {
        return action;
    }

    public LocalDateTime getLastActionTime() {
        return lastActionTime;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setLeaveApplicationId(Long leaveApplicationId) {
        this.leaveApplicationId = leaveApplicationId;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setLastActionTime(LocalDateTime lastActionTime) {
        this.lastActionTime = lastActionTime;
    }
}

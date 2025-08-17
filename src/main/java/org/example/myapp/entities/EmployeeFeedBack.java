package org.example.myapp.entities;

import javax.persistence.*;

@Entity
@Table(name = "employee_feedback")
public class EmployeeFeedBack {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_id")
    private Long employeeId;

    @Column(name = "department")
    private String department;

    @Column(name = "satisfaction_remark")
    private String satisfaction;

    @Column(name = "employee_feedback")
    private String feedback;

    @Column(name = "agree_to_terms")
    private boolean agreeToTerms;

    @Column(name = "recommend")
    private boolean recommend;

    @Column(name = "satisfaction_with_working_hours")
    private boolean satisfiedWithWorkingHours;

    public Long getId() {
        return id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getDepartment() {
        return department;
    }

    public String getSatisfaction() {
        return satisfaction;
    }

    public String getFeedback() {
        return feedback;
    }

    public boolean isAgreeToTerms() {
        return agreeToTerms;
    }

    public boolean isRecommend() {
        return recommend;
    }

    public boolean isSatisfiedWithWorkingHours() {
        return satisfiedWithWorkingHours;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSatisfaction(String satisfaction) {
        this.satisfaction = satisfaction;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public void setAgreeToTerms(boolean agreeToTerms) {
        this.agreeToTerms = agreeToTerms;
    }

    public void setRecommend(boolean recommend) {
        this.recommend = recommend;
    }

    public void setSatisfiedWithWorkingHours(boolean satisfiedWithWorkingHours) {
        this.satisfiedWithWorkingHours = satisfiedWithWorkingHours;
    }
}

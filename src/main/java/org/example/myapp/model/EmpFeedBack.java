package org.example.myapp.model;

import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.beaneditor.Validate;

public class EmpFeedBack {

    private String name;

    private String department;

    private String satisfaction;

    private String feedback;

    private boolean agreeToTerms;

    private String recommend;

    private String satisfiedWithWorkingHours;

    public String getName() {
        return name;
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

    public String getRecommend() {
        return recommend;
    }

    public String getSatisfiedWithWorkingHours() {
        return satisfiedWithWorkingHours;
    }

    public void setName(String name) {
        this.name = name;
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

    public void setRecommend(String recommend) {
        this.recommend = recommend;
    }

    public void setSatisfiedWithWorkingHours(String satisfiedWithWorkingHours) {
        this.satisfiedWithWorkingHours = satisfiedWithWorkingHours;
    }
}

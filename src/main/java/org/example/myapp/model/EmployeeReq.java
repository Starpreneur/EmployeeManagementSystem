package org.example.myapp.model;

import javax.persistence.Column;
import java.time.LocalDate;
import java.util.Date;

public class EmployeeReq {

    public String employeeName;

    public int age;

    public String email;

    public String password;

    public int roleId;

    public String designation;

    public Date birthDay;

    public String gender;

    public String getEmployeeName() {
        return employeeName;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public int getRoleId() {
        return roleId;
    }

    public String getDesignation() {
        return designation;
    }

    public Date getBirthDay() {
        return birthDay;
    }

    public String getGender() {
        return gender;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setBirthDay(Date birthDay) {
        this.birthDay = birthDay;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}

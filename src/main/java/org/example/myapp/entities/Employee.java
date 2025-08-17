package org.example.myapp.entities;



import org.hibernate.annotations.Proxy;

import javax.persistence.*;
import javax.persistence.Column;
import javax.persistence.Id;
import java.time.LocalDate;


@Entity
@Proxy(lazy = false)
@Table(name = "employees")
public class Employee {

    @javax.persistence.Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long employeeId;

    @javax.persistence.Column(nullable = false)
    public String employeeName;

    @Column
    public int age;

    @javax.persistence.Column(unique = true, nullable = false)
    public String email;

    @javax.persistence.Column(nullable = false)
    public String password;

    @Column(name="role_id")
    public int roleId;

    @Column(name = "employee_designation")
    public String designation;

    @Column(name = "employee_birthday")
    public String birthDay;

    @Column(name = "employee_gender")
    public String Gender;


    public Employee() {
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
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

    public String getBirthDay() {
        return birthDay;
    }

    public String getGender() {
        return Gender;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setBirthDay(String birthDay) {
        this.birthDay = birthDay;
    }

    public void setGender(String gender) {
        Gender = gender;
    }
}

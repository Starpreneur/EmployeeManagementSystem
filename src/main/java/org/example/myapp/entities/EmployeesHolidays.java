package org.example.myapp.entities;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "employee_holidays")
public class EmployeesHolidays {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "holiday_name")
    private String holiday;

    @Column(name = "holiday_year")
    private int year;

    @Column(name = "holiday_month")
    private int month;

    @Column(name = "holiday_day")
    private int day;

    @Column(name = "description")
    private String description;

    @Column(name = "holiday_type")
    private String type;

    public Long getId() {
        return id;
    }

    public String getHoliday() {
        return holiday;
    }

    public int getYear() {
        return year;
    }

    public int getMonth() {
        return month;
    }

    public int getDay() {
        return day;
    }

    public String getDescription() {
        return description;
    }

    public String getType() {
        return type;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setHoliday(String holiday) {
        this.holiday = holiday;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setType(String type) {
        this.type = type;
    }
}

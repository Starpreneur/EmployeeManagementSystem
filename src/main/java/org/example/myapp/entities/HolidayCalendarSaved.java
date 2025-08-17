package org.example.myapp.entities;

import javax.persistence.*;

@Entity
@Table(name = "holiday_calendar_saved")
public class HolidayCalendarSaved {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "calendar_year")
    private int year;

    @Column(name = "isSaved")
    private boolean saved;

    public Long getId() {
        return id;
    }

    public int getYear() {
        return year;
    }

    public boolean isSaved() {
        return saved;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setSaved(boolean saved) {
        this.saved = saved;
    }
}

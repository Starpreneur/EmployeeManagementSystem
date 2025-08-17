package org.example.myapp.entities;

import javax.persistence.*;

@Entity
@Table(name = "leave_type")
public class LeaveType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "leave_name")
    private String name;

    @Column(name = "leave_code")
    private String code;

    @Column(name = "encashable")
    private Boolean encashable;

    @Column(name = "leave_annual_quota")
    private Long quota;

    @Column(name = "required_notice_days")
    private Long noticeDaysRequired;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public Boolean getEncashable() {
        return encashable;
    }

    public Long getQuota() {
        return quota;
    }

    public Long getNoticeDaysRequired() {
        return noticeDaysRequired;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setEncashable(Boolean encashable) {
        this.encashable = encashable;
    }

    public void setQuota(Long quota) {
        this.quota = quota;
    }

    public void setNoticeDaysRequired(Long noticeDaysRequired) {
        this.noticeDaysRequired = noticeDaysRequired;
    }
}

package org.example.myapp.Enums;

public enum TypeOfLeave {

    CASUAL_LEAVE(1L,"Casual Leave"),
    SICK_LEAVE(2L,"Sick Leave"),
    EARNED_LEAVE(3L,"Earned Leave"),
    OPTIONAL_HOLIDAY(4L,"Optional Holiday");

    private Long id;
    private String leaveName;

    TypeOfLeave(Long id,String leaveName) {
        this.id = id;
        this.leaveName = leaveName;
    }

    public Long getId() {
        return id;
    }

    public String getLeaveName() {
        return leaveName;
    }

}

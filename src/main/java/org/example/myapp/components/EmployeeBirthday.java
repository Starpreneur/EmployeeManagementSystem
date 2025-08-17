package org.example.myapp.components;

import org.apache.tapestry5.annotations.Parameter;
import org.apache.tapestry5.annotations.Property;
import org.example.myapp.util.DateUtil;

import java.time.LocalDate;

public class EmployeeBirthday {

    @Parameter(required = true)
    @Property
    private String gender;

    @Parameter(required = true)
    @Property
    private String birthDate;

    public EmployeeBirthday() {
        System.out.println("Employee Birthday Instantiated");
    }


    public boolean getIsBirthDayToday(){
        LocalDate today = LocalDate.now();
        return (birthDate != null) && today.getMonth() == DateUtil.formatStringToDate(birthDate).getMonth()
                && today.getDayOfMonth() == DateUtil.formatStringToDate(birthDate).getDayOfMonth();
    }

}

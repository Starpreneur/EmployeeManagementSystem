package org.example.myapp.util;

import org.apache.tapestry5.OptionModel;
import org.apache.tapestry5.SelectModel;
import org.apache.tapestry5.internal.OptionModelImpl;
import org.apache.tapestry5.internal.SelectModelImpl;
import org.example.myapp.Enums.LeaveStatus;
import org.example.myapp.Enums.TypeOfLeave;

import java.util.Arrays;
import java.util.List;

public class CommonUtil {

    public static Long getLeaveTypeId(String leaveType) {
        if (leaveType.equals(TypeOfLeave.CASUAL_LEAVE.getLeaveName())) {
            return TypeOfLeave.CASUAL_LEAVE.getId();
        } else if (leaveType.equals(TypeOfLeave.EARNED_LEAVE.getLeaveName())) {
            return TypeOfLeave.EARNED_LEAVE.getId();
        } else if (leaveType.equals(TypeOfLeave.SICK_LEAVE.getLeaveName())) {
            return TypeOfLeave.SICK_LEAVE.getId();
        }else {
            return TypeOfLeave.OPTIONAL_HOLIDAY.getId();
        }
    }

    public static SelectModel fetchLeaveTypes() {
        List<OptionModel> list = Arrays.asList(
                new OptionModelImpl(TypeOfLeave.CASUAL_LEAVE.getLeaveName()),
                new OptionModelImpl(TypeOfLeave.EARNED_LEAVE.getLeaveName()),
                new OptionModelImpl(TypeOfLeave.SICK_LEAVE.getLeaveName()),
                new OptionModelImpl(TypeOfLeave.OPTIONAL_HOLIDAY.getLeaveName())
        );
        return new SelectModelImpl(null,list);
    }

    public static String getLeaveTypeName(Long id) {
        if (id.equals(TypeOfLeave.CASUAL_LEAVE.getId())) {
            return TypeOfLeave.CASUAL_LEAVE.getLeaveName();
        } else if (id.equals(TypeOfLeave.SICK_LEAVE.getId())) {
            return TypeOfLeave.SICK_LEAVE.getLeaveName();
        } else if (id.equals(TypeOfLeave.EARNED_LEAVE.getId())) {
            return TypeOfLeave.EARNED_LEAVE.getLeaveName();
        }else {
            return TypeOfLeave.OPTIONAL_HOLIDAY.getLeaveName();
        }
    }

    public static String getLeaveStaus(int id) {
        if (id == LeaveStatus.PENDING.getId()) {
            return LeaveStatus.PENDING.name();
        }else if (id == LeaveStatus.APPROVED.getId()) {
            return LeaveStatus.APPROVED.name();
        }else if (id == LeaveStatus.REJECTED.getId()) {
            return LeaveStatus.REJECTED.name();
        }else {
            return LeaveStatus.CANCELLED.name();
        }
    }

}

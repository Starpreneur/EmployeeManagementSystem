package org.example.myapp.pages;

import org.apache.tapestry5.OptionModel;
import org.apache.tapestry5.SelectModel;
import org.apache.tapestry5.annotations.*;
import org.apache.tapestry5.corelib.components.Form;
import org.apache.tapestry5.corelib.components.Zone;
import org.apache.tapestry5.http.services.Response;
import org.apache.tapestry5.internal.OptionModelImpl;
import org.apache.tapestry5.internal.SelectModelImpl;
import org.apache.tapestry5.services.PageRenderLinkSource;
import org.example.myapp.Enums.LeaveStatus;
import org.example.myapp.Enums.TypeOfLeave;
import org.example.myapp.model.LeaveApplicationRq;
import org.example.myapp.services.EmployeeService;
import org.example.myapp.util.CommonUtil;
import org.example.myapp.util.DateUtil;

import javax.inject.Inject;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Import(stylesheet = "context:css/LeaveApplication.css")
public class LeaveApplicationPage {

    @Property
    private Date fromDate;

    @Property
    private Date toDate;

    @Property
    private String reason;

    @Property
    private String typeOfLeave;

    @Property
    private boolean halfDay;

    @Property
    private Long numOfLeavesLeft;

    @Property
    @InjectComponent
    private Zone leaveZone;

    @InjectComponent
    private Form leaveForm;

    @Inject
    private EmployeeService employeeService;

    @Property
    private boolean exceedNumOfLeaves;

    @Property
    private boolean isDateBeforeToday;

    @Persist
    @Property
    private Long employeeId;

    @Inject
    private Response response;

    @Inject
    private PageRenderLinkSource pageRenderLinkSource;

    public void onActivate(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void onValidateFromLeaveForm() {
        if (fromDate != null && fromDate.before(DateUtil.getTodayDate())) {
            leaveForm.recordError("From Date cannot be before today");
        }
        if (toDate != null && toDate.before(DateUtil.getTodayDate())) {
            leaveForm.recordError("To Date cannot be before today");
        }
        if (fromDate != null && toDate != null && !fromDate.before(toDate)) {
            leaveForm.recordError("fromDate should be before toDate");
        }
        if (fromDate != null && toDate != null && DateUtil.getNumberOfDays(fromDate,toDate) > this.numOfLeavesLeft) {
            leaveForm.recordError("Number of leaves left are lesser than asked for");
        }
        if (reason == null || reason.isEmpty()) {
            leaveForm.recordError("Reason cannot be empty");
        }
    }

    public void onSuccessFromLeaveForm() {
        LeaveApplicationRq leaveApplicationRq = new LeaveApplicationRq();
        buildLeaveApplicationRequest(leaveApplicationRq);
        boolean saved = employeeService.saveLeaveApplication(leaveApplicationRq);
        if (!saved) {
            try {
                response.sendRedirect(pageRenderLinkSource.createPageRenderLinkWithContext(FailurePage.class));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }

    public void buildLeaveApplicationRequest(LeaveApplicationRq leaveApplicationRq) {
        leaveApplicationRq.setLeaveStatus(LeaveStatus.PENDING.getId());
        leaveApplicationRq.setNumOfLeaves((DateUtil.getNumberOfDays(this.fromDate,this.toDate)).intValue());
        leaveApplicationRq.setTypeOfLeave(CommonUtil.getLeaveTypeId(this.typeOfLeave));
        leaveApplicationRq.setFromDate(DateUtil.toLocalDate(this.fromDate));
        leaveApplicationRq.setToDate(DateUtil.toLocalDate(this.toDate));
        leaveApplicationRq.setReason(this.reason);
        leaveApplicationRq.setHalfDay(this.halfDay);
        leaveApplicationRq.setEmployeeId(this.employeeId);
    }


    public SelectModel getLeaveTypeModel() {
        List<OptionModel> options = Arrays.asList(
                new OptionModelImpl(TypeOfLeave.CASUAL_LEAVE.getLeaveName()),
                new OptionModelImpl(TypeOfLeave.EARNED_LEAVE.getLeaveName()),
                new OptionModelImpl(TypeOfLeave.SICK_LEAVE.getLeaveName()),
                new OptionModelImpl(TypeOfLeave.OPTIONAL_HOLIDAY.getLeaveName())
        );
        return new SelectModelImpl(null,options);
    }

    public Object onValueChangedFromTypeOfLeave(String typeOfLeave) {
        this.typeOfLeave = typeOfLeave;
        this.numOfLeavesLeft = employeeService.getNumberOfLeavesLeftByTypeAndYearForEmployee(employeeId,2025,typeOfLeave);
        return leaveZone;
    }

    public Object calculateLeaveDays(Date fromDate,Date toDate) {
        if (fromDate != null && toDate != null && this.numOfLeavesLeft >= 0) {
            long numOfDaysRequested = DateUtil.getNumberOfDays(fromDate,toDate);
            if (numOfDaysRequested > numOfLeavesLeft) {
                this.exceedNumOfLeaves = true;
            }else {
                this.exceedNumOfLeaves = false;
            }
        }
        return leaveZone;
    }

}

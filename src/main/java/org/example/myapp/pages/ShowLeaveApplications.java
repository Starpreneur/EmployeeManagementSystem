package org.example.myapp.pages;

import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.example.myapp.entities.LeaveApplication;
import org.example.myapp.model.ShowLeaveApplicationRq;
import org.example.myapp.services.AdminServices;
import org.example.myapp.services.EmployeeService;
import org.example.myapp.util.CommonUtil;

import java.util.ArrayList;
import java.util.List;

@Import(stylesheet = "context:css/showLeaveApplications.css")
public class ShowLeaveApplications {


    @Inject
    private AdminServices adminServices;

    @Property
    private List<LeaveApplication> leaveApplications;

    @Inject
    private EmployeeService employeeService;

    @Property
    private List<ShowLeaveApplicationRq> showLeaveApplicationsRq;

    @Property
    private ShowLeaveApplicationRq leaveApplication;

    private void setupRender() {
        leaveApplications = adminServices.fetchLeaveApplications();
        this.showLeaveApplicationsRq  = new ArrayList<>();
        buildLeaveApplication(this.showLeaveApplicationsRq,leaveApplications);
    }

    private void buildLeaveApplication(List<ShowLeaveApplicationRq> showLeaveApplicationRqList,List<LeaveApplication> leaveApplications) {
        for (LeaveApplication leaveApplication : leaveApplications) {
            ShowLeaveApplicationRq showLeaveApplicationRq = new ShowLeaveApplicationRq();
            showLeaveApplicationRq.setAppliedOn(leaveApplication.getAppliedOn().toString());
            showLeaveApplicationRq.setLeaveType(CommonUtil.getLeaveTypeName(leaveApplication.getTypeOfLeave()));
            showLeaveApplicationRq.setNumOfLeaves(leaveApplication.getNumOfLeaves());
            showLeaveApplicationRq.setFrom(leaveApplication.getFromDate().toString());
            showLeaveApplicationRq.setTo(leaveApplication.getToDate().toString());
            showLeaveApplicationRq.setEmployeeId(leaveApplication.getEmployeeId());
            showLeaveApplicationRq.setName(employeeService.findEmployeeById(leaveApplication.getEmployeeId()).getEmployeeName());
            showLeaveApplicationRq.setReason(leaveApplication.getReason());
            showLeaveApplicationRq.setStatus(CommonUtil.getLeaveStaus(leaveApplication.getLeaveStatus()));
            showLeaveApplicationRqList.add(showLeaveApplicationRq);
        }

    }
}

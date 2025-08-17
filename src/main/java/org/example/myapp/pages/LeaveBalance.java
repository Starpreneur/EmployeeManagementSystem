package org.example.myapp.pages;

import org.apache.tapestry5.SelectModel;
import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.InjectComponent;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.corelib.components.Form;
import org.apache.tapestry5.http.services.Response;
import org.apache.tapestry5.services.PageRenderLinkSource;
import org.example.myapp.services.AdminServices;
import org.example.myapp.util.CommonUtil;

import javax.inject.Inject;
import java.io.IOException;
import java.time.LocalDateTime;

@Import(stylesheet = "context:css/LeaveBalance.css")
public class LeaveBalance {

    @Property
    private int year;

    @Property
    private String leaveType;

    @InjectComponent
    private Form leaveBalanceForm;

    @Inject
    private AdminServices adminServices;

    @Inject
    private Response response;

    @Inject
    private PageRenderLinkSource pageRenderLinkSource;

    public void onValidateFromLeaveBalanceForm() {
        if (this.year < LocalDateTime.now().getYear()) {
            leaveBalanceForm.recordError("Year cannot be before present year");
        }
    }

    public void onSuccessFromLeaveBalanceForm() {
        if (adminServices.createLeaveBalancesForEmployeesForYearAndLeaveType(this.year,this.leaveType)) {
            System.out.println("Leave balance saved for year +"+this.year+"and leave type "+this.leaveType);
            try {
                response.sendRedirect(pageRenderLinkSource.createPageRenderLinkWithContext(Index.class));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public SelectModel getLeaveTypes() {
       return CommonUtil.fetchLeaveTypes();
    }

}

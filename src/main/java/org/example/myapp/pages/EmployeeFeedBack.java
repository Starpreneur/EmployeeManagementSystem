package org.example.myapp.pages;

import org.apache.tapestry5.OptionModel;
import org.apache.tapestry5.SelectModel;
import org.apache.tapestry5.annotations.Import;
import org.apache.tapestry5.annotations.InjectComponent;
import org.apache.tapestry5.annotations.Persist;
import org.apache.tapestry5.annotations.Property;
import org.apache.tapestry5.beaneditor.Validate;
import org.apache.tapestry5.corelib.components.Form;
import org.apache.tapestry5.corelib.components.TextArea;
import org.apache.tapestry5.corelib.components.TextField;
import org.apache.tapestry5.corelib.components.Zone;
import org.apache.tapestry5.http.services.Request;
import org.apache.tapestry5.internal.OptionModelImpl;
import org.apache.tapestry5.internal.SelectModelImpl;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.example.myapp.entities.Employee;
import org.example.myapp.model.EmpFeedBack;
import org.example.myapp.services.EmployeeService;

import java.util.Arrays;
import java.util.List;

@Import(stylesheet = "context:css/FeedBackForm.css")
public class EmployeeFeedBack {

    @Property
    private String name;

    @Property
    private String department;

    @Property
    @Validate("required")
    private String satisfaction;

    @Property
    @Validate("required,minLength=10")
    private String feedback;

    @Property
    private boolean agreeToTerms;

    @Property
    private boolean submitted;

    @Property
    private String recommend;

    @Property
    private String satisfiedWithWorkingHours;

    @InjectComponent
    private TextField nameField;

    @InjectComponent
    private TextArea feedBackField;

    @InjectComponent
    private Zone feedBackZone;

    @InjectComponent
    private Form feedBackForm;

    @Inject
    private EmployeeService employeeService;

    @Inject
    private Request request;

    private Employee employee ;

    public void onActivate() {
         employee = (Employee)request.getSession(false).getAttribute("loggedInUser");
    }

    public void onValidateFromFeedBackForm() {
        if (!agreeToTerms){
            feedBackForm.recordError("You must agree to terms before submitting");
        }
    }

    public Object onSuccessFromFeedBackForm() {
        EmpFeedBack empFeedBack = new EmpFeedBack();
        buildFeedBack(empFeedBack);
        submitted = employeeService.feedBackSubmitted(empFeedBack,employee.getEmployeeId());
        return feedBackZone.getBody();
    }

    public void buildFeedBack(EmpFeedBack empFeedBack) {
        empFeedBack.setName(this.name);
        empFeedBack.setDepartment(this.department);
        empFeedBack.setFeedback(this.feedback);
        empFeedBack.setRecommend(this.recommend);
        empFeedBack.setAgreeToTerms(this.agreeToTerms);
        empFeedBack.setSatisfaction(this.satisfaction);
        empFeedBack.setSatisfiedWithWorkingHours(this.satisfiedWithWorkingHours);
    }

    public SelectModel getSatisfactionModel() {
        List<OptionModel> options = Arrays.asList(
                new OptionModelImpl("Very Satisfied", "5"),
                new OptionModelImpl("Satisfied", "4"),
                new OptionModelImpl("Neutral", "3"),
                new OptionModelImpl("Unsatisfied", "2"),
                new OptionModelImpl("Very Unsatisfied", "1")
        );
        return new SelectModelImpl(null, options);
    }

    public SelectModel getDepartmentModel() {
        List<OptionModel> deptList = Arrays.asList(
                new OptionModelImpl("Information Technology", "IT"),
                new OptionModelImpl("Engineering", "Engineering"),
                new OptionModelImpl("Business Analyst", "BA"),
                new OptionModelImpl("Human Resource", "HR"),
                new OptionModelImpl("Marketing", "Marketing")
        );
        return new SelectModelImpl(null, deptList);
    }
}

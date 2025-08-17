package org.example.myapp.components;


import org.apache.tapestry5.ComponentResources;
import org.apache.tapestry5.annotations.*;
import org.apache.tapestry5.corelib.components.Zone;
import org.apache.tapestry5.ioc.annotations.Inject;
import org.apache.tapestry5.services.ajax.AjaxResponseRenderer;
import org.example.myapp.services.EmployeeService;

@SupportsInformalParameters
public class PromoteEmployee {


    @Parameter
    private Long employeeId;

    @Inject
    private EmployeeService employeeService;

    @Inject
    private ComponentResources componentResources;

    @Component(id="promoteZone")
    private Zone promoteZone;

    @Inject
    private AjaxResponseRenderer ajaxResponseRenderer;

    public Object onPromote(){
       String newDesignation =  employeeService.promoteEmployee(employeeId);
       componentResources.triggerEvent("EmployeePromoted",new Object[]{newDesignation},null);
       return promoteZone;
    }

}

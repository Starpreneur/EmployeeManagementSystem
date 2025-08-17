package org.example.myapp.services;

import org.example.myapp.entities.BankDetails;
import org.example.myapp.entities.Employee;
import org.example.myapp.model.BankDetailsReq;
import org.example.myapp.model.EmpFeedBack;
import org.example.myapp.model.EmployeeReq;
import org.example.myapp.model.LeaveApplicationRq;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

public interface EmployeeService {

    public boolean authenticate(String email, String password, AtomicReference<Employee> employee);

    public Optional<Employee> findEmployeeByEmail(String email);

    public Optional<Long> saveEmployee(EmployeeReq employee);

    public List<Employee> findAllEmployees();

    public Optional<Employee> findByName(String name);

    public Employee findEmployeeById(Long id);

    public Optional<String> getRoleName(Employee employee);

    public int getRoleId(String roleName);

    public void updateEmployee(Employee updated);

    public String getEmployeeImage(Long employeeId);

    public String promoteEmployee(Long employeeId);

    public List<Employee> searchEmployees(String query);

    public List<String> findEmployeeNamesStartingWith(String query);

    public Optional<Long> saveEmployeeBankDetails(BankDetailsReq bankDetailsReq);

    public Optional<Long> saveEmployeeAndBankDetails(EmployeeReq employeeReq,BankDetailsReq bankDetailsReq);

    public Optional<BankDetails> fetchBankDetails(Long employeeId);

    public void updateBankDetails(BankDetails bankDetails);

    public Long getNumberOfLeavesLeftByTypeAndYearForEmployee(Long employeeId,Integer year,String typeOfLeave);

    public boolean saveLeaveApplication(LeaveApplicationRq leaveApplicationRq);

    public boolean feedBackSubmitted(EmpFeedBack empFeedBack,Long empId);

}

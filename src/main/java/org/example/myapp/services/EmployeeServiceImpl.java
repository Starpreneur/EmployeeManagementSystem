package org.example.myapp.services;

import org.example.myapp.dao.EmployeeRep.EmployeeDAO;
import org.example.myapp.entities.*;
import org.example.myapp.model.BankDetailsReq;
import org.example.myapp.model.EmpFeedBack;
import org.example.myapp.model.EmployeeReq;
import org.example.myapp.model.LeaveApplicationRq;
import org.example.myapp.util.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

@Service("employeeService")
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeDAO employeeDAO;


    @Override
    public boolean authenticate(String email, String password, AtomicReference<Employee> employeeRetrieved) {
        Optional<Employee> optionalEmployee = employeeDAO.findByEmail(email);
        optionalEmployee.ifPresent(employeeRetrieved::set);
        return optionalEmployee.map(employee -> employee.getPassword().equals(password)).orElse(false);
    }

    @Override
    public Optional<Employee> findEmployeeByEmail(String email) {
        return employeeDAO.findByEmail(email);
    }

    @Override
    public Optional<Long> saveEmployee(EmployeeReq employeeDetails) {
        System.out.println("In Employee Service");
        Employee employee = new Employee();
        formEmployee(employee,employeeDetails);
        return employeeDAO.saveEmployee(employee);
    }

    public void formEmployee(Employee employee,EmployeeReq req){
        employee.setEmployeeName(req.getEmployeeName());
        employee.setEmail(req.getEmail());
        employee.setAge(req.getAge());
        employee.setPassword(req.getPassword());
        employee.setDesignation(req.getDesignation());
        employee.setBirthDay(DateUtil.formatDateToString(req.getBirthDay()));
        employee.setGender(req.getGender());
    }

    @Override
    public List<Employee> findAllEmployees() {
        List<Employee> employeeList = new ArrayList<>();
        employeeDAO.findAllEmployees().stream()
                .forEach(employee -> {
                    Employee emp = new Employee();
                    emp.setEmployeeId(employee.getEmployeeId());
                    emp.setEmployeeName(employee.getEmployeeName());
                    emp.setDesignation(employee.getDesignation());
                    emp.setAge(employee.getAge());
                    emp.setGender(employee.getGender());
                    emp.setEmail(employee.getEmail());
                    emp.setBirthDay(employee.getBirthDay());
                    employeeList.add(emp);
                });
        return employeeList;
    }

    @Override
    public Optional<Employee> findByName(String name) {
        Optional<Employee> employee = Optional.ofNullable(employeeDAO.findByName(name));
        return employee;
    }

    @Override
    public Employee findEmployeeById(Long id) {
        return employeeDAO.findById(id).orElse(null);
    }

    @Override
    public Optional<String> getRoleName(Employee employee) {
        String roleName = "";
        if (employee == null){
            return Optional.empty();
        }
        roleName = employeeDAO.getRoleName(employee);
        if (roleName.isEmpty()){
            return Optional.empty();
        }
        return Optional.of(roleName);
    }

    @Override
    public int getRoleId(String roleName) {
        return employeeDAO.getRoleId(roleName);
    }

    @Override
    public void updateEmployee(Employee updated) {
        if (updated != null) {
            employeeDAO.updateEmployee(updated);
        }
    }

    @Override
    public String getEmployeeImage(Long employeeId) {
        Optional<String> imagePath = employeeDAO.getEmployeeImage(employeeId);
        return imagePath.orElse(null);
    }

    @Override
    public String promoteEmployee(Long employeeId) {
        Optional<Employee> employee = employeeDAO.findById(employeeId);
        Employee employee1=null;
        if (employee.isPresent()){
         employee1 = employee.get();
         employee1.setDesignation("Manager");
         employeeDAO.promoteEmployee(employee1);
         return "Manager";
        }else{
            return "Unknown";
        }
    }

    @Override
    public List<Employee> searchEmployees(String query) {
        return employeeDAO.searchEmployees(query);
    }

    @Override
    public List<String> findEmployeeNamesStartingWith(String query) {
        return employeeDAO.findEmployeeStartingWith(query);
    }

    @Override
    public Optional<Long> saveEmployeeBankDetails(BankDetailsReq bankDetailsReq) {
        BankDetails bankDetails = new BankDetails();
        buildBankDetails(bankDetailsReq,bankDetails);
        return employeeDAO.saveEmployeeBankDetails(bankDetails);
    }

    public void buildBankDetails(BankDetailsReq bankDetailsReq,BankDetails bankDetails) {
        bankDetails.setBankName(bankDetailsReq.getBankName());
        bankDetails.setCity(bankDetailsReq.getCity());
        bankDetails.setIban(bankDetailsReq.getIBAN());
        bankDetails.setCountry(bankDetailsReq.getCountry());
        bankDetails.setAccountNumber(bankDetailsReq.getAccountNumber());
        bankDetails.setIFSCCode(bankDetailsReq.getIFSCCode());
        bankDetails.setBranchName(bankDetailsReq.getBranchName());
    }

    @Override
    @Transactional
    public Optional<Long> saveEmployeeAndBankDetails(EmployeeReq employeeReq,BankDetailsReq bankDetailsReq) {
        Employee employee = new Employee();
        BankDetails bankDetails = new BankDetails();
        formEmployee(employee,employeeReq);
        buildBankDetails(bankDetailsReq,bankDetails);
        Long empId = employeeDAO.saveEmployeeWithOutTransaction(employee).orElse(null);
        Long bankDetailsId = employeeDAO.saveEmployeeBankDetails(bankDetails).orElse(null);
        employeeDAO.saveEmployeeBankMapping(empId,bankDetailsId);
        return  Optional.ofNullable(empId);
    }

    @Override
    public Optional<BankDetails> fetchBankDetails(Long employeeId) {
        return employeeDAO.fetchBankDetails(employeeId);
    }

    @Override
    public void updateBankDetails(BankDetails bankDetails) {
        if (bankDetails != null) {
            employeeDAO.updateBankDetails(bankDetails);
        }
    }

    @Override
    public Long getNumberOfLeavesLeftByTypeAndYearForEmployee(Long employeeId, Integer year, String typeOfLeave) {
        Optional<LeaveBalance> leaveBalance = employeeDAO.getNumberOfLeavesByTypeAndYearForEmployee(employeeId,year,typeOfLeave);
        if (leaveBalance.isPresent()) {
            return leaveBalance.get().getBalance();
        }
        return 0L;
    }

    @Override
    public boolean saveLeaveApplication(LeaveApplicationRq leaveApplicationRq) {
        LeaveApplication leaveApplication = new LeaveApplication();
        buildLeaveApplication(leaveApplication,leaveApplicationRq);
        Long leaveApplicationId = employeeDAO.saveLeaveApplication(leaveApplication).orElse(null);
        if (leaveApplicationId == null) {
            return false;
        }
        LeaveActionHistory leaveActionHistory = new LeaveActionHistory();
        buildLeaveActionHistory(leaveActionHistory,leaveApplication);
        Long leaveActionHistoryId = employeeDAO.saveLeaveActionHistory(leaveActionHistory).orElse(null);
        if (leaveActionHistoryId == null) {
            return false;
        }
        return true;
    }

    public void buildLeaveApplication(LeaveApplication leaveApplication,LeaveApplicationRq leaveApplicationRq) {
        leaveApplication.setLeaveStatus(leaveApplicationRq.getLeaveStatus());
        leaveApplication.setEmployeeId(leaveApplicationRq.getEmployeeId());
        leaveApplication.setNumOfLeaves(leaveApplicationRq.getNumOfLeaves());
        leaveApplication.setLeaveStatus(leaveApplicationRq.getLeaveStatus());
        leaveApplication.setTypeOfLeave(leaveApplicationRq.getTypeOfLeave());
        leaveApplication.setAppliedOn(LocalDateTime.now());
        leaveApplication.setHalfDay(leaveApplicationRq.isHalfDay());
        leaveApplication.setFromDate(leaveApplicationRq.getFromDate());
        leaveApplication.setToDate(leaveApplicationRq.getToDate());
        leaveApplication.setReason(leaveApplicationRq.getReason());
        //setManagerId to be done
    }

    public void buildLeaveActionHistory(LeaveActionHistory leaveActionHistory,LeaveApplication leaveApplication) {
        leaveActionHistory.setAction("Applied");
        leaveActionHistory.setEmployeeId(leaveApplication.getEmployeeId());
        leaveActionHistory.setLeaveApplicationId(leaveApplication.getId());
        leaveActionHistory.setLastActionTime(leaveApplication.getAppliedOn());
        leaveActionHistory.setComment(leaveApplication.getReason());
    }

    @Override
    public boolean feedBackSubmitted(EmpFeedBack empFeedBack,Long empId) {
        EmployeeFeedBack employeeFeedBack = new EmployeeFeedBack();
        buildFeedBack(empFeedBack,employeeFeedBack,empId);
        Long id = employeeDAO.saveEmployeeFeedBack(employeeFeedBack).orElse(null);
        return id != null;
    }

    public void buildFeedBack(EmpFeedBack empFeedBack,EmployeeFeedBack employeeFeedBack,Long empId) {
        employeeFeedBack.setEmployeeId(empId);
        employeeFeedBack.setFeedback(empFeedBack.getFeedback());
        employeeFeedBack.setDepartment(empFeedBack.getDepartment());
        employeeFeedBack.setAgreeToTerms(empFeedBack.isAgreeToTerms());
        if ((empFeedBack.getRecommend().equalsIgnoreCase("Yes"))) {
            employeeFeedBack.setRecommend(true);
        }else {
            employeeFeedBack.setRecommend(false);
        }
        employeeFeedBack.setSatisfaction(empFeedBack.getSatisfaction());
        if (empFeedBack.getSatisfiedWithWorkingHours().equalsIgnoreCase("Yes")) {
            employeeFeedBack.setSatisfiedWithWorkingHours(true);
        }else {
            employeeFeedBack.setSatisfiedWithWorkingHours(false);
       }
    }
}

package org.example.myapp.dao.EmployeeRep;

import org.example.myapp.entities.*;

import java.util.List;
import java.util.Optional;

public interface EmployeeDAO {

    Optional<Employee> findByEmail(String email);

    Optional<Long> saveEmployee(Employee employee);

    List<Employee> findAllEmployees();

    Employee findByName(String name);

    Optional<Employee> findById(Long id);

    String getRoleName(Employee employee);

    int getRoleId(String roleName);

    void updateEmployee(Employee updated);

    Optional<String> getEmployeeImage(Long employeeId);

    void promoteEmployee(Employee updated);

    List<Employee> searchEmployees(String query);

    List<String> findEmployeeStartingWith(String query);

    Optional<Long> saveEmployeeBankDetails(BankDetails bankDetails);

    Optional<Long> saveEmployeeBankMapping(Long employeeId,Long bankDetailsId);

    Optional<Long> saveEmployeeWithOutTransaction(Employee employee);

    Optional<Long> saveBankDetailsWithOutTransaction(BankDetails bankDetails);

    Optional<BankDetails> fetchBankDetails(Long employeeId);

    void updateBankDetails(BankDetails bankDetails);

    Optional<LeaveBalance> getNumberOfLeavesByTypeAndYearForEmployee(Long employeeId, int year, String typeOfLeave);

    Optional<Long> saveLeaveApplication(LeaveApplication leaveApplication);

    Optional<Long> saveLeaveActionHistory(LeaveActionHistory leaveActionHistory);

    Optional<Long> saveEmployeeFeedBack(EmployeeFeedBack employeeFeedBack);

 }

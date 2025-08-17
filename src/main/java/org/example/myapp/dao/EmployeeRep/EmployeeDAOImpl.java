package org.example.myapp.dao.EmployeeRep;

import org.example.myapp.entities.*;
import org.example.myapp.util.CommonUtil;
import org.hibernate.*;

import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


import javax.persistence.Id;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public Optional<Employee> findByEmail(String email) {
        Session session = null;
        Employee employee = null;
        try {
            session = sessionFactory.openSession();
            Query query = session.createQuery("From Employee e Where e.email=:email");
            query.setParameter("email", email);
            employee = (Employee) query.uniqueResult();
            return Optional.ofNullable(employee);
        }catch (Exception e){
            System.out.println(e.getMessage());
            return Optional.ofNullable(employee);
        }finally {
            if (session != null){
                session.close();
            }
        }
    }

    @Override
    public Optional<Long> saveEmployee(Employee employee){
        Session session = null;
        Long id = null;
        Transaction transaction = null;
        try {
            System.out.println("In Employee DAO");
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            id = (Long) session.save(employee);
            transaction.commit();
            return Optional.ofNullable(id);
        }catch (Exception e){
            if (transaction != null){
                transaction.rollback();
            }
            System.out.println(e.getMessage());
            return Optional.ofNullable(id);
        }finally {
            if (session != null){
                session.close();
            }
        }
    }

    @Override
    public Optional<Long> saveEmployeeWithOutTransaction(Employee employee) {
        try{
            Long id = (Long) sessionFactory.getCurrentSession().save(employee);
            return Optional.ofNullable(id);
        }catch (Exception e){
            return Optional.empty();
        }
    }

    @Override
    public Optional<Long> saveBankDetailsWithOutTransaction(BankDetails bankDetails) {
        try{
            Long id = (Long) sessionFactory.getCurrentSession().save(bankDetails);
            return Optional.ofNullable(id);
        }catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<BankDetails> fetchBankDetails(Long employeeId) {
        Session session = null;
        BankDetails bankDetails = null;
        Criteria criteria = null;
        try {
            Long bankDetailsId = null;
            Optional<EmployeeBankDetails> employeeBankDetails = fetchEmployeeBankMapping(employeeId);
            if (employeeBankDetails.isPresent()) {
                bankDetailsId = employeeBankDetails.get().getBankDetailsId();
                session = sessionFactory.openSession();
                criteria = session.createCriteria(BankDetails.class);
                criteria.add(Restrictions.eq("id", bankDetailsId));
                bankDetails = (BankDetails) criteria.uniqueResult();
            }
            return Optional.ofNullable(bankDetails);
        }catch (Exception e) {
            System.out.println("Bank Details are not present");
            return Optional.empty();
        }
    }

    @Override
    public void updateBankDetails(BankDetails bankDetails) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            session.update(bankDetails);
            transaction.commit();
        }catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
        }finally {
            if (session != null) {
                session.close();
            }
        }
    }

    @Override
    public Optional<LeaveBalance> getNumberOfLeavesByTypeAndYearForEmployee(Long employeeId, int year, String typeOfLeave) {
        Session session = null;
        Criteria criteria = null;
        LeaveBalance leaveBalance = null;
        try {
            session = sessionFactory.openSession();
            criteria = session.createCriteria(LeaveBalance.class);
            criteria.add(Restrictions.eq("employeeId",employeeId));
            criteria.add(Restrictions.eq("year",year));
            criteria.add(Restrictions.eq("leaveTypeId", CommonUtil.getLeaveTypeId(typeOfLeave)));
            return Optional.ofNullable((LeaveBalance) criteria.uniqueResult());
        }catch (Exception e) {
            return Optional.empty();
        }

    }

    @Override
    public Optional<Long> saveLeaveApplication(LeaveApplication leaveApplication) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            Long id = (Long) session.save(leaveApplication);
            transaction.commit();
            return Optional.ofNullable(id);
        }catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("Exception : "+e.getMessage());
        }finally {
            if (session != null) {
                session.close();
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<Long> saveLeaveActionHistory(LeaveActionHistory leaveActionHistory) {
        Session session = null;
        Transaction transaction = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            Long id = (Long) session.save(leaveActionHistory);
            transaction.commit();
            return Optional.ofNullable(id);
        }catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("Exception : "+e.getMessage());
        }finally {
            if (session != null) {
                session.close();
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<Long> saveEmployeeFeedBack(EmployeeFeedBack employeeFeedBack) {
        Session session = null;
        Transaction transaction = null;
        Long id = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            id = (Long) session.save(employeeFeedBack);
            transaction.commit();
        }catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("Exception occurred : "+e.getMessage());
        }finally {
            if (session != null) {
                session.close();
            }
        }
        return Optional.ofNullable(id);
    }

    public Optional<EmployeeBankDetails> fetchEmployeeBankMapping(Long employeeId) {
       Session session = null;
       EmployeeBankDetails employeeBankDetails = null;
       try {
           session = sessionFactory.openSession();
           Query query = session.createSQLQuery("select * from employee_BankDetails eb where eb.employee_id=:employeeId").addEntity(EmployeeBankDetails.class);
           query.setParameter("employeeId",employeeId);
           employeeBankDetails = (EmployeeBankDetails) query.uniqueResult();
           return Optional.ofNullable(employeeBankDetails);
       }catch (Exception e) {
           System.out.println("No bank Employee mappig found");
           return Optional.empty();
       }
    }

    @Override
    public List<Employee> findAllEmployees() {
        Session session = null;
        List<Employee> employeeList = new ArrayList<>();
        try{
            session = sessionFactory.openSession();
            Query query = session.createQuery("From Employee");
            employeeList = (List<Employee>) query.list();
            return employeeList;
        }catch (Exception e){
            System.out.println(e.getMessage());
            return employeeList;
        }finally {
            if (session != null){
                session.close();
            }
        }
    }

    @Override
    public Employee findByName(String name) {
        Session session = null;
        Criteria criteria = null;
        Employee employee = null;
        try{
            session = sessionFactory.openSession();
            criteria = session.createCriteria(Employee.class);
            criteria.add(Restrictions.eq("employeeName",name));
            employee = (Employee) criteria.uniqueResult();
        }catch (Exception e) {
            if (session != null) {
                session.close();
            }
            System.out.println("Exception occurred : "+e.getMessage());
        }
        return employee;
    }

    @Override
    public Optional<Employee> findById(Long id) {
        Session session = null;
        Employee employee = null;
        try{
            session = sessionFactory.openSession();
            Query query = session.createQuery("From Employee e Where e.employeeId=:id");
            query.setParameter("id",id);
            employee = (Employee) query.uniqueResult();
            return Optional.ofNullable(employee);
        }catch (Exception e){
            System.out.println(e.getMessage());
            return Optional.ofNullable(employee);
        }finally {
            if (session != null){
                session.close();
            }
        }
    }

    @Override
    public String getRoleName(Employee employee) {
        Session session = null;
        String roleName = "";
        int roleId = employee.getRoleId();
        try{
            session = sessionFactory.openSession();
            Query query = session.createSQLQuery("Select r.role_name From roles r Where r.role_id=:roleId");
            query.setParameter("roleId",roleId);
            roleName = (String) query.uniqueResult();
            return roleName;
        }catch (Exception e){
            System.out.println(e.getMessage());
            return roleName;
        }finally {
            if (session != null){
                session.close();
            }
        }
    }

    @Override
    public int getRoleId(String roleName) {
        Session session = null;
        int roleId=2;
        try{
            session = sessionFactory.openSession();
            Query query = session.createSQLQuery("Select r.role_id From roles r Where r.role_name=:roleName");
            query.setParameter("roleName",roleName);
            roleId = (int)query.uniqueResult();
            return roleId;
        }catch (Exception e){
          System.out.println(e.getMessage());
        }
        return roleId;
    }

    @Override
    public void updateEmployee(Employee updated) {
        Session session = null;
        Transaction transaction = null;
        try{
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            session.update(updated);
            transaction.commit();
        }catch (Exception e){
            if (transaction != null){
                transaction.rollback();
            }
            System.out.println(e.getMessage());
        }finally {
            if (session != null){
                session.close();
            }
        }
    }

    @Override
    public Optional<String> getEmployeeImage(Long employeeId) {
        Session session = null;
        String image = null;
        try{
            session = sessionFactory.openSession();
            Query query = session.createSQLQuery("Select ei.image_path from employee_image ei Where ei.employee_id=:employeeId");
            query.setParameter("employeeId",employeeId);
            image = (String) query.uniqueResult();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            if (session != null){
                session.close();
            }
        }
        return Optional.ofNullable(image);
    }

    @Override
    public void promoteEmployee(Employee employee) {
        Session session = null;
        Transaction transaction = null;
        try{
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            session.update(employee);
            transaction.commit();
        }catch (Exception e){
           if (transaction != null){
               transaction.rollback();
           }
           System.out.println(e.getMessage());
        }finally {
            if (session != null){
                session.close();
            }
        }
    }

    @Override
    public List<Employee> searchEmployees(String query) {
        Session session = null;
        List<Employee> list = new ArrayList<>();
        try{
            session = sessionFactory.openSession();
            Query query1 = session.createSQLQuery(
                            "SELECT * FROM employees WHERE employee_documents @@ to_tsquery(:query)")
                    .addEntity(Employee.class);
            query1.setParameter("query",query);
            list = (List<Employee>) query1.list();
             return list;
        }catch (Exception e){
            System.out.println(e.getMessage());
            return list;
        }finally {
            if (session != null){
                session.close();
            }
        }
    }

    @Override
    public List<String> findEmployeeStartingWith(String query) {
        Session session = null;
        List<String> list = new ArrayList<>();
        try{
            session = sessionFactory.openSession();
            Query query1 = session.createSQLQuery("SELECT e.employeename FROM employees e WHERE LOWER(e.employeename) LIKE :query");
            query1.setParameter("query",query+"%");
            list = (List<String>) query1.list();
            return list;
        }catch (Exception e){
            System.out.println(e.getMessage());
            return list;
        }finally {
            if (session != null){
                session.close();
            }
        }
    }

    @Override
    public Optional<Long> saveEmployeeBankDetails(BankDetails bankDetails) {
       Session session = null;
       Transaction transaction = null;
       Long id = null;
       try {
           session = sessionFactory.openSession();
           transaction = session.beginTransaction();
           id = (Long)session.save(bankDetails);
           transaction.commit();
           return Optional.ofNullable(id);
       }catch (Exception e) {
           if (transaction == null) {
               transaction.rollback();
           }
           System.out.println("Transaction rolledback");
           return Optional.ofNullable(id);
       }
    }

    @Override
    public Optional<Long> saveEmployeeBankMapping(Long employeeId, Long bankDetailsId) {
        EmployeeBankDetails employeeBankDetails = new EmployeeBankDetails();
        Long id = null;
        try {
            buildEmployeeBankMapping(employeeBankDetails,employeeId,bankDetailsId);
            id = (Long) sessionFactory.getCurrentSession().save(employeeBankDetails);
            return Optional.ofNullable(id);
        }catch (Exception e) {
            System.out.println("Transaction rolledback");
            return Optional.empty();
        }
    }

    public void buildEmployeeBankMapping(EmployeeBankDetails employeeBankDetails,Long employeeId,Long bankDetailsId) {
        employeeBankDetails.setEmployeeId(employeeId);
        employeeBankDetails.setBankDetailsId(bankDetailsId);
    }

}

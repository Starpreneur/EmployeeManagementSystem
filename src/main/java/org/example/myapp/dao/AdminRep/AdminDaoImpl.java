package org.example.myapp.dao.AdminRep;

import org.example.myapp.Enums.LeaveStatus;
import org.example.myapp.entities.*;
import org.example.myapp.model.CreateEventRQ;
import org.example.myapp.model.UploadedDocRq;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class AdminDaoImpl implements AdminDao {

    @Autowired
    private SessionFactory sessionFactory;

    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    public boolean createLeaveBalanceForEmployeesYearAndType(List<LeaveBalance> leaveBalanceList) {
        Session session = null;
        Transaction transaction = null;
        try {
           session = sessionFactory.openSession();
           transaction = session.beginTransaction();
           for (LeaveBalance leaveBalance : leaveBalanceList) {
               session.save(leaveBalance);
           }
           transaction.commit();
        }catch (Exception e) {
           if (transaction != null) {
               transaction.rollback();
           }
           System.out.println("Exception : "+e.getMessage());
           return false;
        }finally {
            if (session != null) {
                session.close();
            }
        }
        return true;
    }

    @Override
    public Optional<List<LeaveApplication>> fetchLeaveApplications() {
        Session session = null;
        List<LeaveApplication> list = null;
        Criteria criteria = null;
        try {
            session = sessionFactory.openSession();
            criteria = session.createCriteria(LeaveApplication.class);
            list = (List<LeaveApplication>) criteria.list();
            return Optional.ofNullable(list);
        }catch (Exception e) {
            if (session != null) {
                session.close();
            }
            System.out.println("Exception :"+e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public int getNumberOfEmployees() {
        int numOfEmployees = 0;
        Criteria criteria = null;
        Session session = null;
        try {
            session = sessionFactory.openSession();
            criteria = session.createCriteria(Employee.class);
            numOfEmployees =  criteria.list().size();
            return numOfEmployees;
        }catch (Exception e) {
            if (session != null) {
                session.close();
            }
            System.out.println("Exception : "+e.getMessage());
        }
        return numOfEmployees;
    }

    @Override
    public int countPendingLeaveRequests() {
        Session session = null;
        Criteria criteria = null;
        int numOfPendingLeaves = 0;
        try {
            session = sessionFactory.openSession();
            criteria = session.createCriteria(LeaveApplication.class);
            criteria.add(Restrictions.eq("leaveStatus", LeaveStatus.PENDING.getId()));
            numOfPendingLeaves = criteria.list().size();
        }catch (Exception e) {
            if (session != null) {
                session.close();
            }
            System.out.println("Exception : "+e.getMessage());
        }
        return numOfPendingLeaves;
    }

    @Override
    public boolean createEvent(CompanyEvent companyEvent) {
        Session session = null;
        Transaction transaction = null;
        try{
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            session.save(companyEvent);
            transaction.commit();
        }catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println("Exception : "+e.getMessage());
            return false;
        }finally {
            if (session != null) {
                session.close();
            }
        }
        return true;
    }

    @Override
    public List<CompanyEvent> fetchAllCompanyEvents() {
        Session session = null;
        Criteria criteria = null;
        List<CompanyEvent> events = new ArrayList<>();
        try {
            session = sessionFactory.openSession();
            criteria = session.createCriteria(CompanyEvent.class);
            events = (List<CompanyEvent>)criteria.list();
        }catch (Exception e) {
            if (session != null) {
                session.close();
            }
            System.out.println("Exception occurred : "+e.getMessage());
        }
        return events;
    }

    @Override
    public List<CompanyEvent> fetchEventsByType(String type) {
        Session session = null;
        Criteria criteria = null;
        List<CompanyEvent> events = new ArrayList<>();
        try {
            session = sessionFactory.openSession();
            criteria = session.createCriteria(CompanyEvent.class);
            criteria.add(Restrictions.eq("type",type));
            events = (List<CompanyEvent>) criteria.list();
        }catch (Exception e) {
            if (session != null) {
                session.close();
            }
            System.out.println("Exception occurred : "+e.getMessage());
        }
        return events;
    }

    @Override
    public List<CompanyEvent> fetchEventsBetweenDates(String start, String end) {
        Session session = null;
        Criteria criteria = null;
        List<CompanyEvent> events = new ArrayList<>();
        try {
            session = sessionFactory.openSession();
            criteria = session.createCriteria(CompanyEvent.class);
            Criterion criterion = Restrictions.between("startDate",start,end);
            criteria.add(criterion);
            events = (List<CompanyEvent>)criteria.list();
        }catch (Exception e) {
            if (session != null) {
                session.close();
            }
            System.out.println("Exception occurred : "+e.getMessage());
        }
        return events;
    }

    @Override
    public List<CompanyEvent> fetchEventsByCreatedBy(Long createdBy) {
        Session session = null;
        Criteria criteria = null;
        List<CompanyEvent> events = new ArrayList<>();
        try {
            session = sessionFactory.openSession();
            criteria = session.createCriteria(CompanyEvent.class);
            criteria.add(Restrictions.eq("createdBy",createdBy));
            events = (List<CompanyEvent>) criteria.list();
        }catch (Exception e) {
            if (session != null) {
                session.close();
            }
            System.out.println("Exception occurred : "+e.getMessage());
        }
        return events;
    }

    @Override
    public Long uploadDocument(EmployeeDocuments uploadedDocRq) {
        Session session = null;
        Transaction transaction = null;
        Long id = null;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            id = (Long) session.save(uploadedDocRq);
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
        return id;
    }

    @Override
    public boolean saveHolidayCalendar(List<EmployeesHolidays> holidaysList,int year) {
        Session session = null;
        Transaction transaction = null;
        boolean saved = true;
        try {
            session = sessionFactory.openSession();
            transaction = session.beginTransaction();
            for (EmployeesHolidays employeesHolidays : holidaysList) {
                session.save(employeesHolidays);
            }
                HolidayCalendarSaved hcs = new HolidayCalendarSaved();
                hcs.setSaved(true);
                hcs.setYear(year);
                session.save(hcs);
            transaction.commit();
        }catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.out.println(e.getMessage());
            saved = false;
        }finally {
            if (session != null) {
                session.close();
            }
        }
        return saved;
    }

    @Override
    public boolean isCalendarSaved(int year) {
        Session session = null;
        Criteria criteria = null;
        try {
            session = sessionFactory.openSession();
            criteria = session.createCriteria(HolidayCalendarSaved.class);
            criteria.add(Restrictions.eq("year",year));
            HolidayCalendarSaved hcs = (HolidayCalendarSaved) criteria.uniqueResult();
            if (hcs != null) {
                return true;
            }
        }catch (Exception e) {
            if (session != null) {
                session.close();
            }
        }
        return false;
    }

    @Override
    public List<EmployeesHolidays> fetchCalendar(int year) {
        Session session = null;
        Criteria criteria = null;
        List<EmployeesHolidays> holidaysList = new ArrayList<>();
        try {
            session = sessionFactory.openSession();
            criteria = session.createCriteria(EmployeesHolidays.class);
            criteria.add(Restrictions.eq("year",year));
            holidaysList = (List<EmployeesHolidays>) criteria.list();
        }catch (Exception e) {
            if (session != null) {
                session.close();
            }
        }
        return holidaysList;
    }

}

package org.example.dao;

import org.example.entity.Department;
import org.example.entity.Student;
import org.example.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Collections;
import java.util.List;

public class DepartmentDAOImpl implements DepartmentDAO {

    @Override
    public void addDepartment(Department department) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession();) {
            transaction = session.beginTransaction();
            session.persist(department);
            transaction.commit();
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    @Override
    public Department getDepartmentById(int id) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(Department.class, id);
        }
    }

    @Override
    public List<Department> getAllDepartments() {
       try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("from Department", Department.class)
                   .list();

       }catch (HibernateException e){
           e.printStackTrace();
           return Collections.emptyList();
       }
    }

    @Override
    public void updateDepartment(Department department) {
        Transaction transaction = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
             transaction = session.beginTransaction();
            session.merge(department);
            transaction.commit();
        }
        catch (HibernateException e){
           if(transaction != null){
               transaction.rollback();
           }
           e.printStackTrace();
        }

    }

    @Override
    public void deleteDepartment(int id) {
        Transaction transaction = null;
        Department department1 ;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
             department1 = session.find(Department.class, id);
            if (department1 != null) {
                session.remove(department1);
                transaction.commit();
            }
            else{
                System.out.println("Department is empty .Nothing to remove");
            }
        }
            catch(HibernateException e){
                if(transaction != null){
                    transaction.rollback();
                }
                e.printStackTrace();
            }

    }
    @Override
    public List<Student> getStudentsInDepartment(int departmentId) {
       try(Session session = HibernateUtil.getSessionFactory().openSession()){
          return session.createQuery("from Student where department.id = :departmentId",Student.class).
                   setParameter("departmentId" , departmentId).list();
       }
    }

    @Override
    public long getStudentCount(int departmentId) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("select count(s) from Student s where department.id =:departmentId ", Long.class).
                    setParameter("departmentId", departmentId).
                    uniqueResult();
        }
    }

    @Override
    public Department getDepartmentByName(String name) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("from Department where name = :name", Department.class).
                    setParameter("name", name).
                    uniqueResult();
        }
    }

    @Override
    public List<Department> getDepartmentsOrderByName() {
      try(Session session = HibernateUtil.getSessionFactory().openSession()){
          return session.createQuery("from Department order by name", Department.class).
                  list();

      }
    }

    @Override
    public List<Department> getDepartmentsWithMoreThan(int count) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("SELECT e.department FROM Student e  "  +
                            "GROUP BY e.department " +
                            "HAVING COUNT(e) > :count"  ,Department.class).
                    setParameter("count",count).
                    list();
        }
    }
}

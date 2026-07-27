package org.example.dao;

import org.example.entity.Course;
import org.example.entity.Department;
import org.example.entity.Student;
import org.example.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;

import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

public class StudentDAOImpl implements StudentDAO {

    @Override
    public void addStudent(Student student) {
        Transaction transaction = null;
       try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
           session.persist(student);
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
    public Student getStudentById(int id) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.find(Student.class, id);
        }
    }

    @Override
    public void updateStudent(Student student) {
        Transaction transaction = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            transaction = session.beginTransaction();
            session.merge(student);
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
    public void deleteStudent(int id) {
        Transaction transaction = null;
       try (Session session = HibernateUtil.getSessionFactory().openSession()){
            transaction = session.beginTransaction();
           Student student1 = session.find(Student.class, id);
           if (student1 != null) {
               session.remove(student1);
           }
           transaction.commit();
       }
        catch(HibernateException e){
           if(transaction != null){
               transaction.rollback();
           }
           e.printStackTrace();
        }

    }

    @Override
    public List<Student> getAllStudents() {
       try(Session session = HibernateUtil.getSessionFactory().openSession()) {
           return session.createQuery("from Student", Student.class).
                   list();

       }
    }

    @Override
    public List<Student> getStudentsOlderThan(int age) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("from Student where age > :age", Student.class).setParameter("age", age).list();
        }
    }

    @Override
    public Student getStudentByName(String name) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("from Student where name = :name", Student.class).setParameter("name", name).uniqueResult();
        }
    }

    @Override
    public List<Student> getStudentsBetweenAge(int minAge, int maxAge) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("from Student where age between :minAge and :maxAge",Student.class).
                    setParameter("minAge", minAge).
                    setParameter("maxAge", maxAge).
                    list();
        }
    }

    @Override
    public List<Student> getStudentsYoungerThan(int age) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Student where age < :age", Student.class)
                    .setParameter("age", age)
                    .list();
        }
    }

    @Override
    public List<Student> getStudentsOrderByAgeAsc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Student order by age", Student.class).list();
        }
    }

    @Override
    public List<Student> getStudentsOrderByAgeDesc() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Student order by age desc", Student.class).list();
        }
    }

    @Override
    public List<Student> getStudentsOrderByName() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Student order by name", Student.class)
                    .list();
        }
    }

    @Override
    public long countStudents() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Long count = session.createQuery("select count(s) from Student s", Long.class)
                    .uniqueResult();
            return count != null ? count : 0L;
        }
    }

    @Override
    public int getMaximumAge() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Integer maxAge = session.createQuery("select max(s.age) from Student s", Integer.class)
                    .uniqueResult();
            return maxAge != null ? maxAge : 0;
        }
    }

    @Override
    public int getMinimumAge() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Integer minAge = session.createQuery("select min(s.age) from Student s", Integer.class).uniqueResult();
            return minAge != null ? minAge : 0;
        }
    }

    @Override
    public double getAverageAge() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Double avgAge = session.createQuery("select avg(s.age) from Student s", Double.class).uniqueResult();
            return avgAge != null ? avgAge : 0.0;
        }
    }

    @Override
    public List<Student> searchStudentByName(String pattern) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Student where name like :name", Student.class)
                    .setParameter("name", "%" + pattern + "%")
                    .list();
        }
    }

    @Override
    public List<Student> getStudents(int pageNumber, int pageSize) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            int firstResult = (pageNumber - 1) * pageSize;
            return session.createQuery("from Student", Student.class)
                    .setFirstResult(firstResult)
                    .setMaxResults(pageSize)
                    .list();
        }
    }

    @Override
    public List<Student> getStudentsByAgeAndName(int age, String name) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Student where name = :name and age = :age", Student.class)
                    .setParameter("name", name)
                    .setParameter("age", age)
                    .list();
        }
    }

    @Override
    public List<Student> getStudentsGreaterThanAgeOrderByName(int age) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Student where age > :age order by name", Student.class)
                    .setParameter("age", age)
                    .list();
        }
    }

    @Override
    public boolean studentExists(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(Student.class, id) != null;
        }
    }

    @Override
    public void changeDepartment(int studentId, int newDepartmentId) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Student student = session.find(Student.class, studentId);
            Department newDepartment = session.find(Department.class, newDepartmentId);

            if (student != null && newDepartment != null) {
                Department oldDepartment = student.getDepartment();
                if (oldDepartment != null) {
                    oldDepartment.removeStudent(student);
                }
                newDepartment.addStudent(student);
                transaction.commit();
            } else {
                System.out.println("Student or department not found — nothing changed");
                transaction.rollback();
            }
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    @Override
    public void changeCourse(int studentId, int newCourseId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                Student student = session.find(Student.class, studentId);
                Course newCourse = session.find(Course.class, newCourseId);

                if (student != null && newCourse != null) {
                    student.getCourses().clear();      // or remove the specific old course
                    student.getCourses().add(newCourse);
                    session.merge(student);
                }

                transaction.commit();
            } catch (Exception e) {
                transaction.rollback();
                throw e;
            }
        }
    }


}

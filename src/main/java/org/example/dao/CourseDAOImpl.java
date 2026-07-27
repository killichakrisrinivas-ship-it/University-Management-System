package org.example.dao;

import org.example.entity.Course;
import org.example.entity.Student;
import org.example.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CourseDAOImpl implements CourseDAO{
    @Override
    public void addCourse(Course course) {
        Transaction transaction = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            transaction = session.beginTransaction();
            session.persist(course);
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
    public void updateCourse(Course course) {
        Transaction transaction = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            transaction = session.beginTransaction();
            session.merge(course);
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
    public void deleteCourse(int id) {
        Transaction transaction = null;
    try(Session session = HibernateUtil.getSessionFactory().openSession()){
        transaction = session.beginTransaction();
        Course course = session.find(Course.class , id);
        if(course != null){
            session.remove(course);
        }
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
    public Course getCourseById(int id) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(Course.class , id);
        }
    }

    @Override
    public Course getCourseByName(String name) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("from Course where name = :name" ,Course.class)
                    .setParameter("name" , name)
                    .uniqueResult();
        }
    }

    @Override
    public List<Course> getAllCourses() {
       try(Session session = HibernateUtil.getSessionFactory().openSession()){
           return session.createQuery("from Course" , Course.class).
                   list();
       }
    }

    @Override
    public List<Student> getStudentsInCourse(int courseId) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Course course = session.find(Course.class , courseId);
            return course != null ? new ArrayList<>(course.getStudents()) : Collections.emptyList();
        }
    }

    @Override
    public long getStudentCount(int courseId) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Course course = session.find(Course.class , courseId);
            return course.getStudents().size();
        }
    }

    @Override
    public List<Course> getCoursesOfStudent(int studentId) {
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            Student student = session.find(Student.class , studentId);
            return student != null ? new ArrayList<>(student.getCourses()) : Collections.emptyList();
        }
    }
}

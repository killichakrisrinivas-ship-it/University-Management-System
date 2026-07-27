package org.example.service;

import org.example.dao.CourseDAO;
import org.example.dao.CourseDAOImpl;
import org.example.dao.StudentDAO;
import org.example.dao.StudentDAOImpl;
import org.example.entity.Course;
import org.example.entity.Student;

import java.util.List;
import java.util.Scanner;

public class StudentService {
    private StudentDAO studentDAO = new StudentDAOImpl();
    private CourseDAO courseDAO = new CourseDAOImpl();
    public void changeDepartment(int studentId , int departmentId){
        studentDAO.changeDepartment(studentId,departmentId);
    }
    public void enrollCourse(int studentId ,int courseId){
    Student student = studentDAO.getStudentById(studentId);
        Course course = courseDAO.getCourseById(courseId);
        if(student == null){
            throw new RuntimeException("Student not found");
        }
        if(course == null){
            throw  new RuntimeException("Course not found");
        }
        if (student.getCourses().contains(course)) {
            throw new RuntimeException("Student is already enrolled in this course.");
        }
        student.addCourse(course);
        studentDAO.updateStudent(student);
    }
    public void removeCourse(int studentId , int courseId){
        Student student = studentDAO.getStudentById(studentId);
        Course course = courseDAO.getCourseById(courseId);
        if(student == null){
            throw new RuntimeException("Student not found");
        }
        if(course == null){
            throw  new RuntimeException("Course not found");
        }
        if (!student.getCourses().contains(course)) {
            throw new RuntimeException("Student is not enrolled in this course.");
        }
        student.removeCourse(course);
        studentDAO.updateStudent(student);
    }
    public void addStudent(Student student){

        studentDAO.addStudent(student);
    }
    public List<Student> getAllStudents(){
       return  studentDAO.getAllStudents();
    }
    public void deleteStudent(int studentId){
        studentDAO.deleteStudent(studentId);
    }
    public void updateStudent(Student student){
        studentDAO.updateStudent(student);
    }
    public Student getStudentById(int studentId){
        return studentDAO.getStudentById(studentId);
    }
}

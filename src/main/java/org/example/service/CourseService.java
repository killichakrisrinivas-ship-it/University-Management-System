package org.example.service;

import org.example.dao.CourseDAO;
import org.example.dao.CourseDAOImpl;
import org.example.entity.Course;
import org.example.entity.Student;

import java.util.List;

public class CourseService {
    private CourseDAO courseDAO = new CourseDAOImpl();

    public void addCourse(Course course) {
        if (course.getName() == null || course.getName().isBlank()) {
            throw new RuntimeException("Course name is required");
        }
        if (courseDAO.getCourseByName(course.getName()) != null) {
            throw new RuntimeException("Course already exists: " + course.getName());
        }
        courseDAO.addCourse(course);
    }

    public void updateCourse(Course course) {
        if (courseDAO.getCourseById(course.getId()) == null) {
            throw new RuntimeException("Course not found: " + course.getId());
        }
        courseDAO.updateCourse(course);
    }

    public void deleteCourse(int id) {
        if (courseDAO.getCourseById(id) == null) {
            throw new RuntimeException("Course not found: " + id);
        }
        courseDAO.deleteCourse(id);
    }

    public Course getCourseById(int id) {
        return courseDAO.getCourseById(id);
    }

    public Course getCourseByName(String name) {
        return courseDAO.getCourseByName(name);
    }

    public List<Course> getAllCourses() {
        return courseDAO.getAllCourses();
    }

    public List<Student> getStudentsInCourse(int courseId) {
        if (courseDAO.getCourseById(courseId) == null) {
            throw new RuntimeException("Course not found: " + courseId);
        }
        return courseDAO.getStudentsInCourse(courseId);
    }

    public long getStudentCount(int courseId) {
        return courseDAO.getStudentCount(courseId);
    }

    public List<Course> getCoursesOfStudent(int studentId) {
        return courseDAO.getCoursesOfStudent(studentId);
    }
}
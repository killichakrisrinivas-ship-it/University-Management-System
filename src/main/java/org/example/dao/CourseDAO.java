package org.example.dao;

import org.example.entity.Course;
import org.example.entity.Student;

import java.util.List;

public interface CourseDAO {

        void addCourse(Course course);
        void updateCourse(Course course);
        void deleteCourse(int id);

        Course getCourseById(int id);
        Course getCourseByName(String name);
        List<Course> getAllCourses();

        List<Student> getStudentsInCourse(int courseId);
        long getStudentCount(int courseId);
        public List<Course> getCoursesOfStudent(int studentId);

}

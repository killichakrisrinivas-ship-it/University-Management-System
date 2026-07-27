package org.example.dao;

import org.example.entity.Student;

import java.util.List;

public interface StudentDAO {
      void addStudent(Student student);

      Student getStudentById(int id);

      void updateStudent(Student student);

      void deleteStudent(int id);

      List<Student> getAllStudents();

      List<Student> getStudentsOlderThan(int age);

      Student getStudentByName(String name);

      List<Student> getStudentsBetweenAge(int minAge, int maxAge);

      List<Student> getStudentsYoungerThan(int age);

      List<Student> getStudentsOrderByAgeAsc();

      List<Student> getStudentsOrderByAgeDesc();

      List<Student> getStudentsOrderByName();

      long countStudents();

      int getMaximumAge();

      int getMinimumAge();

      double getAverageAge();

      List<Student> searchStudentByName(String pattern);

      List<Student> getStudents(int pageNumber, int pageSize);

      List<Student> getStudentsByAgeAndName(int age, String name);

      List<Student> getStudentsGreaterThanAgeOrderByName(int age);

      boolean studentExists(int id);
      public void changeDepartment(int studentid , int newDepartmentId);
      void changeCourse(int studentId , int newDepartmentId);

}

package org.example.dao;

import org.example.entity.Department;
import org.example.entity.Student;

import java.util.List;

public interface DepartmentDAO {
    void addDepartment(Department department);
    Department getDepartmentById(int id);
    List<Department> getAllDepartments();
    void updateDepartment(Department department);
    void deleteDepartment(int id);
    List<Student> getStudentsInDepartment(int departmentId);

    long getStudentCount(int departmentId);

    Department getDepartmentByName(String name);

    List<Department> getDepartmentsOrderByName();

    List<Department> getDepartmentsWithMoreThan(int count);
}

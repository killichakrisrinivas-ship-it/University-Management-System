package org.example.service;

import org.example.dao.DepartmentDAO;
import org.example.dao.DepartmentDAOImpl;
import org.example.entity.Department;
import org.example.entity.Student;

import java.util.List;

public class DepartmentService {
    private DepartmentDAO departmentDAO = new DepartmentDAOImpl();

    public void addDepartment(Department department) {
        if (department.getName() == null || department.getName().isBlank()) {
            throw new RuntimeException("Department name is required");
        }
        if (departmentDAO.getDepartmentByName(department.getName()) != null) {
            throw new RuntimeException("Department already exists: " + department.getName());
        }
        departmentDAO.addDepartment(department);
    }

    public Department getDepartmentById(int id) {
        return departmentDAO.getDepartmentById(id);
    }

    public List<Department> getAllDepartments() {
        return departmentDAO.getAllDepartments();
    }

    public void updateDepartment(Department department) {
        if (departmentDAO.getDepartmentById(department.getId()) == null) {
            throw new RuntimeException("Department not found: " + department.getId());
        }
        departmentDAO.updateDepartment(department);
    }

    public void deleteDepartment(int id) {
        if (departmentDAO.getDepartmentById(id) == null) {
            throw new RuntimeException("Department not found: " + id);
        }
        departmentDAO.deleteDepartment(id);
    }

    public List<Student> getStudentsInDepartment(int departmentId) {
        return departmentDAO.getStudentsInDepartment(departmentId);
    }

    public long getStudentCount(int departmentId) {
        return departmentDAO.getStudentCount(departmentId);
    }

    public Department getDepartmentByName(String name) {
        return departmentDAO.getDepartmentByName(name);
    }

    public List<Department> getDepartmentsOrderByName() {
        return departmentDAO.getDepartmentsOrderByName();
    }

    public List<Department> getDepartmentsWithMoreThan(int count) {
        return departmentDAO.getDepartmentsWithMoreThan(count);
    }
}
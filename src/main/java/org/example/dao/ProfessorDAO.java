package org.example.dao;

import org.example.entity.Professor;

import java.util.List;

public interface ProfessorDAO {
    List<Professor> getProfessorsBySalary(double salary);

    List<Professor> getProfessorsByDepartment(int departmentId);

    Professor getProfessorBySpecialization(String specialization);

    List<Professor> getProfessorsOrderBySalary();
    // add to ProfessorDAO
    void addProfessor(Professor professor);
    Professor getProfessorById(int id);
    void updateProfessor(Professor professor);
    void deleteProfessor(int id);

    double getAverageSalary();
     List<Professor> getAllProfessors();
}

package org.example.service;

import org.example.dao.ProfessorDAO;
import org.example.dao.ProfessorDAOImpl;
import org.example.entity.Professor;

import java.util.List;

public class ProfessorService {
    private ProfessorDAO professorDAO = new ProfessorDAOImpl();

    public void addProfessor(Professor professor) {
        if (professor.getName() == null || professor.getName().isBlank()) {
            throw new RuntimeException("Professor name is required");
        }
        professorDAO.addProfessor(professor);
    }

    public Professor getProfessorById(int id) {
        Professor p = professorDAO.getProfessorById(id);
        if (p == null) {
            throw new RuntimeException("Professor not found: " + id);
        }
        return p;
    }

    public void updateProfessor(Professor professor) {
        if (professorDAO.getProfessorById(professor.getId()) == null) {
            throw new RuntimeException("Professor not found: " + professor.getId());
        }
        professorDAO.updateProfessor(professor);
    }

    public void deleteProfessor(int id) {
        if (professorDAO.getProfessorById(id) == null) {
            throw new RuntimeException("Professor not found: " + id);
        }
        professorDAO.deleteProfessor(id);
    }

    public List<Professor> getProfessorsBySalary(double salary) {
        return professorDAO.getProfessorsBySalary(salary);
    }

    public List<Professor> getProfessorsByDepartment(int departmentId) {
        return professorDAO.getProfessorsByDepartment(departmentId);
    }

    public Professor getProfessorBySpecialization(String specialization) {
        return professorDAO.getProfessorBySpecialization(specialization);
    }

    public List<Professor> getProfessorsOrderBySalary() {
        return professorDAO.getProfessorsOrderBySalary();
    }

    public double getAverageSalary() {
        return professorDAO.getAverageSalary();
    }
    public List<Professor> getAllProfessors(){
        return professorDAO.getAllProfessors();
    }
}
package org.example.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name ;

    @OneToMany(mappedBy = "department",
    cascade = CascadeType.ALL)
    private List<Student> students = new ArrayList<>();

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    private List<Professor> professors = new ArrayList<>();
    public List<Student> getStudents() {
        return students;
    }

    public List<Professor> getProfessors() {
        return professors;
    }

    public void setProfessors(List<Professor> professors) {
        this.professors = professors;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void addStudent(Student student) {
        students.add(student);
        student.setDepartment(this);
    }


    public void removeStudent(Student student) {
        students.remove(student);
        student.setDepartment(null);
    }
    public void addProfessor(Professor professor) {
        professors.add(professor);
        professor.setDepartment(this);
    }

    public void removeProfessor(Professor professor) {
        professors.remove(professor);
        professor.setDepartment(null);
    }
}

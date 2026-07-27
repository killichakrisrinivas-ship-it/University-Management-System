package org.example.menu;

import org.example.entity.Professor;
import org.example.service.ProfessorService;

import java.util.List;
import java.util.Scanner;

public class ProfessorMenu {
    private final Scanner sc = new Scanner(System.in);

    private final ProfessorService professorService = new ProfessorService();

    public void start(){
        while(true){
            System.out.println("==== PROFESSOR MENU ====");
            System.out.println("1.Add Professor");
            System.out.println("2.Update Professor");
            System.out.println("3.Delete Professor");
            System.out.println("4.Show All Professors");
            System.out.println("5.Exit to Main Menu");

            int choice = sc.nextInt();

            try{
                switch(choice){
                    case 1: addProfessor();
                        break;
                    case 2: updateProfessor();
                        break;
                    case 3: deleteProfessor();
                        break;
                    case 4: showAllProfessors();
                        break;
                    case 5: return;

                    default: System.out.println("Enter a valid choice");
                }
            }
            catch(RuntimeException e){
                System.out.println(e.getMessage());
            }
        }
    }
    private void addProfessor(){
        Professor professor = new Professor();
        sc.nextLine();

        System.out.println("Enter the Professor name");
        professor.setName(sc.nextLine());

        professorService.addProfessor(professor);
        System.out.println("Professor added Successfully");
    }
    private void updateProfessor(){
        System.out.print("Enter Professor ID: ");
        int id = sc.nextInt();

        Professor professor = professorService.getProfessorById(id);

        if (professor == null) {
            System.out.println("Professor not found.");
            return;
        }

        sc.nextLine();

        System.out.print("Enter new name: ");
        professor.setName(sc.nextLine());

        professorService.updateProfessor(professor);
        System.out.println("Professor updated Successfully");
    }
    private void deleteProfessor(){
        System.out.println("Enter the Professor Id");
        int professorId = sc.nextInt();
        professorService.deleteProfessor(professorId);

        System.out.println("Professor removed Successfully");
    }
    private void showAllProfessors(){
        List<Professor> professors = professorService.getAllProfessors();
        if(professors.isEmpty()){
            System.out.println("No professor found");
            return;
        }
        for(Professor p : professors){
            System.out.println(p);
        }
    }
}
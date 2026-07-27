package org.example.menu;

import java.util.Scanner;

public class MainMenu {

    //   ===UNIVERSITY MANAGEMENT SYSTEM===

    private final Scanner sc = new Scanner(System.in);

    public void start(){
        while(true){
            System.out.println("====UNIVERSITY MANAGEMENT SYSTEM====");
            System.out.println("1.Student Management");
            System.out.println("2.Department Management");
            System.out.println("3.Course Management");
            System.out.println("4.Professor Management");
            System.out.println("5.EXIT");

            int choice = sc.nextInt();

            switch (choice){
                case 1 :StudentMenu studentMenu = new StudentMenu();
                studentMenu.start();
                break;

                case 2 : DepartmentMenu departmentMenu = new DepartmentMenu();
                departmentMenu.start();
                    break;

                case 3 : CourseMenu courseMenu = new CourseMenu();
                courseMenu.start();
                    break;

                case 4 : ProfessorMenu professorMenu = new ProfessorMenu();
                professorMenu.start();
                    break;

                case 5 : return;

                default:System.out.println("Invalid choice");
            }

        }
    }
}

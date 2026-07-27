package org.example.menu;

import org.example.entity.Department;
import org.example.service.DepartmentService;
import org.hibernate.HibernateException;

import java.util.List;
import java.util.Scanner;

public class DepartmentMenu {
    private final Scanner sc = new Scanner(System.in);

    private final DepartmentService departmentService = new DepartmentService();

    public void start(){
        while(true){
            System.out.println("==== DEPARTMENT MENU ====");
            System.out.println("1.Add Department");
            System.out.println("2.Update Department");
            System.out.println("3.Delete Department");
            System.out.println("4.Show All Departments");

            System.out.println("5.Exit to Main Menu");


        int choice = sc.nextInt();

        try{

            switch (choice){
                case 1 : addDepartment();
                break;
                case 2: updateDepartment();
                break;
                case 3:deleteDepartment();
                break;
                case 4:showAllDepartments();
                break;
                case 5: return;
                default:System.out.println("Enter a valid choice");
            }
        }
        catch(RuntimeException e){
            System.out.println(e.getMessage());
        }
        }
    }
    private void addDepartment(){
        Department department = new Department();
        sc.nextLine();

        System.out.println("Enter Department Name");
        department.setName(sc.nextLine());

        departmentService.addDepartment(department);
        System.out.println("Department added Successfully");
    }
    private void updateDepartment(){
        System.out.print("Enter Department ID: ");
        int id = sc.nextInt();

        Department department = departmentService.getDepartmentById(id);

        if (department == null) {
            System.out.println("Department not found.");
            return;
        }

        sc.nextLine();

        System.out.print("Enter new name: ");
        department.setName(sc.nextLine());

        departmentService.updateDepartment(department);
        System.out.println("Department updated Successfully");
    }
    private void deleteDepartment(){
        System.out.println("Enter the Department Id");
        int departmentId = sc.nextInt();
        departmentService.deleteDepartment(departmentId);

        System.out.println("Department deleted Successfully");
    }
    private void showAllDepartments(){
        List<Department> departments = departmentService.getAllDepartments();
        if (departments.isEmpty()) {
            System.out.println("No departments found.");
            return;
        }
        for (Department d : departments) {
            System.out.println(d);
        }
    }
}

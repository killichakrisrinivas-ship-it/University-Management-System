package org.example.menu;

import org.example.entity.Student;
import org.example.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class StudentMenu {

    // ==== STUDENT MENU ====
    private final Scanner sc = new Scanner(System.in);


    private final StudentService studentService = new StudentService();
    public void start(){
        while(true){
            System.out.println(" ==== STUDENT MENU ==== ");
            System.out.println("1.Add Student");
            System.out.println("2.Delete Student");
            System.out.println("3.Display Student");
            System.out.println("4.Update Student");
            System.out.println("5.Change Department");
            System.out.println("6.Enroll Course");
            System.out.println("7.Remove Course");
            System.out.println("8.Exit to Main Menu");

            int choice = sc.nextInt();

            try{
            switch(choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    deleteStudent();
                    break;
                case 3:
                    showAllStudents();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    changeDepartment();
                    break;
                case 6:
                    enrollCourse();
                    break;
                case 7:
                    removeCourse();
                    break;
                case 8:
                    return;
                default:
                    System.out.println("Enter a valid choice");
            }
        }
            catch(RuntimeException e){
                System.out.println(e.getMessage());
            }
    }
    }
    private void addStudent(){
        Student student = new Student();

        sc.nextLine();

        System.out.print("Enter student name: ");
        student.setName(sc.nextLine());

        System.out.print("Enter roll number: ");
        student.setRoll_no(sc.nextInt());

        System.out.print("Enter age: ");
        student.setAge(sc.nextInt());

        studentService.addStudent(student);

        System.out.println("Student added successfully.");
    }
    private void deleteStudent(){
        System.out.println("Enter the Student Id");
        int studentId = sc.nextInt();
      studentService.deleteStudent(studentId);
      System.out.println("Student deleted Successfully");
    }
    private void showAllStudents(){
        List<Student> students = studentService.getAllStudents();
        if(students.isEmpty()){
            System.out.println("No Students found");
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }
    private void updateStudent(){
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        Student student = studentService.getStudentById(id);

        if(student == null){
            System.out.println("Student not found.");
            return;
        }

        sc.nextLine();

        System.out.print("Enter student name: ");
        student.setName(sc.nextLine());

        System.out.print("Enter roll number: ");
        student.setRoll_no(sc.nextInt());

        System.out.print("Enter age: ");
        student.setAge(sc.nextInt());

        studentService.updateStudent(student);
        System.out.println("Student info update successfully");
    }
    private void changeDepartment(){
        System.out.println("Enter the Student ID");
        int studentId = sc.nextInt();
        System.out.println("Enter the id of the department");
        int departmentId = sc.nextInt();
        studentService.changeDepartment(studentId , departmentId);
        System.out.println("Department changed Successfully");

    }
    private void enrollCourse(){
      System.out.println("Enter the Student ID");
      int studentId = sc.nextInt();
      System.out.println("Enter the Course ID");
      int courseId = sc.nextInt();

      studentService.enrollCourse(studentId , courseId);
      System.out.println(" Course enrolled Successfully");

    }
    private void removeCourse(){
        System.out.println("Enter Student ID");
        int studentId = sc.nextInt();
        System.out.println("Enter the course ID");
        int courseId = sc.nextInt();
        studentService.removeCourse(studentId , courseId);
        System.out.println("Removed the Course Successfully");
    }
}

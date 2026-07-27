package org.example.menu;

import org.example.entity.Course;
import org.example.entity.Department;
import org.example.service.CourseService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CourseMenu {
private final Scanner sc = new Scanner(System.in);

private final CourseService courseService = new CourseService();

public void start(){
    while(true){
        System.out.println("==== COURSE MENU ====");
        System.out.println("1.Add Course");
        System.out.println("Update Course");
        System.out.println("3.Delete Course");
        System.out.println("4.Show All Courses");
        System.out.println("5.Exit to Main Menu");

        int choice = sc.nextInt();

        try{
           switch(choice){
               case 1: addCourse();
               break;
               case 2: updateCourse();
               break;
               case 3:deleteCourse();
               break;
               case 4:showAllCourses();
               break;
               case 5:return;

               default:System.out.println("Enter a valid choice");
           }
        }
        catch(RuntimeException e){
            System.out.println(e.getMessage());
        }
    }
}
    private void addCourse(){
    Course course = new Course();
    sc.nextLine();

    System.out.println("Enter the Course name");
    course.setName(sc.nextLine());

    courseService.addCourse(course);
    System.out.println("Course added Successfully");
    }
    private void updateCourse(){
        System.out.print("Enter Department ID: ");
        int id = sc.nextInt();

        Course course = courseService.getCourseById(id);

        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        sc.nextLine();

        System.out.print("Enter new name: ");
        course.setName(sc.nextLine());

        courseService.updateCourse(course);
        System.out.println("Course updated Successfully");
    }
    private void deleteCourse(){
    System.out.println("Enter the Course Id");
    int courseId = sc.nextInt();
    courseService.deleteCourse(courseId);

    System.out.println("Course removed Successfully");
    }
    private void showAllCourses(){
    List<Course> courses = courseService.getAllCourses();
    if(courses.isEmpty()){
        System.out.println("No course found");
        return;
    }
    for(Course c : courses){
        System.out.println(c);
    }
    }
}

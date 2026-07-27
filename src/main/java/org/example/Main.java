package org.example;


import org.example.dao.StudentDAO;
import org.example.dao.StudentDAOImpl;
import org.example.entity.Course;
import org.example.entity.Student;
import org.example.menu.MainMenu;

public class Main {
    public static void main(String[] args) {
    MainMenu menu = new MainMenu();
    menu.start();
}
}
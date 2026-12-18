package com.controller;

import com.dao.InstructorDao;
import com.dao.impl.InstructorDaoImpl;
import com.dto.CourseDto;
import com.model.Contact;
import com.model.Instructor;

import java.util.*;
import java.util.Scanner;

public class InstructorController {
    Scanner scanner = new Scanner(System.in);
    InstructorDao instructorDao = new InstructorDaoImpl();
//    AuthController authController = new AuthController();

    public void process() {
        while(true){
            IO.println("---------------INSTRUCTOR------------------");
            IO.println("1. view instructor course");
            IO.println("2. edit the instructor profile");

            IO.println("0. Exit");
            IO.println("------------------------------------------");
            int input = scanner.nextInt();
            if(input == 0) break;

            switch (input){
                case 1  -> {
                    Map<String, List<CourseDto>> list = instructorDao.showCourse();
                    IO.println(list.get(AuthController.user));
//                    list.forEach(System.out :: println);
                }
                case 2 -> {
                    IO.println("Enter your Instructor ID:");
                    int instructorId = scanner.nextInt();
                    scanner.nextLine(); // Clear newline

                    IO.println("What would you like to update?");
                    IO.println("1. email");
                    IO.println("2. contact");

                    int choice = scanner.nextInt();
                    scanner.nextLine();

                    String email = null;
                    String contact = null;

                    switch (choice){
                        case 1 ->{
                            IO.println("Enter new mail:");
                            email = scanner.nextLine();
                        }
                        case 2 -> {
                            IO.println("Enter new contact:");
                            contact = scanner.nextLine();
                        }
                        default -> {
                            IO.println("Invalid choice....");
                        }
                    }
                    Instructor instructor = new Instructor();
                    instructor.setId(instructorId);

                    Contact contact1 = new Contact();
                    contact1.setPrimaryContact(contact);
                    contact1.setPrimaryEmail(email);

                    boolean isUpdated = instructorDao.updateProfile(instructor ,contact1);
                    IO.println(isUpdated ? "Profile updated successfully!" : "Update failed.");

                }
                default -> {
                    IO.println("Invalid input.......");
                }
            }
        }
    }
}

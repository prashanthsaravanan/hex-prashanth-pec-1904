package com.controller;

import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.enums.Role;
import com.exception.InvalidCredentialException;
import com.model.Contact;
import com.model.Learner;
import com.model.User;

import java.util.List;
import java.util.Scanner;

public class AuthController {

    LearnerController learnerController = new LearnerController();
    AdminController adminController = new AdminController();
    InstructorController instructorController = new InstructorController();

    AuthDao authDao = new AuthDaoImpl();
    Scanner scanner = new Scanner(System.in);

    static String user ="";
    public void displayMenu(){
        IO.println("======================");
        IO.println("1 to Login");
        IO.println("2 to SignUp");
        IO.println("0 to Exit");
        IO.println("======================");
    }

    public void login(){
        IO.println("enter the username : ");
        String username = scanner.nextLine().trim();
        user = username;
        IO.println("enter the password : ");
        String password = scanner.nextLine().trim();

        try {
            Role role = authDao.login(username, password);
            IO.println(role);
            IO.println("welcome : " + username);

            switch (role){
                case Role.LEARNER -> {
                    learnerController.process();
                }
                case Role.INSTRUCTOR -> {
                    instructorController.process();
                }
                case Role.ADMIN -> {
                    while(true){
                        adminController.displayMenu();
                        int input = scanner.nextInt();
                        if(input == 0){
                            break;
                        }
                        switch (input){
                            case 1 -> {
                                // instructor signup
                                adminController.instructorsignup();
                                break;
                            }
                            case 2 ->{
                                List<CourseDto> list =  adminController.viewcourseinfo();
                                list.forEach(System.out :: println);
                                break;
                            }
                            case 3 ->{
                                List<LearnerDto> list =  adminController.getLearnerInfo();
                                list.forEach(System.out :: println);
                            }
                            case 4 ->{
                                List<InstructorDto> list =  adminController.getInstructorInfo();
                                list.forEach(System.out :: println);
                            }
                            case 5 -> {
                                List<CourseDto> list = adminController.getCourseInfoByDepartment();
                                list.forEach(System.out :: println);
                            }

                            case 6->{
                                List<CourseDto> list = adminController.getCourseInfoWithSorting();
                                list.forEach(System.out :: println);
                            }

                            case 7->{
                                adminController.deleteLearner();
                            }

                            default -> {
                                IO.println("invalid input, try again");
                            }
                        }
                    }
                }
            }
        } catch (InvalidCredentialException e) {
            IO.println(e.getMessage());
        }
    }


    public void signup() {
        IO.println("Enter name: ");
        String name = scanner.nextLine();

        IO.println("Enter username: ");
        String username = scanner.nextLine();

        IO.println("Enter password: ");
        String password = scanner.nextLine();

        IO.println("Enter primary contact: ");
        String phone = scanner.nextLine();

        IO.println("Enter main email: ");
        String email = scanner.nextLine();

        User user = new User(username,password,Role.LEARNER,true);
        Contact contact = new Contact();
        contact.setPrimaryContact(phone);
        contact.setPrimaryEmail(email);

        Learner learner = new Learner();
        learner.setName(name);
        learner.setContact(contact);
        learner.setUser(user);

        authDao.signup(learner);
    }
}

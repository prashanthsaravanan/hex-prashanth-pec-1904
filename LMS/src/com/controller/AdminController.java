package com.controller;

import com.dao.AdminDao;
import com.dao.impl.AdminDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.enums.Role;
import com.model.Contact;
import com.model.Instructor;
import com.model.User;

import java.util.List;
import java.util.Scanner;

public class AdminController {

    AdminDao adminDao = new AdminDaoImpl();
    Scanner scanner = new Scanner(System.in);
    public void displayMenu(){
        IO.println("----------ADMIN------------");
        IO.println("1 to onboard instructor"); //-- u guys do it
        IO.println("2 to view course info");
        IO.println("3 to view learner info");
        IO.println("4 to view instructor info");
        IO.println("5 to view course info for specific department");
        IO.println("6 to view course info with sorting options");
        IO.println("7. delete the learner");
        IO.println("0 to Exit");
        IO.println("---------------------------");
    }

    public void instructorsignup(){
        IO.println("enter the instructor name : ");
        String name = scanner.nextLine();

        IO.println("enter the salary : ");
        double salary = scanner.nextDouble();
        scanner.nextLine();

        IO.println("Enter username: ");
        String username = scanner.nextLine();

        IO.println("Enter password: ");
        String password = scanner.nextLine();

        IO.println("Enter primary contact: ");
        String phone = scanner.nextLine();

        IO.println("Enter main email: ");
        String email = scanner.nextLine();

        User user = new User(username, password, Role.INSTRUCTOR,true);

        Contact contact = new Contact();
        contact.setPrimaryEmail(email);
        contact.setPrimaryContact(phone);

        Instructor instructor = new Instructor();
        instructor.setName(name);
        instructor.setUser(user);
        instructor.setContact(contact);

        adminDao.instructorSignUp(instructor);
    }

    public List<CourseDto> viewcourseinfo() {
        return adminDao.viewcourseinfo();
    }

    public List<LearnerDto> getLearnerInfo() {
        return adminDao.getLearnerInfo();
    }

    public List<InstructorDto> getInstructorInfo() {
        return adminDao.getInstructorInfo();
    }

    public List<CourseDto> getCourseInfoByDepartment(){
        return adminDao.getCourseInfoByDepartment();
    }

    public List<CourseDto> getCourseInfoWithSorting() {
        return adminDao.getCourseInfoWithSorting();
    }

    public void deleteLearner() {
        IO.println("enter the learner id for deleting : ");
        int id = scanner.nextInt();

        adminDao.deleteLearner(id);
    }
}

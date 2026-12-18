package com.controller;

import com.dao.LearnerDao;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.CourseInstructorDto;
import com.dto.LearnerCourseDto;
import com.dto.ReviewDto;
import com.model.Address;
import com.model.Contact;
import com.model.Learner;
import com.model.User;
import com.repository.AuthRepository;

import java.math.BigDecimal;
import java.util.*;

public class LearnerController {

    Scanner scanner = new Scanner(System.in);
    LearnerDao learnerDao = new LearnerDaoImpl();
    public void process() {
        while(true){
            IO.println("--------------Learner Dashboard-----------");
            IO.println("1 to see all enrolled courses");
            IO.println("2 to enroll in a course");
            IO.println("3. View Courses by Instructor");
            IO.println("4. View Courses & Instructor");
            IO.println("5. update the profile");
            IO.println("6. review info");

            IO.println("0. Exit");
            IO.println("------------------------------------------");

            int input = scanner.nextInt();
            if(input == 0) break;

            switch(input){
                case 1->{
                    AuthController authController=new AuthController();
                    Map<String,List<LearnerCourseDto>> map = learnerDao.getEnrolledCourse(authController.user);
                    IO.println(map.get(authController.user));
                }
                case 2->{
                    AuthRepository authRepository = new AuthRepository();
                    IO.println("enter the learner id :");
                    int learnerId = scanner.nextInt();

                    IO.println("enter the course id :");
                    int courseId = scanner.nextInt();

                    IO.println("enter the amount paid :");
                    BigDecimal amountPaid = scanner.nextBigDecimal();

                    scanner.nextLine();

                    IO.println("enter the coupon :");
                    String coupon = scanner.nextLine();
                    authRepository.enroll(learnerId,courseId,amountPaid,coupon);
                }
                case 3->{
                    Map<String, List<CourseDto>> map = learnerDao.viewCoursesByInstructorV1();
                    for(String key :map.keySet()){ // key is instructor_name
                        IO.println("Instructor: " + key.toUpperCase());
                        List<CourseDto> list = map.get(key);
                        IO.println("--courses taught by instructor " + key);
                        list.forEach(System.out :: println);
                    }
                }

                case 4->{
                    List<CourseInstructorDto> listDto = learnerDao.viewCoursesByInstructorStat();
                    listDto.forEach(System.out::println);
                }

                case 5 -> {
                    IO.println("Enter your Learner ID:");
                    long learnerId = scanner.nextLong();
                    scanner.nextLine(); // Clear newline

                    IO.println("What would you like to update?");
                    IO.println("1. Name");
                    IO.println("2. Primary Email");
                    IO.println("3. City");
                    IO.println("4. Active Status");
                    int choice = scanner.nextInt();
                    scanner.nextLine(); // Clear newline

                    // Default everything to null so COALESCE keeps existing database values
                    String name = null;
                    String email = null;
                    String city = null;
                    Boolean isActive = null;

                    switch (choice) {
                        case 1 -> {
                            IO.println("Enter new name:");
                            name = scanner.nextLine();
                        }
                        case 2 -> {
                            IO.println("Enter new primary email:");
                            email = scanner.nextLine();
                        }
                        case 3 -> {
                            IO.println("Enter new city:");
                            city = scanner.nextLine();
                        }
                        case 4 -> {
                            IO.println("Set active status (true/false):");
                            isActive = Boolean.parseBoolean(scanner.nextLine());
                        }
                        default -> {
                            IO.println("Invalid choice.");
                            return; // Or break out of case 5
                        }
                    }

                    // Populate models (only the chosen field has a non-null value)
                    Learner learner = new Learner();
                    learner.setId(learnerId);

                    User user = new User();
                    user.setActive(isActive);

                    Contact contact = new Contact();
                    contact.setPrimaryEmail(email);

                    Address address = new Address();
                    address.setCity(city);

                    boolean isUpdated = learnerDao.updateProfile(learner, user, contact, address, name);
                    IO.println(isUpdated ? "Profile updated successfully!" : "Update failed.");
                }

                case 6->{
                    IO.println("enter the product id :");
                    int productId = scanner.nextInt();

                    List<ReviewDto> list = learnerDao.getReviewInfo(productId);
                    list.forEach(System.out :: println);
                }

                default->{IO.println("Invalid input");}
            }
        }
    }
}

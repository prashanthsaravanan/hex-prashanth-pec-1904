package com.dao.impl;

import com.dao.AdminDao;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.model.Instructor;
import com.repository.AdminRepository;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class AdminDaoImpl implements AdminDao {
    Scanner scanner = new Scanner(System.in);
    AdminRepository adminRepository = new AdminRepository();
    @Override
    public List<CourseDto> viewcourseinfo() {
        return adminRepository.viewcourseinfo();
    }

    @Override
    public List<LearnerDto> getLearnerInfo() {
        return  adminRepository.getLearnerInfo();
    }

    @Override
    public List<InstructorDto> getInstructorInfo() {
        return adminRepository.getInstructorInfo();
    }

    @Override
    public void instructorSignUp(Instructor instructor) {
        try {
            adminRepository.instructorSignup(instructor);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteLearner(int id) {
        adminRepository.deleteLearner(id);
    }

    @Override
    public List<CourseDto> getCourseInfoByDepartment() {
        List<CourseDto> list = adminRepository.viewcourseinfo();

        List<String> listDept = list.stream().map(c -> c.departmentName()).distinct().toList();
        int count = 1;
        for(String s : listDept){
            IO.println("press " + count++ + " for " + s);
        }

        int input = scanner.nextInt();
        if(input <1 || input > listDept.size()){
            IO.println("invalid input");
            return List.of();
        }

        List<CourseDto> filteredlist =
                list.stream().filter(dto->dto.departmentName().equals(listDept.get(input-1))).toList();

        return filteredlist;


    }

    @Override
    public List<CourseDto> getCourseInfoWithSorting() {
        List<CourseDto> list = adminRepository.viewcourseinfo();

        IO.println("1 for Sorting by fee ASC");
        IO.println("2 for Sorting by fee DESC");
        IO.println("3 for Sorting by natural order of Id");
        IO.println("4. for Sorting by course name");

        int input = scanner.nextInt();
        switch (input){
            case 1->{
//                .sorted(new CourseSortUtility())
                return list.stream().sorted((CourseDto c1, CourseDto c2)->(int)(c1.fee() - c2.fee())).toList();  //ascending order c1 - c2
            }
            case 2->{
                return list.stream().sorted((CourseDto c1, CourseDto c2) -> (int)(c2.fee() - c1.fee())).toList(); //descending order c2 - c1
            }
            case 3 -> {
                return list.stream().sorted(Comparator.comparing(CourseDto::courseId)).toList();
            }
            case 4-> {
                return list.stream().sorted((CourseDto c1, CourseDto c2) ->
                    c1.courseName().compareToIgnoreCase(c2.courseName())).toList();
            }
            default ->{
                IO.println("invalid input..");
                return List.of();
            }
        }
    }


}

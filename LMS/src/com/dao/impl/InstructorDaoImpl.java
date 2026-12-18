package com.dao.impl;

import com.dao.InstructorDao;
import com.dto.CourseDto;
import com.model.Contact;
import com.model.Instructor;
import com.repository.AdminRepository;
import com.repository.InstructorRepository;

import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;

public class InstructorDaoImpl implements InstructorDao {

    InstructorRepository instructorRepository = new InstructorRepository();
    AdminRepository adminRepository = new AdminRepository();

    @Override
    public Map<String, List<CourseDto>> showCourse() {
        List<CourseDto> list = adminRepository.viewcourseinfo();

        return list.stream().collect(Collectors.groupingBy(CourseDto::instructorName));
    }

    @Override
    public boolean updateProfile(Instructor instructor, Contact contact1) {
        try {
            return instructorRepository.updateProfile(instructor,contact1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

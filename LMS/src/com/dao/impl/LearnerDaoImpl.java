package com.dao.impl;

import com.dao.LearnerDao;
import com.dto.CourseDto;
import com.dto.CourseInstructorDto;
import com.dto.LearnerCourseDto;
import com.dto.ReviewDto;
import com.model.Address;
import com.model.Contact;
import com.model.Learner;
import com.model.User;
import com.repository.AdminRepository;
import com.repository.LearnerRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LearnerDaoImpl implements LearnerDao {

        AdminRepository adminRepository = new AdminRepository();
        LearnerRepository learnerRepository = new LearnerRepository();

        @Override
        public Map<String, List<CourseDto>> viewCoursesByInstructorV1() {
            List<CourseDto> listCourses = adminRepository.viewcourseinfo();

            return listCourses.stream()
                    .collect(Collectors.groupingBy(CourseDto::instructorName));
        }

    @Override
    public List<CourseInstructorDto> viewCoursesByInstructorStat() {
        List<CourseInstructorDto> list = adminRepository.getCourseInstructorStat();
        return list;
    }

    public Map<String, List<LearnerCourseDto>> getEnrolledCourse(String user) {
        return learnerRepository.getEnrolledCourse();
    }

    @Override
    public boolean updateProfile(Learner learner, User user, Contact contact, Address address, String name) {
        try {
            return learnerRepository.updateProfile(learner,user,contact,address,name);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<ReviewDto> getReviewInfo(int productId) {
        return learnerRepository.getReviewInfo(productId);
    }

}

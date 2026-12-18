package com.dao;

import com.dto.CourseDto;
import com.dto.CourseInstructorDto;
import com.dto.LearnerCourseDto;
import com.dto.ReviewDto;
import com.model.Address;
import com.model.Contact;
import com.model.Learner;
import com.model.User;

import java.util.*;

public interface LearnerDao {
    Map<String, List<CourseDto>> viewCoursesByInstructorV1();

    List<CourseInstructorDto> viewCoursesByInstructorStat();

    Map<String,List<LearnerCourseDto>> getEnrolledCourse(String user);

    boolean updateProfile(Learner learner, User user, Contact contact, Address address,String name);

    List<ReviewDto> getReviewInfo(int productId);


//    Map<CourseInstructorDto> viewCoursesByInstructorV2();
}

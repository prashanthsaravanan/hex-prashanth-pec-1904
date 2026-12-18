package com.dao;

import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.model.Instructor;

import java.util.Collection;
import java.util.List;

public interface AdminDao {
    List<CourseDto> viewcourseinfo();

    List<LearnerDto> getLearnerInfo();

    List<InstructorDto> getInstructorInfo();

    List<CourseDto> getCourseInfoByDepartment();

    List<CourseDto> getCourseInfoWithSorting();


    void instructorSignUp(Instructor instructor);

    void deleteLearner(int id);
}

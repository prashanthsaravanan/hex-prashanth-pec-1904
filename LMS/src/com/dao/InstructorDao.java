package com.dao;

import com.dto.CourseDto;
import com.model.Contact;
import com.model.Instructor;

import java.util.*;

public interface InstructorDao {
    Map<String, List<CourseDto>> showCourse();

    boolean updateProfile(Instructor instructor, Contact contact1);
}

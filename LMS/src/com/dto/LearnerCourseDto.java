package com.dto;

import java.util.Date;

public record LearnerCourseDto(
        int id,
        String username,
        String learnername,
        String courseName,
        Date dateOfEnroll,
        double amountPaid,
        int discount
) {
}

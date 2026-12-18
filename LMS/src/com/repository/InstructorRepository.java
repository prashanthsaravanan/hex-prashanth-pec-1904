package com.repository;

import com.dto.CourseDto;
import com.model.Contact;
import com.model.Instructor;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class InstructorRepository {
    public List<CourseDto> viewCourses() {
        List<CourseDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbconnect()){
            String sql = """
                    SELECT
                    i.name AS instructor_name,
                    c.name AS course_name,
                    c.fee AS course_fee,
                    c.id AS course_id,
                    d.name AS department_name
                    FROM instructor i
                    LEFT JOIN course c ON i.id = c.id
                    LEFT JOIN department d ON c.id = d.id;
                    
                    """;
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet resultSet = stmt.executeQuery();
            while (resultSet.next()){
                CourseDto courseDto = new CourseDto(
                        resultSet.getInt("course_id"),
                        resultSet.getString("course_name"),
                        resultSet.getDouble("course_fee"),
                        resultSet.getString("instructor_name"),
                        resultSet.getString("department_name")
                );
                list.add(courseDto);
            }
            return list;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean updateProfile(Instructor instructor, Contact contact) throws SQLException {
        Connection con = DBConnection.dbconnect();
        try{
            con.setAutoCommit(false);

            String updateMail = "UPDATE contact SET main_email = COALESCE(?, main_email) WHERE id = (SELECT contact_id FROM instructor WHERE id = ?)";
            String updateContact = "update contact set primary_contact = COALESCE(?,primary_contact) where id = (select contact_id from instructor where id = ?)";

            PreparedStatement statement1 = con.prepareStatement(updateMail);
            PreparedStatement statement2 = con.prepareStatement(updateContact);

            statement1.setString(1,contact.getPrimaryEmail());
            statement1.setLong(2,instructor.getId());

            int row1 = statement1.executeUpdate();

            statement2.setString(1,contact.getPrimaryContact());
            statement2.setLong(2,instructor.getId());

            int row2 = statement2.executeUpdate();

            con.commit();
            return row1+row2> 0;

        } catch (SQLException e) {
            con.rollback();
            e.printStackTrace();
            return false;
        }
    }
}

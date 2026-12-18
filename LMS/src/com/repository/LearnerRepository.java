package com.repository;

import com.dto.CourseDto;
import com.dto.LearnerCourseDto;
import com.dto.ReviewDto;
import com.model.*;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.*;
import java.util.stream.Collectors;

public class LearnerRepository {
    public Map<String,List<LearnerCourseDto>> getEnrolledCourse(){
        List<LearnerCourseDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbconnect()){
            String sql = """
                    SELECT
                        lc.id AS id,
                        u.username AS username,
                        l.name AS name,
                        c.name AS course_name,
                        lc.date_of_enroll AS date_of_enroll,
                        lc.amount_paid AS amount_paid,
                        lc.discount AS discount
                    FROM learner_course lc
                    JOIN learner l ON l.id = lc.learner_id
                    JOIN user u ON u.id = l.user_id
                    JOIN course c ON c.id = lc.course_id
                    
                    """;
            PreparedStatement ps=con.prepareStatement(sql);


            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                LearnerCourseDto dto= new LearnerCourseDto(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("name"),
                        rs.getString("course_name"),
                        rs.getDate("date_of_enroll"),
                        rs.getDouble("amount_paid"),
                        rs.getInt("discount")
                );
                list.add(dto);
            }
            return list.stream()
                    .collect(Collectors.groupingBy(LearnerCourseDto::username));
        }catch (SQLException e){
            return new HashMap<>();
        }
    }

    public boolean updateProfile(Learner learner, User user, Contact contact, Address address, String name) throws SQLException {
        Connection con = DBConnection.dbconnect();
        try {
            con.setAutoCommit(false);
            String updatelearner = "update learner set name = COALESCE(?,name) where id = ?";
            String updateuser = "update user set is_active = COALESCE(?, is_active) where id = (select user_id from learner where id = ?)";
            String updatecontact = "update contact set main_email = COALESCE(?,main_email) where id = (select contact_id from learner where id = ?)";
            String updateaddress = "update address set city = COALESCE(?,city) where id = (select address_id from learner where id = ?)";

            PreparedStatement stmt1 = con.prepareStatement(updatelearner);
            PreparedStatement stmt2 = con.prepareStatement(updateuser);
            PreparedStatement stmt3 = con.prepareStatement(updatecontact);
            PreparedStatement stmt4 = con.prepareStatement(updateaddress);

            //  Update learner name
            stmt1.setString(1,name);
            stmt1.setLong(2,learner.getId());
            int rows1 = stmt1.executeUpdate();

            // update user active status
            stmt2.setObject(1, user.getisActive());
            stmt2.setLong(2,learner.getId());
            int rows2 = stmt2.executeUpdate();

            //update contact main_mail
            stmt3.setString(1, contact.getPrimaryEmail());
            stmt3.setLong(2, learner.getId());

            int rows3 = stmt3.executeUpdate();

            //update address city
            stmt4.setString(1, address.getCity()); // Check exact getter name in Address.java
            stmt4.setLong(2, learner.getId());

            int rows4 = stmt4.executeUpdate();

            // Save all 4 updates together
            con.commit();
            return rows1+rows2+rows3+rows4 > 0;

        }
        catch (SQLException e){
            con.rollback();
            e.printStackTrace();
            return false;
        }
    }

    public List<ReviewDto> getReviewInfo(int productId) {
        List<ReviewDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbconnect()){
            String sql = "select id,rating,review_text from review1 where id = ?";

            PreparedStatement statement = con.prepareStatement(sql);
            statement.setInt(1,productId);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()){
                ReviewDto reviewDto = new ReviewDto(
                        resultSet.getInt("id"),
                        resultSet.getDouble("rating"),
                        resultSet.getString("review_text")
                );
                list.add(reviewDto);
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}




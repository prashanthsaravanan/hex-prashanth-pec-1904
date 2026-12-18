package com.repository;

import com.dto.CourseDto;
import com.dto.CourseInstructorDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.model.Contact;
import com.model.Instructor;
import com.model.User;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository {

    public List<CourseDto> viewcourseinfo() {
        List<CourseDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbconnect()){
            String sql = """
                    select c.id as course_id,
                    c.name as course_name,
                    c.fee,
                    i.name as instructor_name,
                    d.name as department_name
                    from course c
                    JOIN instructor i ON c.instructor_id = i.id
                    JOIN department d ON c.department_id = d.id
                    """;
            PreparedStatement preparedStatement = con.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                CourseDto courseDto = new CourseDto(
                        resultSet.getInt("course_id"),
                        resultSet.getString("course_name"),
                        resultSet.getDouble("fee"),
                        resultSet.getString("instructor_name"),
                        resultSet.getString("department_name")
                );
                list.add(courseDto);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        return list;
    }

    public List<LearnerDto> getLearnerInfo() {
        List<LearnerDto> list = new ArrayList<>();

        try(Connection con = DBConnection.dbconnect()){
            String sql= """
                    select l.id as id,
                    l.name as name,
                    u.username as username,
                    c.main_email as email,
                    coalesce(a.city , 'Not Provided') as city
                    from learner l
                    LEFT JOIN user u ON l.user_id = u.id
                    LEFT JOIN contact c ON l.contact_id = c.id
                    LEFT JOIN address a ON l.address_id = a.id;
                    """;
            PreparedStatement stmt = con.prepareCall(sql);
            ResultSet rst =  stmt.executeQuery();
            while(rst.next()){
                LearnerDto dto = new LearnerDto(
                        rst.getInt("id"),
                        rst.getString("name"),
                        rst.getString("username"),
                        rst.getString("email"),
                        rst.getString("city")
                );
                list.add(dto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
            e.printStackTrace();
        }
        return list;
    }

    public List<InstructorDto> getInstructorInfo() {
        List<InstructorDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbconnect()){
            String sql = """
                    select i.id as id,
                    i.name as name,
                    i.salary as salary,
                    u.username as username,
                    c.main_email as email,
                    coalesce(a.city , 'Not Provided') as city
                    from instructor i
                    LEFT JOIN user u on i.user_id = u.id
                    LEFT JOIN contact c on i.contact_id = c.id
                    LEFT JOIN address a on i.address_id = a.id
                    """;

            PreparedStatement preparedStatement = con.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                InstructorDto instructorDto = new InstructorDto(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getDouble("salary"),
                        resultSet.getString("username"),
                        resultSet.getString("email"),
                        resultSet.getString("city")
                );
                list.add(instructorDto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
            e.printStackTrace();
        }
        return list;
    }


    public List<CourseInstructorDto> getCourseInstructorStat() {

        List<CourseInstructorDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbconnect()){
            String sql = """
                    select i.name, count(c.id) as num_of_courses
                    from course c
                    JOIN instructor i 
                    ON c.instructor_id = i.id
                    group by i.name
                    """;

            PreparedStatement preparedStatement = con.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                CourseInstructorDto Dto = new CourseInstructorDto(
                        resultSet.getString("name"),
                        resultSet.getInt("num_of_courses")
                );
                list.add(Dto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
            e.printStackTrace();
        }
        return list;
    }

    public void instructorSignup(Instructor instructor) throws SQLException {
        Connection con = DBConnection.dbconnect();
        try {
            // Step 0. set autocommit=0
            con.setAutoCommit(false);

            // Step 1. insert user and read its id given by DB
            String sql = "insert into user(username,password, role, is_active) " +
                    "values (?, ?, ?, ?)";

            PreparedStatement pstmt = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            User user = instructor.getUser();

            pstmt.setString(1,user.getUsername());
            pstmt.setString(2,user.getPassword());
            pstmt.setString(3,user.getRole().toString());
            pstmt.setBoolean(4,user.getisActive());

            pstmt.executeUpdate(); // this is used for insert, update and delete op

            ResultSet rst = pstmt.getGeneratedKeys(); // rst = -1
            rst.next(); //rst=0 points to the id
            long userId = rst.getInt(1); //this gives us the userId generated by DB

            // Step 2. insert contact and read its id given by db
            sql = "insert into contact(primary_contact, main_email) " +
                    "values (?, ?)";

            pstmt = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            Contact contact = instructor.getContact();
            pstmt.setString(1, contact.getPrimaryContact());
            pstmt.setString(2,contact.getPrimaryEmail());

            pstmt.executeUpdate(); // this is used for insert, update and delete op
            rst = pstmt.getGeneratedKeys(); // rst = -1
            rst.next(); //rst=0 points to the id
            long contactId = rst.getInt(1); //this gives us the contactId generated by DB

            // Step 3. insert learner using ids of user and contact -- commit
            sql = "insert into instructor(name,user_id,contact_id) " +
                    "values (?, ?, ?)";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, instructor.getName());
            pstmt.setLong(2, userId);
            pstmt.setLong(3, contactId);

            pstmt.executeUpdate(); // this is used for insert, update and delete op
            con.commit();
            IO.println("instructor signup successfully !");
        }
        catch(SQLException e){
            con.rollback();
            IO.println("instructor signup failed ?");
            throw new RuntimeException(e.getMessage());
        }

    }

    public void deleteLearner(int id) {
        try(Connection con = DBConnection.dbconnect()){
            String sql = "delete from learner where id = ? ";

            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setLong(1,id);

            stmt.executeUpdate();
            IO.println("learner deleted successfully");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

package com.utility;

import com.mysql.jdbc.Driver;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    static Connection con;

    public static Connection dbconnect(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
//            IO.println("database connected successfully");
        } catch (ClassNotFoundException e) {
            IO.println("driver issue " + e.getMessage());
        }

        try{
            con = DriverManager.getConnection(
                    "JDBC:mysql://localhost:3306/lms_db_nov_hex",
                    "root",
                    "2006");
//            IO.println("connection established : " + con);
        } catch (SQLException e) {
            IO.println("connection issue :" + e.getMessage());
        }
        return con;
    }

    static void dbclose(){
        try{
            if(!con.isClosed()) {
                con.close();
//                IO.println("Db Connection closed..");
            }
        } catch (SQLException e) {
            IO.println("DB close issue " + e.getMessage());
        }
    }

    static void main() {
        DBConnection.dbconnect();
        DBConnection.dbclose();
    }
}

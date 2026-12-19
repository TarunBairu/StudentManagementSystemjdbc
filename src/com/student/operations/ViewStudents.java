package com.student.operations;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.student.util.DBConnection;

public class ViewStudents {

    public static void main(String[] args) {

        String sql = "SELECT * FROM STUDENTSS";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                System.out.println("Student ID: " + rs.getInt("STUDENT_ID"));
                System.out.println("Name: " + rs.getString("NAME"));
                System.out.println("Department: " + rs.getString("DEPARTMENT"));
                System.out.println("Email: " + rs.getString("EMAIL"));
                System.out.println("Phone: " + rs.getLong("PHONE"));

                System.out.println("-----------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
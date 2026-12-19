package com.student.operations;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.student.util.DBConnection;

public class UpdateStudent {

    public static void main(String[] args) {

        String sql = "UPDATE STUDENTSS SET DEPARTMENT = ? WHERE STUDENT_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setString(1, "CSE");
            pstmt.setInt(2, 1001);

            int rows = pstmt.executeUpdate();

            System.out.println(rows + " Student Record Updated Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
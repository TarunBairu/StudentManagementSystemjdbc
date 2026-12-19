
package com.student.operations;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.student.util.DBConnection;

public class InsertStudent {

    public static void main(String[] args) {

        String sql = "INSERT INTO STUDENTSS "
                + "(STUDENT_ID, NAME, DEPARTMENT, EMAIL, PHONE) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, 1001);
            pstmt.setString(2, "Rahul");
            pstmt.setString(3, "IT");
            pstmt.setString(4, "rahul@gmail.com");
            pstmt.setLong(5, 9876543213L);

            int rows = pstmt.executeUpdate();

            System.out.println(rows + " Student Inserted Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

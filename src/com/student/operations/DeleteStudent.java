package com.student.operations;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.student.util.DBConnection;

public class DeleteStudent {

    public static void main(String[] args) {

        String sql = "DELETE FROM STUDENTSS WHERE STUDENT_ID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, 1001);

            int rows = pstmt.executeUpdate();

            System.out.println(rows + " Student Record Deleted Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
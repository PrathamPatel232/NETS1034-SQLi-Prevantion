package com.pp.assignment1.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import com.pp.assignment1.model.Student;

public class StudentDao {

    private String hashWithMD5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] messageDigest = md.digest(input.getBytes());
            
            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
            
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    public int registerStudent(Student student) throws ClassNotFoundException {
        String INSERT_USERS_SQL = "INSERT INTO student (user_id, password, name, address, country, zip_code, email, sex, language, about) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        int result = 0;
        
        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/assignment1", "root", "pratham123")) {

            PreparedStatement ps = connection.prepareStatement(INSERT_USERS_SQL);

            String hashedUserId = hashWithMD5(student.getUserId());
            String hashedPassword = hashWithMD5(student.getPassword());
            
            System.out.println("Original UserId: " + student.getUserId());
            System.out.println("Hashed UserId: " + hashedUserId);
            System.out.println("Original Password: " + student.getPassword());
            System.out.println("Hashed Password: " + hashedPassword);

            ps.setString(1, hashedUserId);
            ps.setString(2, hashedPassword);
            ps.setString(3, student.getName());
            ps.setString(4, student.getAddress());
            ps.setString(5, student.getCountry());
            ps.setString(6, student.getZipCode());
            ps.setString(7, student.getEmail());
            ps.setString(8, student.getSex());
            ps.setString(9, student.getLanguage());
            ps.setString(10, student.getAbout());

            System.out.println(ps);
            result = ps.executeUpdate();

        } catch (SQLException e) {
            printSQLException(e);
        }
        return result;
    }

    private void printSQLException(SQLException ex) {
        for (Throwable e : ex) {
            if (e instanceof SQLException) {
                e.printStackTrace(System.err);
                System.err.println("SQLState: " + ((SQLException) e).getSQLState());
                System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
                System.err.println("Message: " + e.getMessage());
                Throwable t = ex.getCause();
                while (t != null) {
                    System.out.println("Cause: " + t);
                    t = t.getCause();
                }
            }
        }
    }
}
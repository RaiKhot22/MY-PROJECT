package dao;

import db.DBConnection;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    // ADD STUDENT
    public static void addStudent(Student s) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "INSERT INTO students VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setInt(1, s.id);
            ps.setString(2, s.name);
            ps.setString(3, s.course);
            ps.setInt(4, s.marks);

            ps.executeUpdate();
            System.out.println("Student Added Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW STUDENT
    public static void getStudent(int id) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM students WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Marks: " + rs.getInt("marks"));
            } else {
                System.out.println("Student Not Found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public static void updateMarks(int id, int marks) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "UPDATE students SET marks=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setInt(1, marks);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Marks Updated Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public static void deleteStudent(int id) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Student Deleted!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
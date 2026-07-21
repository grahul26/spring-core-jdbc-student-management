package com.day11.jdbc;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class StudentDAO {

	public void addStudent(Student student) {

        String sql = "INSERT INTO students(name, age, course) VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, student.getName());
            preparedStatement.setInt(2, student.getAge());
            preparedStatement.setString(3, student.getCourse());

            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Added Successfully.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View All Students
    public void viewStudents() {

        String sql = "SELECT * FROM students";

        try (Connection connection = DBConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {

                System.out.println("-----------------------------");
                System.out.println("ID      : " + resultSet.getInt("id"));
                System.out.println("Name    : " + resultSet.getString("name"));
                System.out.println("Age     : " + resultSet.getInt("age"));
                System.out.println("Course  : " + resultSet.getString("course"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Student
    public void updateStudent(Student student) {

        String sql = "UPDATE students SET name=?, age=?, course=? WHERE id=?";

        try (Connection connection = DBConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, student.getName());
            preparedStatement.setInt(2, student.getAge());
            preparedStatement.setString(3, student.getCourse());
            preparedStatement.setInt(4, student.getId());

            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully.");
            } else {
                System.out.println("Student ID Not Found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Student
    public void deleteStudent(int id) {

        String sql = "DELETE FROM students WHERE id=?";

        try (Connection connection = DBConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setInt(1, id);

            int rows = preparedStatement.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully.");
            } else {
                System.out.println("Student ID Not Found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
	
	

}

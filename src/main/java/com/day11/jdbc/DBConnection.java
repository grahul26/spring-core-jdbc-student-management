package com.day11.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	private static final String URL =
            "jdbc:mysql://localhost:3306/student_managementdb";

    private static final String USERNAME = "root";

    private static final String PASSWORD = "root";

    public static Connection connect() {

        Connection connection = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    URL,
                    USERNAME,
                    PASSWORD);

            System.out.println("Database Connected Successfully.");

        } catch (ClassNotFoundException e) {

            System.out.println("MySQL Driver Not Found.");

        } catch (SQLException e) {

            System.out.println("Database Connection Failed.");

        }

        return connection;

    }

}

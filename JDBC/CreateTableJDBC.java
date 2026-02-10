package com.JDBC;

import java.sql.*;

public class CreateTableJDBC {

    public static void main(String[] args) {

        try {
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Create Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Employee_db",
                "root",
                "Ashwini@13"
            );

            // 3. Create Statement
            Statement stmt = con.createStatement();

            // 4. SQL Query to create table
            String sql = "CREATE TABLE Employee1 (" +
                         "Employee_ID INT PRIMARY KEY, " +
                         "First_Name VARCHAR(50), " +
                         "Last_Name VARCHAR(50), " +
                         "Gender VARCHAR(10), " +
                         "Age INT, " +
                         "Address VARCHAR(100), " +
                         "Mobile_Number VARCHAR(15), " +
                         "Dept VARCHAR(30), " +
                         "Salary INT)";

            // 5. Execute query
            stmt.executeUpdate(sql);

            System.out.println("Employee1 table created successfully!");

            // 6. Close connection
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}


package com.JDBC;

import java.sql.*;

public class DisplayEmployee {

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

            // 4. Execute SELECT query
            ResultSet rs = stmt.executeQuery("SELECT * FROM Employee");

            // 5. Print table header
            System.out.printf(
                "%-12s %-12s %-10s %-8s %-4s %-25s %-15s %-12s %-10s%n",
                "Employee_ID", "First_Name", "Last_Name", "Gender", "Age",
                "Address", "Mobile_Number", "Dept", "Salary"
            );

            // 6. Print table data
            while (rs.next()) {
                System.out.printf(
                    "%-12d %-12s %-10s %-8s %-4d %-25s %-15s %-12s %-10d%n",
                    rs.getInt("Employee_ID"),
                    rs.getString("First_Name"),
                    rs.getString("Last_Name"),
                    rs.getString("Gender"),
                    rs.getInt("Age"),
                    rs.getString("Address"),
                    rs.getString("Mobile_Number"),
                    rs.getString("Dept"),
                    rs.getInt("Salary")
                );
            }

            // 7. Close connection
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}


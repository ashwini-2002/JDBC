package com.JDBC;

import java.sql.*;

public class PS {

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/Employee_db",
                "root",
                "Ashwini@13"
            );

            String sql = "SELECT * FROM Employee";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt("Employee_ID") + " " +
                    rs.getString("First_Name")
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

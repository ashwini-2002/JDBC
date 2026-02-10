//UseCase: isert  a values  into your db by using java program
 


package com.JDBC;

import java.sql.*;

public class InsertEmployee1 {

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

            // 3. SQL Insert Query
            String sql = "INSERT INTO Employee1 " +
                         "(Employee_ID, First_Name, Last_Name, Gender, Age, Address, Mobile_Number, Dept, Salary) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

            // 4. Create PreparedStatement
            PreparedStatement ps = con.prepareStatement(sql);

            // 5. Set values
            ps.setInt(1, 5);
            ps.setString(2, "Ashu");
            ps.setString(3, "C M");
            ps.setString(4, "Female");
            ps.setInt(5, 22);
            ps.setString(6, "BTM Layout Bangalore");
            ps.setString(7, "9148484998");
            ps.setString(8, "HR");
            ps.setInt(9, 500000);

            // 6. Execute
            int rows = ps.executeUpdate();

            System.out.println(rows + " record inserted successfully");

            // 7. Close connection
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}




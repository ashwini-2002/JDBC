//UseCase: Update Data of the table using java program
 
package com.JDBC;

import java.sql.*;

public class UpdateEmployee {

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

            // 3. SQL Update Query
            String updateSql =
                "UPDATE Employee1 SET Salary = ?, Dept = ? WHERE Employee_ID = ?";

            PreparedStatement ps = con.prepareStatement(updateSql);

            // 4. Set values
            ps.setInt(1, 600000);
            ps.setString(2, "IT");
            ps.setInt(3, 5);

            // 5. Execute Update
            int rows = ps.executeUpdate();
            System.out.println(rows + " record updated successfully");

            // 🔥 6. SELECT updated record
            String selectSql =
                "SELECT * FROM Employee1 WHERE Employee_ID = ?";

            PreparedStatement psSelect = con.prepareStatement(selectSql);
            psSelect.setInt(1, 5);

            ResultSet rs = psSelect.executeQuery();

            // 7. Display updated details
            while (rs.next()) {
                System.out.println("----- Updated Employee Details -----");
                System.out.println("ID       : " + rs.getInt("Employee_ID"));
                System.out.println("Name     : " + rs.getString("First_Name")
                                   + " " + rs.getString("Last_Name"));
                System.out.println("Gender   : " + rs.getString("Gender"));
                System.out.println("Age      : " + rs.getInt("Age"));
                System.out.println("Dept     : " + rs.getString("Dept"));
                System.out.println("Salary   : " + rs.getInt("Salary"));
                System.out.println("Mobile   : " + rs.getString("Mobile_Number"));
                System.out.println("Address  : " + rs.getString("Address"));
            }

            // 8. Close connection
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

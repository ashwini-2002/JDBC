package com.JDBC;
import java.sql.*;
public class JDBCExample1 {

 
public static void main(String[] args)
{
	
try {
	
Class.forName("com.mysql.cj.jdbc.Driver"); // is a static method of the Class class used to load a class dynamically at runtime.
	   
Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/Employee_db", "root", "Ashwini@13");
 
Statement stmt=con.createStatement();
 
ResultSet rs=stmt.executeQuery(" select * from Employee");
 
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
con.close();
}
	catch (Exception e)
   {
		System.out.println(e);
   }
}
}


/*package com.JDBC;
import java.sql.*;
public class JDBCExample1 {

 
public static void main(String[] args)
{
	
try {
	
Class.forName("com.mysql.cj.jdbc.Driver"); // is a static method of the Class class used to load a class dynamically at runtime.
	   
Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/Employee_db", "root", "Ashwini@13");
 
Statement stmt=con.createStatement();
 
ResultSet rs=stmt.executeQuery(" select * from Employee");
 
//Print table header
System.out.printf(
 "%-12s %-12s %-10s %-8s %-4s %-25s %-15s %-12s %-10s%n",
 "Employee_ID", "First_Name", "Last_Name", "Gender", "Age",
 "Address", "Mobile_Number", "Dept", "Salary"
);

//Print rows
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


con.close();
}
	catch (Exception e)
   {
		System.out.println(e);
   }
}
}
*/






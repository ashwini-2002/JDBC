package com.JDBC;
import java.sql.*;
public class CollableStatementExample {

	public static void main(String[] args)
	{
		
	try {
		
	Class.forName("com.mysql.cj.jdbc.Driver"); // is a static method of the Class class used to load a class dynamically at runtime.
		   
	Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/Employee_db", "root", "Ashwini@13");
	 
	CallableStatement cs=con.prepareCall( " {CALL getAllEmployees()}");
	 
	ResultSet rs=cs.executeQuery();
	 
	while (rs.next())   
	{
		System.out.println(rs.getInt("Employee_ID") + " " + rs.getString("First_Name"));
	}
	con.close();
	cs.close();
	rs.close();  //for better practicse we need to close 
	}
	catch (Exception e)
	   {
			System.out.println(e);
	   }
	}
	}

package com.cg.backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Program1 {

	public static void main(String[] args)  {
		Connection conn = null;
	
		try {
			// Load The Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// Establish Connection
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db40", "root", "AjayKumar");
			// Create Statement
			Statement s = conn.createStatement();
			//Execute Query
			s.execute("INSERT INTO STUDENT VALUES(4,'Uday','CSO',79098774)");
		
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	
	
	
		finally {
		try {
			// Colse Connection
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Data has been inserted successfully in the table");

		
	}
	//1.load the driver
			
}
}

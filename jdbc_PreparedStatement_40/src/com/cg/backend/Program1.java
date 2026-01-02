package com.cg.backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class Program1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_ps_db40","root", "AjayKumar");
		String Query="INSERT INTO EMPLOYEE (ID,NAME,DEPT,MOB_NUM) VALUES (?,?,?,?)";
		PreparedStatement ps=conn.prepareStatement(Query);
		ps.setInt(1, 5);
		ps.setString(2, "Shiva raj");
		ps.setString(3, "EEE");
		ps.setInt(4, 955086);
		int no_of_rows=ps.executeUpdate();
		System.out.println("No of Rows Inserted is: "+no_of_rows);
		System.out.println("Data has been Inserted Successfully.............");
		

	}

}

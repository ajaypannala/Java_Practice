package com.cg.backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Program2 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db1","root", "AjayKumar");
		Statement s=conn.createStatement();
		ResultSet rs=s.executeQuery("SELECT * from EMPLOYE_TABLE");
		while(rs.next()) {
			System.out.println(rs.getInt("EMP_id")+" "+rs.getString("EMP_name"));
		}
		conn.close();
		System.out.println("Done");

	}

}

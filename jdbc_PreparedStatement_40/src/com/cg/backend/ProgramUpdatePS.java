package com.cg.backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProgramUpdatePS {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_ps_db40","root", "AjayKumar");
		String Query="Update Employee SET name=?,dept=?,mob_num=? where id=?";
		PreparedStatement ps=conn.prepareStatement(Query);
		ps.setString(1,"seeta");
		ps.setString(2, "It");
		ps.setInt(3, 87689);
		ps.setInt(4, 2);
		int rows=ps.executeUpdate();
		conn.close();
		System.out.println("No of rows updated:"+rows);
		System.out.println("Data has been Update successfully");

	}

}

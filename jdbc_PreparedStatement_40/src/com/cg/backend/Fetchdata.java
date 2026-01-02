package com.cg.backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Fetchdata {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_ps_db40","root", "AjayKumar");
		PreparedStatement ps=conn.prepareStatement("select*from employee");
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			System.out.print(rs.getInt(1)+"| ");
			System.out.print(rs.getString(2)+"| ");
			System.out.print(rs.getString(3)+"| ");
			System.out.print(rs.getInt(4)+"| ");
			System.out.println("----------------------");
		}
		conn.close();
		System.out.println("Data has been fetched Successfully..........");

	}

}

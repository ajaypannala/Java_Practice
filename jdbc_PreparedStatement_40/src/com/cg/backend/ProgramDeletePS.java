package com.cg.backend;
import java.sql.*;

public class ProgramDeletePS {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_ps_db40","root", "AjayKumar");
		String query="Delete from Employee where id=?";
		PreparedStatement ps=conn.prepareStatement(query);
		ps.setInt(1, 5);
		int rows=ps.executeUpdate();
		conn.close();
		System.out.println("No of rows:"+rows);
		System.out.println("data has been delete Successfully......");
		
		// TODO Auto-generated method stub

		
	}

}

package com.cg.backend;
import java.sql.*;


public class ProgramDelete4 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db40","root", "AjayKumar");
		Statement st=conn.createStatement();
		st.executeQuery("DELETE FROM STUDENT Where id=3");
		conn.close();
		System.out.println("Delete Successfully");
		// TODO Auto-generated method stub

	}

}

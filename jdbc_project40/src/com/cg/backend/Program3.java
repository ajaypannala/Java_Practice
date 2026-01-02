package com.cg.backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Program3 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db40","root", "AjayKumar");
		Statement st=conn.createStatement();
		st.execute("UPDATE STUDENT SET Name='Seeta',BRANCH='CSE',mob_num=98789 Where id=1");
		conn.close();
		System.out.println("Update Successfully");
}
}

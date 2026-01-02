package com.cg;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Transaction {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_tm_db40","root", "AjayKumar");
		conn.setAutoCommit(false);
		Statement st=conn.createStatement();
		st.execute("Insert into student(id,name,branch,mob_num) values(107,'Chintu','CSE',67895995)");
		st.execute("Insert into student(id,name,branch,mob_num) values(108,'pintu','CSM',97895995)");
		conn.commit();
		conn.close();
		System.out.println("Data has been Inserted Successfully");
		
	}

}

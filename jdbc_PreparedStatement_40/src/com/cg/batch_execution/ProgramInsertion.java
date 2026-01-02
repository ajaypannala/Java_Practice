package com.cg.batch_execution;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ProgramInsertion {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_ps_db40","root", "AjayKumar");
		Statement st=conn.createStatement();
		st.addBatch("Insert into employee values(505,'balaji','IT',89765)");
		st.addBatch("Insert into employee values(506,'praveen','Sales',99765)");
		st.addBatch("Insert into employee values(507,'Raju','HR',89769)");
		st.addBatch("Insert into employee values(508,'ravi','accounts',89768)");
		int[] rows=st.executeBatch();
		System.out.println("No of rows Inserted is:"+rows.length);
		System.out.println("Data has been inserted Successfully");
		conn.close();
		
		
		// TODO Auto-generated method stub

	}

}

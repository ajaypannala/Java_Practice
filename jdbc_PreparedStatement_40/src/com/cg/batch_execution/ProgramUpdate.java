package com.cg.batch_execution;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ProgramUpdate {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_ps_db40","root", "AjayKumar");
		Statement st=conn.createStatement();
		st.addBatch("Update Employee Set name='rani',dept='hod',mob_num=878998 where id=508");
		st.addBatch("Update Employee Set name='santhosh',dept='RD',mob_num=879998 where id=507");
		int[] rows=st.executeBatch();
		System.out.println("no of rows updated is:"+rows);
		System.out.println("data has been updated successfully...");
		conn.close();		
		// TODO Auto-generated method stub
		

	}

}

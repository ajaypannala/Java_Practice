package com.cg.details;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class EmpDBUtil {
	private final static String url="jdbc:mysql://localhost:3306/jdbc_curd_emp";
	private final static String user="root";
	private final static String password="AjayKumar";
	public static Connection  getConnection() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection(url, user, password);
		return conn;
	}
}

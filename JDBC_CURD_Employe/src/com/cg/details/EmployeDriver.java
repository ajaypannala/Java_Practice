package com.cg.details;

import java.sql.SQLException;

public class EmployeDriver {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		EmployeDAO dao=new EmployeDAO();
		dao.InsertEmploye(1, "Ajay", "SDE", 100000);

	}

}

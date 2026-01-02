package com.cg;

import java.sql.SQLException;

public class StudentDriver {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		StudentDAO Dao=new StudentDAO();
		//Dao.InsertStudent(9, "nidhi", "Civ","98858887");
		Dao.UpdateStudent(5, "Radha","AIML","95508167");
		//Dao.FetchStudent();
		Dao.DeleteStudent(7);

	}

}

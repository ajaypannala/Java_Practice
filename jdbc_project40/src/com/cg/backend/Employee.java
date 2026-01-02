package com.cg.backend;

import java.sql.*;

public class Employee {
	private static final String URL = "jdbc:mysql://localhost:3306/jdbc_db1";
    private static final String USER = "root";
    private static final String PASS = "AjayKumar";

    public void saveEmployee(String EMP_id, int EMP_sal, int EMP_mob, String EMP_name) {
        try {
            // 1️⃣ Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2️⃣ Establish Connection
            Connection con = DriverManager.getConnection(URL, USER, PASS);

            // 3️⃣ Prepare SQL Query
            String query = "INSERT INTO employe_table (EMP_id, EMP_sal,EMP_mob,EMP_name) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);

            // 4️⃣ Set Parameters
            pst.setString(1, EMP_id);
            pst.setInt(2, EMP_sal);
            pst.setInt(3, EMP_mob);
            pst.setString(4, EMP_name);

            // 5️⃣ Execute Query
            pst.executeUpdate();

            System.out.println("Employee saved successfully!");

            // 6️⃣ Close Connection
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e=new Employee();
		e.saveEmployee("2", 3000, 789678, "vijay");

	}

}

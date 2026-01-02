package com.cg.details;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class EmployeDAO {
		public void InsertEmploye(int id,String name,String dept,int salary) throws ClassNotFoundException, SQLException {
			Connection conn=EmpDBUtil.getConnection();
			String Query="Insert into employe(id,name,dept,salary) values(?,?,?,?)";
			PreparedStatement ps=conn.prepareStatement(Query);
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setString(3, dept);
			ps.setInt(4, salary);
			int rows=ps.executeUpdate();
			System.out.println("No of rows inserted is: "+rows);
			System.out.println("Data has been inserted Successfully.....");
			conn.close();
			
			
			
		}
		public void UpdateEmploye(int id,String name, String dept,int salary) throws ClassNotFoundException, SQLException {
			Connection conn=EmpDBUtil.getConnection();
			String Query="Update employe Set name=?,dept=?,salary=?where id=?";
			PreparedStatement ps=conn.prepareStatement(Query);
			ps.setString(1, name);
			ps.setString(2, dept);
			ps.setInt(3, salary);
			ps.setInt(4, id);
			int rows=ps.executeUpdate();
			System.out.println("NO of rows updated:"+rows);
			System.out.println("Data has been Updated successfully....");
			conn.close();
			
			
		}
		public void DeleteEmploye(int id) throws ClassNotFoundException, SQLException {
			Connection conn=EmpDBUtil.getConnection();
			String Query="Delete From employe where id=?";
			PreparedStatement ps=conn.prepareStatement(Query);
			ps.setInt(1, id);
			int rows=ps.executeUpdate();
			System.out.println("No of rows Delete: "+rows);
			System.out.println("Data has been Deleted successfully....... ");
		}
		public void FetchEmploye() throws ClassNotFoundException, SQLException {
			Connection conn=EmpDBUtil.getConnection();
			String Query="select * from Empoye";
			PreparedStatement ps=conn.prepareStatement(Query);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				System.out.print(rs.getInt(1)+"   |");
				System.out.print(rs.getString(2)+"|");
				System.out.print(rs.getString(3)+"|");
				System.out.print(rs.getString(4)+"|");
				System.out.println("_____________________");
			}
			System.out.println("Data has been fetch successfully");
			conn.close();
		}


}


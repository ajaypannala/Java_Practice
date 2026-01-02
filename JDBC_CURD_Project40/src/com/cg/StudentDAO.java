package com.cg;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {
	public void InsertStudent(int id,String name,String branch,String mob_num) throws ClassNotFoundException, SQLException {
		Connection conn=DBUtil.getConnection();
		String Query="Insert into student(id,name,branch,mob_num) values(?,?,?,?)";
		PreparedStatement ps=conn.prepareStatement(Query);
		ps.setInt(1, id);
		ps.setString(2, name);
		ps.setString(3, branch);
		ps.setString(4, mob_num);
		int rows=ps.executeUpdate();
		System.out.println("No of rows inserted is: "+rows);
		System.out.println("Data has been inserted Successfully.....");
		conn.close();
		
		
		
	}
	public void UpdateStudent(int id,String name, String branch,String mob_num) throws ClassNotFoundException, SQLException {
		Connection conn=DBUtil.getConnection();
		String Query="Update student Set name=?,branch=?,mob_num=?where id=?";
		PreparedStatement ps=conn.prepareStatement(Query);
		ps.setString(1, name);
		ps.setString(2, branch);
		ps.setString(3, mob_num);
		ps.setInt(4, id);
		int rows=ps.executeUpdate();
		System.out.println("NO of rows updated:"+rows);
		System.out.println("Data has been Updated successfully....");
		conn.close();
		
		
	}
	public void DeleteStudent(int id) throws ClassNotFoundException, SQLException {
		Connection conn=DBUtil.getConnection();
		String Query="Delete From student where id=?";
		PreparedStatement ps=conn.prepareStatement(Query);
		ps.setInt(1, id);
		int rows=ps.executeUpdate();
		System.out.println("No of rows Delete: "+rows);
		System.out.println("Data has been Deleted successfully....... ");
	}
	public void FetchStudent() throws ClassNotFoundException, SQLException {
		Connection conn=DBUtil.getConnection();
		String Query="select * from student";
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

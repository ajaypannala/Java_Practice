import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Account {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_tm_db40","root", "AjayKumar");
		conn.setAutoCommit(false);
		Statement st=conn.createStatement();
		st.execute("Insert into account(id,name,sal,mob_num) values(117,'Chintu',10000,67895995)");
		st.execute("Insert into account(id,name,sal,mob_num) values(118,'pintu',20000,97895995)");
		conn.commit();
		conn.close();
		System.out.println("Data has been Inserted Successfully");
		
		// TODO Auto-generated method stub

	}

}

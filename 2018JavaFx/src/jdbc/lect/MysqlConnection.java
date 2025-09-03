package jdbc.lect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MysqlConnection 
{
	public static Connection doConnect()
	{
		Connection con=null;
		try {
			Class.forName("com.mysql.jdbc.Driver");//load driver in memory
			System.out.println("Loaded...");
			con=DriverManager.getConnection("jdbc:mysql://localhost/jan2018java","root","bce");
			System.out.println("Connected");
			
		}
		catch (ClassNotFoundException | SQLException e) 
		{
			
			e.printStackTrace();
		}
		return con;
	}
	public static void main(String args[])
	{
		doConnect();
	}

}

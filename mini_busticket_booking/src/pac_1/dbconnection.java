package pac_1;
import java.sql.*;
public class dbconnection {
	private static final String url="jdbc:mysql://localhost:3306/bus_reserv_jdbc";
	private static final String username="root";
	private static final String password ="Murali#2025";
	
	public static Connection getConnection()throws SQLException{
		return DriverManager.getConnection(url,username,password);
	}

}

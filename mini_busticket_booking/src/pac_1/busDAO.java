package pac_1;

import java.sql.*;
//bus Data Access Object

public class busDAO {
	public void displayBusInfo()throws SQLException {
		String query="select *from buses";
		Connection con = dbconnection.getConnection();
		Statement st=con.createStatement();
		ResultSet rs=st.executeQuery(query);
		while(rs.next()) {
			System.out.println("Bus no : "+rs.getInt(1));// Bus number
			System.out.println("Bus Name : "+ rs.getString(2));//bus name
			System.out.println("Source : "+rs.getString(3));// Sourse
			System.out.println("Destination : "+rs.getString(4));// destination
			System.out.println("Departure time : "+rs.getTime(5));//departure time
			System.out.println("Arrival time : "+rs.getTime(6));// arrival time
			if(rs.getInt(8)==0) { // to find ac or non ac bus
				System.out.println("Non Ac");
			}else {System.out.println("Ac bus");}
			System.out.println("Capacity : "+rs.getInt(7));// seat avilable
			System.out.println("Fare : "+rs.getInt(9));// bus fare
			System.out.println(" ");
		}
		
		System.out.println("-------------------------------------------");
	}
	public int getCapacity(int bus_no)throws SQLException {
		String query="select seats_avilable from buses where bus_no="+bus_no;
		Connection con = dbconnection.getConnection();
		Statement st=con.createStatement();
		ResultSet rs=st.executeQuery(query);
		rs.next();
		return rs.getInt(1);
		}
}

package pac_1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ticket {
	
	 ticket(){
		try {
			
			String query="select u.user_id,u.name,r.booking_id,r.bus_no,r.booking_time from user u join reservations r on u.user_id=r.user_id order by u.user_id desc limit 1";
			Connection con = dbconnection.getConnection();
			PreparedStatement pst=con.prepareStatement(query);

			ResultSet rs=pst.executeQuery();
			
			System.out.println("Take screen shot your Ticket");
			while(rs.next()) {
				System.out.println("User ID 	: "+rs.getInt(1));// user id
				System.out.println("User Name	: "+ rs.getString(2));//user name
				System.out.println("Booking ID  : "+rs.getInt(3));// booking id
				System.out.println("Bus Number 	: "+rs.getInt(4));// busno
				System.out.println("Booked Time : "+rs.getTime(5));// booked time
			}
		}catch (SQLException e) {
			// TODO: handle exception
			System.out.println("Problem to generate ticket  "+e);
		}
	}
}

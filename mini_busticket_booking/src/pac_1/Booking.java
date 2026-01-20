package pac_1;

import java.sql.*;
import java.util.Scanner;
public class Booking {
		int booking_id;
		int user_id;
		int bus_no;
		
	Booking() throws SQLException{
			Scanner scan = new Scanner(System.in);
			user User=new user();
			
			//System.out.print("\nEnter Booking id : ");
			booking_id = User.user_id;
			// Your User ID is 
			this.user_id = User.user_id;
			System.out.print("\nEnter Bus number : ");
			 bus_no =scan.nextInt();
			 
			 
	}
		public boolean isAvailable() throws SQLException{
			busDAO busdao=new busDAO();

			int capacity=busdao.getCapacity(bus_no) ;
				
			BookingDAO bookingdao=new BookingDAO();
			
			int booked=bookingdao.getBooked(bus_no);
			
			return booked<capacity;
		}
	
}


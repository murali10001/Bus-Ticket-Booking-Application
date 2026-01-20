package pac_1;
import java.sql.*;

public class BookingDAO {
		public int getBooked(int bus_no)throws SQLException {
			
			String query="select count(bus_no) from reservations where bus_no=?";
			
			Connection con = dbconnection.getConnection();
			PreparedStatement pst =con.prepareStatement(query);
		
			pst.setInt(1, bus_no);
			ResultSet rs=  pst.executeQuery();
		
			rs.next();
			return rs.getInt(1);
		}	
		
		public void addBooking(Booking booking) throws SQLException{
			
			String query="insert into reservations(booking_id,user_id,bus_no) values(?,?,?)";
			Connection con = dbconnection.getConnection();
			PreparedStatement pst =con.prepareStatement(query);
			
			pst.setInt(1, booking.booking_id);
			pst.setInt(2, booking.user_id);
			pst.setInt(3,booking.bus_no);
			pst.executeUpdate();
				
			
		}
}

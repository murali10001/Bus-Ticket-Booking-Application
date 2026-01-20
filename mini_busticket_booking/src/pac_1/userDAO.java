package pac_1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class userDAO {
	public void Userinfo(user User) throws SQLException{
		String query="insert into user values(?,?,?,?)";
		Connection con = dbconnection.getConnection();
		PreparedStatement pst =con.prepareStatement(query);
		
		pst.setInt(1, User.user_id);
		pst.setString(2, User.Name);
		pst.setString(3, User.email);
		pst.setLong(4,User.phone_num );
		pst.executeUpdate();
		
	}
}
